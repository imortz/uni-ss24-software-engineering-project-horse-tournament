package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import at.ac.tuwien.sepr.assignment.individual.persistence.HorseDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.StandingsDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.stream.Stream;

@Service
public class TournamentServiceImpl implements TournamentService {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  private final TournamentDao dao;
  private final TournamentMapper mapper;

  private final StandingsDao standingsDao;
  private final HorseDao horseDao;

  private final TournamentValidator validator;

  public TournamentServiceImpl(TournamentDao tournamentDao, TournamentMapper mapper, StandingsDao standingsDao, HorseDao horseDao,
                               TournamentValidator validator) {
    this.dao = tournamentDao;
    this.mapper = mapper;
    this.standingsDao = standingsDao;
    this.horseDao = horseDao;
    this.validator = validator;
  }

  @Override
  public Stream<TournamentListDto> search(TournamentSearchDto searchParameters) {
    return dao.search(searchParameters).stream().map(mapper::entityToListDto);
  }

  @Override
  public void save(TournamentCreateDto tournamentCreateDto) throws ValidationException {
    LOG.trace("save({})", tournamentCreateDto);

    // Saves tournament
    var tournament = dao.save(tournamentCreateDto);

    // Saves tournament participants to persistent data store
    standingsDao.saveAllParticipants(Arrays.stream(tournamentCreateDto.participants())
        .map(horse -> new TournamentParticipantDto(horse.id(), horse.name(), horse.dateOfBirth(), tournament.getId())).toList());
  }

  @Override
  public TournamentStandingsDto getById(long id) throws NotFoundException {
    LOG.trace("getById({})", id);

    var tournament = dao.getById(id);

    var standings = standingsDao.getStandingsByTournamentId(id);

    return new TournamentStandingsDto(tournament.getId(), tournament.getName(),
        standings.stream()
            .filter(s -> s.getEntryNumber() == -1 && s.getRoundReached() == -1)
            .map(Standing::getParticipant)
            .map(mapper::entityToDetail)
            .toArray(TournamentParticipantDto[]::new),
        mapper.standingsCollectionToStandingsTreeDto(standings));

  }

  @Override
  public void update(TournamentStandingsDto standingsDto)
      throws ValidationException, NotFoundException {
    LOG.trace("update({})", standingsDto);


    var standingsCollection = validator.validate(standingsDto);

    // Remove all old standings
    standingsDao.deleteStandingsByTournamentId(standingsDto.id());

    // Save new standings
    standingsDao.saveAll(standingsCollection);

  }
}
