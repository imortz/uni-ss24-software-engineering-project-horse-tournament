package at.ac.tuwien.sepr.assignment.individual.rest;

/**
 * Represents a DTO (Data Transfer Object) for sending a not found error message in REST responses.
 *
 * @param message The error message indicating that the requested resource was not found.
 */
public record NotFoundErrorRestDto(
    String message
) {
}
