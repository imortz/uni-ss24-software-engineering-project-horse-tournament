package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

public record HorseSelectionDto(
    long id,
    String name,
    LocalDate dateOfBirth
) {

  @Override
  public String toString() {
    return "HorseSelectionDto{"
        + "id=" + id
        + ", name='" + name + '\''
        + ", dateOfBirth=" + dateOfBirth
        + '}';
  }
}
