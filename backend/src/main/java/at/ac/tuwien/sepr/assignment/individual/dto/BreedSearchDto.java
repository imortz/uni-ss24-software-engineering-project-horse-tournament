package at.ac.tuwien.sepr.assignment.individual.dto;

/**
 * DTO to bundle the query parameters used in searching breeds.
 *
 * @param name name
 * @param limit limit
 */
public record BreedSearchDto(
    String name,
    Integer limit
) {
}
