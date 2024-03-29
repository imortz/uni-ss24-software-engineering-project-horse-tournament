package at.ac.tuwien.sepr.assignment.individual.mapper;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseSelectionDto;
import at.ac.tuwien.sepr.assignment.individual.dto.StandingDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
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
        entityToDetail(winner),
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

    branches[0] = new TournamentStandingsTreeDto(entityToDetail(upper),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom, entryTo - range));
    branches[1] = new TournamentStandingsTreeDto(entityToDetail(lower),
        standingsCollectionToStandingsTreeDtoHelper(standings, level - 1, entryFrom + range, entryTo));

    return branches;
  }

  public StandingDetailDto entityToDetail(Standing s) {
    if (s == null) {
      return null;
    }

    return new StandingDetailDto(entityToDetail(s.getParticipant()), s.getEntryNumber(),
        s.getRoundReached());
  }

  public TournamentParticipantDto entityToDetail(TournamentParticipant p) {
    if (p == null) {
      return null;
    }

    return new TournamentParticipantDto(p.getHorseId(), p.getName(), p.getDateOfBirth(), p.getTournamentId());
  }


  public Collection<StandingDetailDto> standingsTreeDtoToStandingsCollection(TournamentStandingsTreeDto standingsTreeDto, List<String> validationErrors) {
    List<StandingDetailDto> participants = new ArrayList<>();

    standingsTreeDtoToTournamentParticipantsHelper(3, participants, standingsTreeDto, 1, new HashMap<>(), validationErrors);

    return participants;
  }

  private void standingsTreeDtoToTournamentParticipantsHelper(int level, List<StandingDetailDto> participants, TournamentStandingsTreeDto node, int number,
                                                              Map<Long, Integer> horseToEntryNumber, List<String> validationErrors) {
    var s = node.thisStanding();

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

        if (horseToEntryNumber.containsKey(s.participant().horseId())) {
          validationErrors.add(
              "Participant %s with entry number %d is already present in tournament. The first occurrence is at entry number %d"
                  .formatted(s.participant().name(), number, horseToEntryNumber.get(s.participant().horseId())));
        } else {
          horseToEntryNumber.put(s.participant().horseId(), number);
        }
      }

      var entryNumber = horseToEntryNumber.get(s.participant().horseId());
      LOG.trace("Add: {}, {}, {}", s.participant(), entryNumber, level);

      participants.add(new StandingDetailDto(s.participant(), entryNumber, level));
    }
  }
}
