package at.ac.tuwien.sepr.assignment.individual.dto;

/**
 * Represents a DTO (Data Transfer Object) for tournament standings tree structure.
 *
 * @param thisParticipant The DTO representing the participant associated with this node in the standings tree.
 * @param branches         An array of TournamentStandingsTreeDto representing the branches of this node,
 *                         i.e., the standings of participants below this participant in the tree structure.
 */
public record TournamentStandingsTreeDto(
    ParticipantDto thisParticipant,
    TournamentStandingsTreeDto[] branches
) {
}
