package at.ac.tuwien.sepr.assignment.individual.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Arrays;

/**
 * Represents a DTO (Data Transfer Object) for creating a tournament.
 *
 * @param id           The ID of the tournament.
 * @param name         The name of the tournament.
 * @param startDate    The start date of the tournament.
 * @param endDate      The end date of the tournament.
 * @param participants An array of HorseSelectionDto representing the participants of the tournament.
 */
public record TournamentCreateDto(
    Long id,
    String name,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate startDate,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate endDate,
    HorseSelectionDto[] participants
) {

  /**
   * Returns a string representation of the tournament create DTO.
   *
   * @return a string representation of the tournament create DTO.
   */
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
