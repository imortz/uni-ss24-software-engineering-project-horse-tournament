package at.ac.tuwien.sepr.assignment.individual.dto;

/**
 * Represents a DTO (Data Transfer Object) for creating a participant.
 *
 * @param horseId      The ID of the horse associated with the participant.
 * @param tournamentId The ID of the tournament in which the participant is being created.
 */
public record ParticipantCreateDto(
    Long horseId,
    Long tournamentId
) {
}
