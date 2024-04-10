package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

/**
 * Represents a DTO (Data Transfer Object) for listing tournaments.
 *
 * @param id        The ID of the tournament.
 * @param name      The name of the tournament.
 * @param startDate The start date of the tournament.
 * @param endDate   The end date of the tournament.
 */
public record TournamentListDto(
    Long id,
    String name,
    LocalDate startDate,
    LocalDate endDate
) {
}
