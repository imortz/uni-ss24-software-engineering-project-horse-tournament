package at.ac.tuwien.sepr.assignment.individual.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record StandingSearchDto(

    long tournamentId,

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate from,

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate to
) {
}
