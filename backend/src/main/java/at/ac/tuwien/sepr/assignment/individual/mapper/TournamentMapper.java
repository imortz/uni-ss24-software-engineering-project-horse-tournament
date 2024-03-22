package at.ac.tuwien.sepr.assignment.individual.mapper;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseSelectionDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.Arrays;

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

    return new TournamentListDto(
        tournament.getId(),
        tournament.getName(),
        tournament.getStartDate(),
        tournament.getEndDate()
    );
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

    return new TournamentCreateDto(
        tournament.getId(),
        tournament.getName(),
        tournament.getStartDate(),
        tournament.getEndDate(),
        Arrays.stream(tournament.getParticipants()).map(this::tournamentParticipantToHorse).toArray(HorseSelectionDto[]::new)
    );
  }

  private HorseSelectionDto tournamentParticipantToHorse(TournamentParticipant tournamentParticipant) {
    return new HorseSelectionDto(tournamentParticipant.getHorseId(), tournamentParticipant.getName(), tournamentParticipant.getDateOfBirth());
  }
}
