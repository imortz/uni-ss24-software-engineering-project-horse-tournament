package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

public record ParticipantDto(
    Long id,
    Long horseId,
    String name,
    LocalDate dateOfBirth
) {


}
