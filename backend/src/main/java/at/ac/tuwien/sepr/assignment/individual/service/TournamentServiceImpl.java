package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.ParticipantCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.ParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Participant;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import at.ac.tuwien.sepr.assignment.individual.persistence.ParticipantDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.StandingDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Service implementation for handling tournament-related operations.
 */
@Service
public class TournamentServiceImpl implements TournamentService {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  private final TournamentDao dao;
  private final TournamentMapper mapper;

  private final StandingDao standingDao;
  private final ParticipantDao participantDao;

  private final TournamentValidator validator;

  /**
   * Constructs a new TournamentServiceImpl with the specified dependencies.
   *
   * @param tournamentDao  the DAO for tournament operations
   * @param mapper         the mapper for DTO-entity conversion
   * @param standingDao    the DAO for standing operations
   * @param participantDao the DAO for participant operations
   * @param validator      the validator for tournament operations
   */
  public TournamentServiceImpl(TournamentDao tournamentDao, TournamentMapper mapper, StandingDao standingDao, ParticipantDao participantDao,
                               TournamentValidator validator) {
    this.dao = tournamentDao;
    this.mapper = mapper;
    this.standingDao = standingDao;
    this.participantDao = participantDao;
    this.validator = validator;
  }

  @Override
  public Stream<TournamentListDto> search(TournamentSearchDto searchParameters) {
    LOG.trace("search({})", searchParameters);

    return dao.search(searchParameters).stream().map(mapper::entityToListDto);
  }

  @Override
  public void save(TournamentCreateDto tournamentCreateDto) throws ValidationException {
    LOG.trace("save({})", tournamentCreateDto);

    // Validate tournament
    validator.validate(tournamentCreateDto);

    // Saves tournament
    var tournament = dao.save(tournamentCreateDto);

    // Saves tournament participants to persistent data store
    participantDao.saveAll(Arrays.stream(tournamentCreateDto.participants())
        .map(horse -> new ParticipantCreateDto(horse.id(), tournament.getId())).toList());
  }

  @Override
  public TournamentStandingsDto getById(long id) throws NotFoundException {
    LOG.trace("getById({})", id);

    var tournament = dao.getById(id);

    var standings = standingDao.getStandingsByTournamentId(id);

    var participants = participantDao.getAllByTournamentId(id);

    return new TournamentStandingsDto(tournament.getId(), tournament.getName(),
        participants.stream().map(mapper::entityToDetail)
            .toArray(ParticipantDto[]::new),
        mapper.standingsCollectionToStandingsTreeDto(standings));

  }

  @Override
  public void update(TournamentStandingsDto standingsDto)
      throws ValidationException, NotFoundException {
    LOG.trace("update({})", standingsDto);

    var standingsCollection = validator.validate(standingsDto);

    // Remove all old standings
    standingDao.deleteAllByTournamentId(standingsDto.id());

    // Save new standings
    standingDao.saveAll(standingsCollection);

  }

  @Override
  public TournamentStandingsDto getFirstRoundStandingsForTournamentById(long id) throws NotFoundException {
    LOG.trace("getFirstRoundStandingsForTournamentById({})", id);

    var tournament = dao.getById(id);

    var standings = standingDao.getPastRankingsFromParticipantsInTournamentWithId(id, tournament.getStartDate().minusMonths(12), tournament.getStartDate());

    LOG.trace("standings: {}", standings);

    Map<String, Integer> ranking = standings.stream()
        .map(s -> {
          var inc = 0;
          switch (s.getRoundReached()) {
            case 3:
              inc += 5;
              break;
            case 2:
              inc += 3;
              break;
            case 1:
              inc += 1;
              break;
            default:
              break;
          }
          return new AbstractMap.SimpleEntry<>(s.getParticipant().getHorseId() + " " + s.getParticipant().getName(), inc);
        })
        .collect(Collectors.groupingBy(AbstractMap.SimpleEntry::getKey, Collectors.summingInt(AbstractMap.SimpleEntry::getValue)));

    // Ranked by names
    var sortedRanking = new ArrayList<>(ranking.entrySet().stream().sorted(
        // Sort descending by points and names
        Comparator.comparingInt((Map.Entry<String, Integer> e) -> e.getValue())
            .reversed()
            .thenComparing(e -> e.getKey().split(" ")[1])
    ).map(Map.Entry::getKey).toList());

    var participants = participantDao.getAllByTournamentId(id).stream().sorted(Comparator.comparing(Participant::getName)).toList();

    // Add participants to ranking which have never been in a tournament in the past 12 months
    for (var p : participants) {
      if (!sortedRanking.contains(p.getHorseId() + " " + p.getName())) {
        sortedRanking.addLast(p.getHorseId() + " " + p.getName());
      }
    }

    Collection<Standing> standingsCollection = new ArrayList<>();
    // Create standings from position in sorted ranking list
    for (var p : participants) {
      var nameIndex = sortedRanking.indexOf(p.getHorseId() + " " + p.getName()) + 1;

      int entryNumber = switch (nameIndex) {
        case 1 -> 1;
        case 2 -> 3;
        case 3 -> 5;
        case 4 -> 7;
        case 5 -> 8;
        case 6 -> 6;
        case 7 -> 4;
        default ->
          2; // case 8
      };

      standingsCollection.add(new Standing(p, entryNumber, 0));
    }

    LOG.debug("Ranking by names: {}", sortedRanking);

    return new TournamentStandingsDto(tournament.getId(), tournament.getName(),
        participants.stream().map(mapper::entityToDetail)
            .toArray(ParticipantDto[]::new),
        mapper.standingsCollectionToStandingsTreeDto(standingsCollection));
  }

}