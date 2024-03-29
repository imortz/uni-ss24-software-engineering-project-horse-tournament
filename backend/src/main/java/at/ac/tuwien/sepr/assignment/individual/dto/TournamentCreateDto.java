package at.ac.tuwien.sepr.assignment.individual.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Arrays;

public record TournamentCreateDto(
    Long id,
    String name,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate startDate,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate endDate,
    HorseSelectionDto[] participants
) {

  @Override
  public String toString() {
    return "TournamentCreateDto{"
        + "id=" + id
        + ", name='" + name + '\''
        + ", startDate=" + startDate
        + ", endDate=" + endDate
        + ", participants=" + Arrays.toString(participants)
        + '}';
  }
}
