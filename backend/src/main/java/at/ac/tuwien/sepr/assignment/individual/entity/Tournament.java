package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;

/**
 * Represents a tournament.
 */
public class Tournament {
  private Long id;
  private String name;
  private LocalDate startDate;
  private LocalDate endDate;

  private Participant[] participants = null;

  /**
   * Constructs a new Tournament instance.
   *
   * @param id The ID of the tournament.
   * @param name The name of the tournament.
   * @param startDate The start date of the tournament.
   * @param endDate The end date of the tournament.
   */
  public Tournament(Long id, String name, LocalDate startDate, LocalDate endDate) {
    this.id = id;
    this.name = name;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  /**
   * Gets the ID of the tournament.
   *
   * @return the ID of the tournament.
   */
  public Long getId() {
    return id;
  }

  /**
   * Gets the name of the tournament.
   *
   * @return the name of the tournament.
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the start date of the tournament.
   *
   * @return the start date of the tournament.
   */
  public LocalDate getStartDate() {
    return startDate;
  }

  /**
   * Gets the end date of the tournament.
   *
   * @return the end date of the tournament.
   */
  public LocalDate getEndDate() {
    return endDate;
  }

  /**
   * Gets the participants of the tournament.
   *
   * @return the participants of the tournament.
   */
  public Participant[] getParticipants() {
    return participants;
  }

  /**
   * Sets the participants of the tournament.
   *
   * @param participants the participants of the tournament.
   */
  public void setParticipants(Participant[] participants) {
    this.participants = participants;
  }
}
