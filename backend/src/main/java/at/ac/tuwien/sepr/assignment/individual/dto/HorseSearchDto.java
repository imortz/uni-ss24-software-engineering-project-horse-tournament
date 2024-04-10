package at.ac.tuwien.sepr.assignment.individual.dto;

import at.ac.tuwien.sepr.assignment.individual.type.Sex;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

/**
 * DTO to bundle the query parameters used in searching horses.
 * Each field can be null, in which case this field is not filtered by.
 *
 * @param name name
 * @param sex sex
 * @param bornEarliest bornEarliest
 * @param bornLatest bornLatest
 * @param breed breed
 * @param limit limit
 */
public record HorseSearchDto(
    String name,
    Sex sex,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate bornEarliest,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate bornLatest,
    String breed,
    Integer limit
) {
}
