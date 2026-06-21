package at.ac.tuwien.sepr.assignment.individual.exception;

/**
 * Exception used to signal unexpected and unrecoverable errors.
 */
public class FatalException extends RuntimeException {

  /**
   * Constructor for fatal exceptions
   *
   * @param message message
   */
  public FatalException(String message) {
    super(message);
  }

  /**
   * Constructor for fatal exceptions
   *
   * @param cause cause
   */
  public FatalException(Throwable cause) {
    super(cause);
  }


  /**
   * Constructor for fatal exceptions
   *
   * @param message message
   * @param cause   cause
   */
  public FatalException(String message, Throwable cause) {
    super(message, cause);
  }
}
