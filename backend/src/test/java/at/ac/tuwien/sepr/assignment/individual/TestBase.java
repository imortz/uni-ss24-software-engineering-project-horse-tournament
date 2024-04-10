package at.ac.tuwien.sepr.assignment.individual;

import at.ac.tuwien.sepr.assignment.individual.persistence.DataGeneratorBean;

import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Base class for test classes.
 */
public abstract class TestBase {

  @Autowired
  DataGeneratorBean dataGenerator;

  /**
   * Setup method executed before each test method.
   *
   * @throws SQLException if an SQL exception occurs
   */
  @BeforeEach
  public void setupDb() throws SQLException {
    dataGenerator.generateData();
  }

  /**
   * Teardown method executed after each test method.
   *
   * @throws SQLException if an SQL exception occurs
   */
  @AfterEach
  public void tearDownDb() throws SQLException {
    dataGenerator.clearData();
  }
}
