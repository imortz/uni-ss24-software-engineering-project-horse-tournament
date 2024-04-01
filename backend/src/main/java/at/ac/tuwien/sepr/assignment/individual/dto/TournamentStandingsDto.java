package at.ac.tuwien.sepr.assignment.individual.dto;


public record TournamentStandingsDto(
    Long id,
    String name,
    ParticipantDto[] participants,

    TournamentStandingsTreeDto tree

) {


}
