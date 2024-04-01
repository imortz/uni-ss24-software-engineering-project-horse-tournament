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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TournamentMapper {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  private HorseMapper mapper;

  public TournamentMapper(HorseMapper mapper) {
    this.mapper = mapper;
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
   * Convert a tournament entity object to a {@link TournamentCreateDto}.
   *
   * @param tournament the tournament to convert
   * @return the converted {@link TournamentCreateDto}
   */
  public TournamentCreateDto entityToCreateDto(Tournament tournament) {
    LOG.trace("entityToDetailDto({})", tournament);
    if (tournament == null) {
      return null;
    }

    return new TournamentCreateDto(tournament.getId(), tournament.getName(), tournament.getStartDate(), tournament.getEndDate(),
        Arrays.stream(tournament.getParticipants())
            .map(p -> new HorseSelectionDto(p.getHorseId(), p.getName(), p.getDateOfBirth()))
            .toArray(HorseSelectionDto[]::new)
    );
  }

  public TournamentStandingsTreeDto standingsCollectionToStandingsTreeDto(Collection<Standing> standings) {
    LOG.trace("standingsCollectionToStandingsTreeDto( {})", standings);

    // tournament winner if exists
    var winner = standings.stream().filter(p -> p.getRoundReached() == 3).findFirst().orElse(null);

    return new TournamentStandingsTreeDto(
        entityToDetail(winner != null ? winner.getParticipant() : null),
        // Build tree recursively
        standingsCollectionToStandingsTreeDtoHelper(standings, 2, 0, 8)
    );
  }

  private TournamentStandingsTreeDto[] standingsCollectionToStandingsTreeDtoHelper(Collection<Standing> standings, int level, int entryFrom, int entryTo) {
    if (level == -1) {
      return null;
    }

    var branches = new TournamentStandingsTreeDto[2];

    int range = (int) Math.pow(2, level);
    var upper = standings.stream()
        .filter(p -> p.getRoundReached() == level && p.getEntryNumber() > entryFrom && p.getEntryNumber() <= entryTo - range)
        .findFirst().orElse(null);
    var lower = standings.stream()
        .filter(p -> p.getRoundReached() == level && p.getEntryNumber() > entryFrom + range && p.getEntryNumber() <= entryTo)
        .findFirst().orElse(null);

    branches[0] = new TournamentStandingsTreeDto(entityToDetail(upper != null ? upper.getParticipant() : null),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom, entryTo - range));
    branches[1] = new TournamentStandingsTreeDto(entityToDetail(lower != null ? lower.getParticipant() : null),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom + range, entryTo));

    return branches;
  }

  public ParticipantDto entityToDetail(Participant p) {
    if (p == null) {
      return null;
    }
    return new ParticipantDto(p.getId(), p.getHorseId(), p.getName(), p.getDateOfBirth());
  }


  public Collection<StandingDto> standingsTreeDtoToStandingsCollection(TournamentStandingsTreeDto standingsTreeDto, List<String> validationErrors) {
    List<StandingDto> participants = new ArrayList<>();

    standingsTreeDtoToTournamentParticipantsHelper(3, participants, standingsTreeDto, 1, new HashMap<>(), validationErrors);

    return participants;
  }

  private void standingsTreeDtoToTournamentParticipantsHelper(int level, List<StandingDto> participants, TournamentStandingsTreeDto node, int number,
                                                              Map<Long, Integer> horseToEntryNumber, List<String> validationErrors) {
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
        // first round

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
