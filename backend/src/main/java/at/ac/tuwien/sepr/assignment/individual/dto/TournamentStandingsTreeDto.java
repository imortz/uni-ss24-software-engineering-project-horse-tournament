package at.ac.tuwien.sepr.assignment.individual.dto;

public record TournamentStandingsTreeDto(
    ParticipantDto thisParticipant,
    TournamentStandingsTreeDto[] branches
) {
}
