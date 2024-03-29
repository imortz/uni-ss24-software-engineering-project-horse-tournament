package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Component
public class TournamentValidator {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());


  private final TournamentMapper mapper;

  public TournamentValidator(TournamentMapper mapper) {
    this.mapper = mapper;
  }

  /**
   * Checks for errors in new standings
   *
   * @param newStandings        the new standings which should be validated
   * @return a collection of valid tournament standings
   * @throws ValidationException if new standings are not valid
   */
  public Collection<StandingDetailDto> validate(TournamentStandingsDto newStandings)
      throws ValidationException {
    LOG.trace("validate({})", newStandings);

    List<String> validationErrors = new ArrayList<>();

    validateHelper(3, validationErrors, newStandings.tree());

    var standingCollection = mapper.standingsTreeDtoToStandingsCollection(newStandings.tree(), validationErrors);

    if (!validationErrors.isEmpty()) {
      throw new ValidationException("Validation of tournament failed", validationErrors);
    }

    return standingCollection;
  }


  private void validateHelper(int level, List<String> errors, TournamentStandingsTreeDto current) {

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

    var winner = current.thisStanding();
    if (winner != null && Arrays.stream(current.branches())
        .map(TournamentStandingsTreeDto::thisStanding)
        .filter(Objects::nonNull)
        .noneMatch(b -> b.participant().horseId().longValue() == winner.participant().horseId().longValue())
    ) {
      errors.add("Participant %s in round %d does not exist in previous rounds.".formatted(winner.participant().name(), level + 1));
    }

    if (winner != null && Arrays.stream(current.branches())
        .map(TournamentStandingsTreeDto::thisStanding).anyMatch(Objects::isNull)) {
      errors.add(
          "Participant %s cannot be added to round %d because previous rounds have missing participants.".formatted(winner.participant().name(), level + 1));
    }

  }
}
