package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Validates tournament-related data.
 */
@Component
public class TournamentValidator {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());


  private final TournamentMapper mapper;

  /**
   * Constructs a new TournamentValidator with the specified mapper.
   *
   * @param mapper the mapper for DTO-entity conversion
   */
  public TournamentValidator(TournamentMapper mapper) {
    this.mapper = mapper;
  }

  /**
   * Validates the new standings for a tournament.
   *
   * @param newStandings the new standings to validate
   * @return a collection of valid tournament standings
   * @throws ValidationException if the new standings are not valid
   */
  public Collection<StandingDto> validate(TournamentStandingsDto newStandings)
      throws ValidationException {
    LOG.trace("validate({})", newStandings);

    List<String> validationErrors = new ArrayList<>();

    validateHelper(3, validationErrors, newStandings.tree());

    var standingCollection = mapper.standingsTreeDtoToStandingsCollection(newStandings.tree(), validationErrors);
    LOG.trace("standings: {}, {}", standingCollection.size(), standingCollection);

    if (!validationErrors.isEmpty()) {
      throw new ValidationException("Validation of tournament failed", validationErrors);
    }

    return standingCollection;
  }

  /**
   * Validates a tournament creation request.
   *
   * @param tournamentCreateDto the DTO representing the tournament creation request
   * @throws ValidationException if the request is not valid
   */
  public void validate(TournamentCreateDto tournamentCreateDto) throws ValidationException {
    LOG.trace("validate({})", tournamentCreateDto);

    List<String> validationErrors = new ArrayList<>();

    if (tournamentCreateDto.name() == null) {
      validationErrors.add("The name of the tournament is required");
    } else if (tournamentCreateDto.name().length() > 20) {
      validationErrors.add("The name of the tournament must not be longer than 20 letters.");
    }

    if (tournamentCreateDto.endDate() == null) {
      validationErrors.add("The end date is required");
    }

    if (tournamentCreateDto.startDate() == null) {
      validationErrors.add("The start date is required");
    }

    if (tournamentCreateDto.participants() == null) {
      validationErrors.add("The participants are required");
    } else if (tournamentCreateDto.participants().length != 8) {
      validationErrors.add("A tournament must have exactly 8 participants");
    }

    if (tournamentCreateDto.startDate() != null && tournamentCreateDto.endDate() != null
        && tournamentCreateDto.endDate().isBefore(tournamentCreateDto.startDate())) {
      validationErrors.add("The end date %s must be after the start date %s".formatted(tournamentCreateDto.endDate(), tournamentCreateDto.startDate()));
    }

    if (!validationErrors.isEmpty()) {
      throw new ValidationException("Validation of tournament failed", validationErrors);
    }

  }

  private void validateHelper(int level, List<String> errors, TournamentStandingsTreeDto current) {
    LOG.trace("validateHelper({}, {}, {})", level, errors, current);

    if (current.branches() == null) {
      // First round
      return;
    }

    var left = current.branches()[0];

    if (left != null) {
      validateHelper(level - 1, errors, left);
    }

    var right = current.branches()[1];

    if (right != null) {
      validateHelper(level - 1, errors, right);
    }

    var winner = current.thisParticipant();
    if (winner != null && Arrays.stream(current.branches())
        .map(TournamentStandingsTreeDto::thisParticipant)
        .filter(Objects::nonNull)
        .noneMatch(b -> b.horseId().longValue() == winner.horseId().longValue())
    ) {
      errors.add("Participant %s in round %d does not exist in previous rounds.".formatted(winner.name(), level + 1));
    }

    if (winner != null && Arrays.stream(current.branches())
        .map(TournamentStandingsTreeDto::thisParticipant).anyMatch(Objects::isNull)) {
      errors.add(
          "Participant %s cannot be added to round %d because previous rounds have missing participants.".formatted(winner.name(), level + 1));
    }

  }
}
