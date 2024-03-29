package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;
import java.util.Objects;

public record TournamentParticipantDto(
    Long horseId,
    String name,
    LocalDate dateOfBirth,
    Long tournamentId
) {


}
