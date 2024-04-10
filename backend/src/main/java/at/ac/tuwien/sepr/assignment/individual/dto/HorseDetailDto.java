package at.ac.tuwien.sepr.assignment.individual.dto;

import at.ac.tuwien.sepr.assignment.individual.type.Sex;

import java.time.LocalDate;

/**
 * Represents a Data Transfer Object (DTO) for detailed information about a horse.
 * This DTO contains information such as the horse's ID, name, sex, date of birth, height, weight,
 * and details about its breed.
 *
 * @param id          id
 * @param name        name
 * @param sex         sex
 * @param dateOfBirth dateOfBirth
 * @param height      height
 * @param weight      weight
 * @param breed       breed
 */
public record HorseDetailDto(
    Long id,
    String name,
    Sex sex,
    LocalDate dateOfBirth,
    float height,
    float weight,
    BreedDto breed
) {
  /**
   * Create a new instance of HorseDetailDto with the specified ID.
   *
   * @param newId The new ID for the horse detail DTO.
   * @return A new instance of HorseDetailDto with the specified ID.
   */
  public HorseDetailDto withId(long newId) {
    return new HorseDetailDto(
        newId,
        name,
        sex,
        dateOfBirth,
        height,
        weight,
        breed);
  }
}
