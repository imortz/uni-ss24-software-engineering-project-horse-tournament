package at.ac.tuwien.sepr.assignment.individual.rest;

import java.util.List;

/**
 * DTO to wrap conflict exception
 *
 * @param summary description of where this exceptions happened
 * @param errors  list of error descriptions
 */
public record ConflictErrorRestDto(
    String summary,
    List<String> errors
) {
}
