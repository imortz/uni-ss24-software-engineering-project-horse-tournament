package at.ac.tuwien.sepr.assignment.individual.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Represents a DTO (Data Transfer Object) for searching standings within a specified time range.
 *
 * @param tournamentId The ID of the tournament for which standings are being searched.
 * @param from         The start date of the time range for the search.
 * @param to           The end date of the time range for the search.
 */
public record StandingSearchDto(
    long tournamentId,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate from,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate to
) {
}
