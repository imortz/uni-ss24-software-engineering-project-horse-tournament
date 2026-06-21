package at.ac.tuwien.sepr.assignment.individual.dto;

/**
 * Represents a DTO (Data Transfer Object) for tournament standings.
 *
 * @param id           The ID of the tournament.
 * @param name         The name of the tournament.
 * @param participants The array of participants in the tournament.
 * @param tree         The standings tree structure of the tournament.
 */
public record TournamentStandingsDto(
    Long id,
    String name,
    ParticipantDto[] participants,
    TournamentStandingsTreeDto tree
) {
}
