package at.ac.tuwien.sepr.assignment.individual.mapper;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseSelectionDto;
import at.ac.tuwien.sepr.assignment.individual.dto.StandingDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.ParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.entity.Participant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Mapper class for mapping between entity objects and DTOs related to tournaments.
 */
@Component
public class TournamentMapper {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  /**
   * Constructor for tournament mapper
   */
  public TournamentMapper() {
  }

  /**
   * Convert a tournament entity object to a {@link TournamentListDto}.
   *
   * @param tournament the tournament to convert
   * @return the converted {@link TournamentListDto}
   */
  public TournamentListDto entityToListDto(Tournament tournament) {
    LOG.trace("entityToListDto({})", tournament);
    if (tournament == null) {
      return null;
    }

    return new TournamentListDto(tournament.getId(), tournament.getName(), tournament.getStartDate(), tournament.getEndDate());
  }

  /**
   * Convert a collection of standings to a tournament standings tree DTO.
   *
   * @param standings the collection of standings to convert
   * @return the converted tournament standings tree DTO
   */
  public TournamentStandingsTreeDto standingsCollectionToStandingsTreeDto(Collection<Standing> standings) {
    LOG.trace("standingsCollectionToStandingsTreeDto({})", standings);

    // Find tournament winner if exists
    var winner = standings.stream().filter(p -> p.getRoundReached() == 3).findFirst().orElse(null);

    return new TournamentStandingsTreeDto(
        entityToDetail(winner != null ? winner.getParticipant() : null),
        // Build tree recursively
        standingsCollectionToStandingsTreeDtoHelper(standings, 2, 0, 8, winner != null ? winner.getParticipant() : null)
    );
  }

  private TournamentStandingsTreeDto[] standingsCollectionToStandingsTreeDtoHelper(Collection<Standing> standings, int level, int entryFrom, int entryTo,
                                                                                   Participant winner) {
    LOG.trace("standingsCollectionToStandingsTreeDtoHelper({}, {}, {}, {})", standings, level, entryFrom, entryTo);

    if (level == -1) {
      return null;
    }

    var branches = new TournamentStandingsTreeDto[2];

    int range = (int) Math.pow(2, level);

    var upper = standings.stream()
        .filter(
            p -> (p.getRoundReached() == level || (winner != null && winner.getId() == p.getParticipant().getId())) && p.getEntryNumber() > entryFrom
                && p.getEntryNumber() <= entryTo - range)
        .findFirst().map(Standing::getParticipant).orElse(null);
    var lower = standings.stream()
        .filter(
            p -> (p.getRoundReached() == level || (winner != null && winner.getId() == p.getParticipant().getId())) && p.getEntryNumber() > entryFrom + range
                && p.getEntryNumber() <= entryTo)
        .findFirst().map(Standing::getParticipant).orElse(null);

    branches[0] = new TournamentStandingsTreeDto(entityToDetail(upper),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom, entryTo - range, upper));
    branches[1] = new TournamentStandingsTreeDto(entityToDetail(lower),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom + range, entryTo, lower));

    return branches;
  }

  /**
   * Convert a participant entity object to a participant DTO.
   *
   * @param p the participant to convert
   * @return the converted participant DTO
   */
  public ParticipantDto entityToDetail(Participant p) {
    LOG.trace("entityToDetail({})", p);

    if (p == null) {
      return null;
    }
    return new ParticipantDto(p.getId(), p.getHorseId(), p.getName(), p.getDateOfBirth());
  }

  /**
   * Convert a tournament standings tree DTO to a collection of standings DTOs.
   *
   * @param standingsTreeDto the tournament standings tree DTO to convert
   * @param validationErrors the list to populate with any validation errors encountered during conversion
   * @return the collection of standings DTOs
   */
  public Collection<StandingDto> standingsTreeDtoToStandingsCollection(TournamentStandingsTreeDto standingsTreeDto, List<String> validationErrors) {
    LOG.trace("standingsTreeDtoToStandingsCollection({}, {})", standingsTreeDto, validationErrors);

    Set<StandingDto> standings = new HashSet<>();

    standingsTreeDtoToTournamentParticipantsHelper(3, standings, standingsTreeDto, 1, new HashMap<>(), validationErrors);

    return standings.stream().filter(s1 -> Objects.equals(standings.stream()
        .filter(s2 -> Objects.equals(s2.participant().id(), s1.participant().id()))
        .map(StandingDto::roundReached).max(Comparator.naturalOrder()).orElse(null), s1.roundReached())
    ).toList();
  }

  private void standingsTreeDtoToTournamentParticipantsHelper(int level, Set<StandingDto> participants, TournamentStandingsTreeDto node, int number,
                                                              Map<Long, Integer> horseToEntryNumber, List<String> validationErrors) {
    LOG.trace("standingsTreeDtoToTournamentParticipantsHelper({}, {}, {}, {}, {}, {})", level, participants, node, number, horseToEntryNumber,
        validationErrors);

    var s = node.thisParticipant();

    int range = (int) Math.pow(2, level - 1);

    var left = node.branches() != null ? node.branches()[0] : null;

    if (left != null) {
      standingsTreeDtoToTournamentParticipantsHelper(level - 1, participants, left, number, horseToEntryNumber, validationErrors);
    }

    var right = node.branches() != null ? node.branches()[1] : null;

    if (right != null) {
      standingsTreeDtoToTournamentParticipantsHelper(level - 1, participants, right, number + range, horseToEntryNumber, validationErrors);
    }

    if (s != null) {

      if (node.branches() == null) {
        // First round

        if (horseToEntryNumber.containsKey(s.horseId())) {
          validationErrors.add(
              "Participant %s with entry number %d is already present in tournament. The first occurrence is at entry number %d"
                  .formatted(s.name(), number, horseToEntryNumber.get(s.horseId())));
        } else {
          horseToEntryNumber.put(s.horseId(), number);
        }
      }

      var entryNumber = horseToEntryNumber.get(s.horseId());
      LOG.trace("Add: {}, {}, {}", s, entryNumber, level);

      participants.add(new StandingDto(s, entryNumber, level));
    }
  }
}
