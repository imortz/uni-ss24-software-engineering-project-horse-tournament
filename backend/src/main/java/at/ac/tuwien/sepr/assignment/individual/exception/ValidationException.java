package at.ac.tuwien.sepr.assignment.individual.exception;

import java.util.List;

/**
 * Exception that signals that data coming from outside the backend is invalid.
 * This exception indicates that the data violates some invariant constraint,
 * rather than one imposed by the current data in the system.
 * It contains a list of all validations that failed when validating the piece of data in question.
 */
public class ValidationException extends ErrorListException {

  /**
   * Constructs a new ValidationException with the specified message summary and list of errors.
   *
   * @param messageSummary a summary message describing the validation failure.
   * @param errors a list of detailed error messages describing each validation failure.
   */
  public ValidationException(String messageSummary, List<String> errors) {
    super("Failed validations", messageSummary, errors);
  }
}
