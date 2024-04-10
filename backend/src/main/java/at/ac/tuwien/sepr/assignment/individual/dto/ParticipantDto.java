package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

/**
 * Represents a DTO (Data Transfer Object) for a participant.
 *
 * @param id          The ID of the participant.
 * @param horseId     The ID of the horse associated with the participant.
 * @param name        The name of the participant.
 * @param dateOfBirth The date of birth of the participant.
 */
public record ParticipantDto(
    Long id,
    Long horseId,
    String name,
    LocalDate dateOfBirth
) {
}
