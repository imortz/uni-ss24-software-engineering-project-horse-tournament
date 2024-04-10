package at.ac.tuwien.sepr.assignment.individual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main entry point for the application.
 */
@SpringBootApplication
public class SeprIndividualAssignmentApplication {


  /**
   * Constructor for application class
   */
  public SeprIndividualAssignmentApplication() {

  }
  /**
   * The main method of the application.
   * It initializes and starts the Spring Boot application.
   *
   * @param args The command-line arguments passed to the application.
   */
  public static void main(String[] args) {
    SpringApplication.run(SeprIndividualAssignmentApplication.class, args);
  }

}
