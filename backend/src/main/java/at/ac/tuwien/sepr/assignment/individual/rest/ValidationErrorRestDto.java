package at.ac.tuwien.sepr.assignment.individual.rest;

import java.util.List;

/**
 * Represents a DTO (Data Transfer Object) for validation errors.
 * This record encapsulates a message describing the validation error and a list of specific error messages.
 *
 * @param message The main message describing the validation error.
 * @param errors  A list of specific error messages related to the validation.
 */
public record ValidationErrorRestDto(
    String message,
    List<String> errors
) {
}
