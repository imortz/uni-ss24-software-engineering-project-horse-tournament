package at.ac.tuwien.sepr.assignment.individual.dto;

import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;

public record TournamentStandingsDto(
    Long id,
    String name,
    TournamentParticipant[] participants,

    TournamentStandingsTreeDto tree

) {
}
