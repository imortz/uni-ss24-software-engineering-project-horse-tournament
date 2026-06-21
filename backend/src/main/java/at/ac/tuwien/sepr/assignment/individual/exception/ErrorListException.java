package at.ac.tuwien.sepr.assignment.individual.exception;

import java.util.Collections;
import java.util.List;

/**
 * Common super class for exceptions that report a list of errors
 * back to the user, when the given data did not pass a certain kind of checks.
 */
public abstract class ErrorListException extends Exception {
  /**
   * list of errors
   */
  private final List<String> errors;
  /**
   * message summary
   */
  private final String messageSummary;
  /**
   * error list descriptor
   */
  private final String errorListDescriptor;

  /**
   * Constructor for error list exception
   *
   * @param errorListDescriptor error list descriptor
   * @param messageSummary      message summary
   * @param errors              errors
   */
  public ErrorListException(String errorListDescriptor, String messageSummary, List<String> errors) {
    super(messageSummary);
    this.errorListDescriptor = errorListDescriptor;
    this.messageSummary = messageSummary;
    this.errors = errors;
  }

  /**
   * See {@link Throwable#getMessage()} for general information about this method.
   *
   * <p>Note: this implementation produces the message
   * from the {@link #summary} and the list of {@link #errors}
   */
  @Override
  public String getMessage() {
    return "%s. %s: %s."
        .formatted(messageSummary, errorListDescriptor, String.join(", ", errors));
  }

  /**
   * Returns summary of error
   *
   * @return summary of error
   */
  public String summary() {
    return messageSummary;
  }

  /**
   * Returns list of errors
   *
   * @return list of errors
   */
  public List<String> errors() {
    return Collections.unmodifiableList(errors);
  }
}
