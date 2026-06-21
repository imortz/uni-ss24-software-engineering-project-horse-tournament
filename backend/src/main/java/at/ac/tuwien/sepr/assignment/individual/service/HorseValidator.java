package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.BreedDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseDetailDto;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import java.lang.invoke.MethodHandles;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Component responsible for validating horse data and checking for conflicts.
 */
@Component
public class HorseValidator {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  private final BreedService breedService;

  /**
   * Constructor for HorseValidator.
   *
   * @param breedService The service for managing horse breeds.
   */
  public HorseValidator(BreedService breedService) {
    this.breedService = breedService;
  }

  /**
   * Validates the given horse data.
   *
   * @param horse The horse data to validate.
   * @throws ValidationException If the validation fails, containing validation error messages.
   */
  public void validate(HorseDetailDto horse) throws ValidationException {
    LOG.trace("validate({})", horse);
    List<String> validationErrors = new ArrayList<>();

    if (horse.name() == null) {
      validationErrors.add("No name given");
    } else if (horse.name().length() > 20) {
      validationErrors.add("Name for horse is too long. (Max. 20 letters)");
    }

    if (horse.sex() == null) {
      validationErrors.add("No sex given");
    }
    if (horse.height() == 0L) {
      validationErrors.add("No height given");
    }
    if (horse.weight() == 0L) {
      validationErrors.add("No weight given");
    }
    if (horse.dateOfBirth() == null) {
      validationErrors.add("No date of birth given");
    }

    if (horse.height() <= 0 || horse.height() > 3) {
      validationErrors.add("Horse height must be bigger than 0 and at max 3 m");
    }
    if (horse.weight() <= 0 || horse.weight() > 2000) {
      validationErrors.add("Horse weight must be bigger than 0 and at max 2000 kg");
    }

    if (horse.dateOfBirth() != null && !LocalDate.now().isAfter(horse.dateOfBirth())) {
      validationErrors.add("Horse date of birth must be a day in the past");
    }

    if (!validationErrors.isEmpty()) {
      throw new ValidationException("Validation of horse failed", validationErrors);
    }

  }

  /**
   * Checks for conflicts in the given horse data.
   *
   * @param horse The horse data to check for conflicts.
   * @throws ConflictException If conflicts are found, containing conflict error messages.
   */
  public void checkConflicts(HorseDetailDto horse) throws ConflictException {
    LOG.trace("checkConflicts({})", horse);
    List<String> conflicts = new ArrayList<>();

    if (horse.breed() != null && !doesBreedExist(horse.breed().id())) {
      conflicts.add("Breed with ID " + horse.breed().id() + " does not exist");
    }

    if (!conflicts.isEmpty()) {
      throw new ConflictException("Conflict check of horse failed", conflicts);
    }

  }

  /**
   * Checks if a breed with the given ID exists.
   *
   * @param breedId The ID of the breed to check.
   * @return True if the breed exists, false otherwise.
   */
  private boolean doesBreedExist(long breedId) {
    return breedService.allBreeds().anyMatch(b -> b.id() == breedId);
  }

}
