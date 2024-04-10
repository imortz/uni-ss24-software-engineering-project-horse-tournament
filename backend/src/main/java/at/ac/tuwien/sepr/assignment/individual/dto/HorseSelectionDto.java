package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

/**
 * Represents a simplified DTO (Data Transfer Object) for selecting horses.
 * This DTO includes essential information about a horse for selection purposes.
 *
 * @param id           The ID of the horse.
 * @param name         The name of the horse.
 * @param dateOfBirth  The date of birth of the horse.
 */
public record HorseSelectionDto(
    long id,
    String name,
    LocalDate dateOfBirth
) {

  /**
   * Returns a string representation of the HorseSelectionDto object.
   *
   * @return A string representing the HorseSelectionDto object.
   */
  @Override
  public String toString() {
    return "HorseSelectionDto{"
        + "id=" + id
        + ", name='" + name + '\''
        + ", dateOfBirth=" + dateOfBirth
        + '}';
  }
}
