package at.ac.tuwien.sepr.assignment.individual.mapper;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseSelectionDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        Arrays.stream(tournament.getParticipants()).map(this::tournamentParticipantToHorse).toArray(HorseSelectionDto[]::new));
  }

  public TournamentStandingsDto entityToStandingsDto(Tournament tournament) {
    LOG.trace("entityToStandingsDto({})", tournament);
    if (tournament == null) {
      return null;
    }

    TournamentStandingsTreeDto tree = buildStandingsTreeFromTournament(tournament);

    return new TournamentStandingsDto(tournament.getId(), tournament.getName(), tournament.getParticipants(), tree);
  }

  private TournamentStandingsTreeDto buildStandingsTreeFromTournament(Tournament tournament) {
    // tournament winner if exists
    var winner = Arrays.stream(tournament.getParticipants()).filter(p -> p.getRoundReached() == 3).findFirst().orElse(null);

    return new TournamentStandingsTreeDto(
        entityToDetail(winner),
        // Build tree recursively
        buildStandingsTreeFromTournamentHelper(tournament, 2, 0, 8)
    );
  }

  private TournamentStandingsTreeDto[] buildStandingsTreeFromTournamentHelper(Tournament tournament, int level, int entryFrom, int entryTo) {
    if (level == -1) {
      return null;
    }

    var branches = new TournamentStandingsTreeDto[2];

    int range = (int) Math.pow(2, level);
    var upper = Arrays.stream(tournament.getParticipants())
        .filter(p -> p.getRoundReached() == level && p.getEntryNumber() > entryFrom && p.getEntryNumber() <= entryTo - range)
        .findFirst().orElse(null);
    var lower = Arrays.stream(tournament.getParticipants())
        .filter(p -> p.getRoundReached() == level && p.getEntryNumber() > entryFrom + range && p.getEntryNumber() <= entryTo)
        .findFirst().orElse(null);

    branches[0] = new TournamentStandingsTreeDto(entityToDetail(upper),
        buildStandingsTreeFromTournamentHelper(tournament, level - 1, entryFrom, entryTo - range));
    branches[1] = new TournamentStandingsTreeDto(entityToDetail(lower),
        buildStandingsTreeFromTournamentHelper(tournament, level - 1, entryFrom + range, entryTo));

    return branches;
  }

  private HorseSelectionDto tournamentParticipantToHorse(TournamentParticipant tournamentParticipant) {
    return new HorseSelectionDto(tournamentParticipant.getHorseId(), tournamentParticipant.getName(), tournamentParticipant.getDateOfBirth());
  }

  private TournamentParticipantDetailDto entityToDetail(TournamentParticipant p) {
    if (p == null) {
      return null;
    }

    return new TournamentParticipantDetailDto(p.getId(), p.getHorseId(), p.getName(), p.getDateOfBirth(), p.getTournamentId(), p.getEntryNumber(),
        p.getRoundReached());
  }

  public List<TournamentParticipantDetailDto> standingsTreeDtoToTournamentParticipants(TournamentStandingsTreeDto standingsTreeDto) {
    List<TournamentParticipantDetailDto> participants = new ArrayList<>();
    standingsTreeDtoToTournamentParticipantsHelper(3, participants, standingsTreeDto);
    return participants;
  }

  private void standingsTreeDtoToTournamentParticipantsHelper(int level, List<TournamentParticipantDetailDto> participants, TournamentStandingsTreeDto node) {
    var p = node.thisParticipant();
    if (p != null) {
      participants.add(node.thisParticipant());
    }

    if (node.branches() == null) {
      return;
    }

    var left = node.branches()[0];

    if (left != null) {
      standingsTreeDtoToTournamentParticipantsHelper(level - 1, participants, left);
    }

    var right = node.branches()[1];

    if (right != null) {
      standingsTreeDtoToTournamentParticipantsHelper(level - 1, participants, right);
    }

  }
}
