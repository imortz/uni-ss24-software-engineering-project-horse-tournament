package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Component
public class TournamentValidator {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());


  /**
   * Checks for errors in new standings
   *
   * @param savedStandings      the standings from the persistent data store
   * @param newStandings        the new standings which should be validated
   * @param updatedParticipants updated participants
   * @throws ValidationException if new standings are not valid
   * @throws ConflictException   if new standings are in conflict with saved standings
   */
  public void validate(TournamentStandingsTreeDto savedStandings, TournamentStandingsTreeDto newStandings,
                       List<TournamentParticipantDetailDto> updatedParticipants)
      throws ValidationException, ConflictException {
    LOG.trace("validate({})", newStandings);
    List<String> validationErrors = new ArrayList<>();

    validateHelper(3, validationErrors, newStandings);

    if (!validationErrors.isEmpty()) {
      throw new ValidationException("Validation of tournament failed", validationErrors);
    }

    List<TournamentParticipantDetailDto> immutableParticipants = new ArrayList<>();
    conflictCheckHelper(3, immutableParticipants, savedStandings);
    LOG.trace("immutable participants: {}", immutableParticipants);

    var conflicts = new ArrayList<String>();

    immutableParticipants.forEach(ip -> {
      if (!updatedParticipants.contains(ip)) {
        conflicts.add(
            "Participant %s in round %d has been altered, even tough winner in next round has been determined.".formatted(ip.name(), ip.roundReached()));
      }
    });

    if (!conflicts.isEmpty()) {
      throw new ConflictException("Conflicts while updating tournament standings", conflicts);
    }
  }

  private void conflictCheckHelper(int level, List<TournamentParticipantDetailDto> participants, TournamentStandingsTreeDto current) {
    if (current.branches() == null) {
      // First round
      return;
    }

    var left = current.branches()[0];

    if (left != null) {
      conflictCheckHelper(level - 1, participants, left);
    }

    var right = current.branches()[1];

    if (right != null) {
      conflictCheckHelper(level - 1, participants, right);
    }

    var winner = current.thisParticipant();
    if (winner != null) {
      participants.addAll(
          Arrays.stream(current.branches())
              .map(TournamentStandingsTreeDto::thisParticipant)
              .filter(Objects::nonNull)
              .toList()
      );
    }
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
