package at.ac.tuwien.sepr.assignment.individual.dto;

public record TournamentStandingsTreeDto(
    TournamentParticipantDetailDto thisParticipant,
    TournamentStandingsTreeDto[] branches
) {
}
