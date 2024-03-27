package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import at.ac.tuwien.sepr.assignment.individual.persistence.HorseDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentParticipantDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.sql.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Service
public class TournamentServiceImpl implements TournamentService {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  private final TournamentDao dao;
  private final TournamentMapper mapper;

  private final TournamentParticipantDao participantDao;
  private final HorseDao horseDao;

  private final TournamentValidator validator;

  public TournamentServiceImpl(TournamentDao tournamentDao, TournamentMapper mapper, TournamentParticipantDao participantDao, HorseDao horseDao,
                               TournamentValidator validator) {
    this.dao = tournamentDao;
    this.mapper = mapper;
    this.participantDao = participantDao;
    this.horseDao = horseDao;
    this.validator = validator;
  }

  @Override
  public Stream<TournamentListDto> search(TournamentSearchDto searchParameters) {
    return dao.search(searchParameters).stream().map(mapper::entityToListDto);
  }

  @Override
  public TournamentCreateDto save(TournamentCreateDto tournamentDetailDto) throws ValidationException {
    LOG.trace("save({})", tournamentDetailDto);

    // Saves tournament
    var tournament = dao.save(tournamentDetailDto);

    // Transforms horse selection to participants
    var participantsDtos = IntStream.range(0, tournamentDetailDto.participants().length).mapToObj(i -> {
      var horse = tournamentDetailDto.participants()[i];
      return new TournamentParticipantDetailDto(null, horse.id(), horse.name(), horse.dateOfBirth(), tournament.getId(), i + 1, 0);
    });

    tournament.setParticipants(
        // Saves tournament participants to persistent data store and returns them as array
        participantsDtos.map(participantDao::save).toArray(TournamentParticipant[]::new));

    return mapper.entityToCreateDto(tournament);
  }

  @Override
  public TournamentStandingsDto getById(long id) throws NotFoundException {
    LOG.trace("getById({})", id);

    var tournament = dao.getById(id);

    var participants = participantDao.getByTournamentId(id);

    // Fill participant name and date of birth with data from horse
    for (var p : participants) {
      var horse = horseDao.getById(p.getHorseId());
      p.setName(horse.getName());
      p.setDateOfBirth(horse.getDateOfBirth());
    }

    tournament.setParticipants(participants.toArray(TournamentParticipant[]::new));

    return mapper.entityToStandingsDto(tournament);

  }

  @Override
  public TournamentStandingsTreeDto update(long id, TournamentStandingsTreeDto standingsTreeDto)
      throws ValidationException, NotFoundException, ConflictException {
    LOG.trace("update({}, {})", id, standingsTreeDto);

    List<TournamentParticipantDetailDto> alteredParticipants = mapper.standingsTreeDtoToTournamentParticipants(standingsTreeDto);
    LOG.trace("participants: {}", alteredParticipants);

    validator.validate(getById(id).tree(), standingsTreeDto, alteredParticipants);

    return null;
  }
}
