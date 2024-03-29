package at.ac.tuwien.sepr.assignment.individual.dto;

public record TournamentStandingsTreeDto(
    StandingDetailDto thisStanding,
    TournamentStandingsTreeDto[] branches
) {
}
