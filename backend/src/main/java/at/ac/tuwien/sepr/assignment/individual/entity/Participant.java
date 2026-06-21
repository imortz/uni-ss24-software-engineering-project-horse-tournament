package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a participant in an event or competition.
 */
public class Participant {

  private long id;
  private Long horseId;

  private String name;

  private LocalDate dateOfBirth;


  /**
   * Constructs a new Participant instance.
   *
   * @param id           the ID of the participant.
   * @param horseId      the ID of the horse associated with the participant.
   * @param name         the name of the participant.
   * @param dateOfBirth  the date of birth of the participant.
   */
  public Participant(Long id, Long horseId, String name, LocalDate dateOfBirth) {
    this.id = id;
    this.horseId = horseId;
    this.name = name;
    this.dateOfBirth = dateOfBirth;
  }


  /**
   * Gets the ID of the participant.
   *
   * @return the ID of the participant.
   */
  public long getId() {
    return id;
  }

  /**
   * Gets the ID of the horse associated with the participant.
   *
   * @return the ID of the horse associated with the participant.
   */
  public Long getHorseId() {
    return horseId;
  }

  /**
   * Gets the name of the participant.
   *
   * @return the name of the participant.
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the date of birth of the participant.
   *
   * @return the date of birth of the participant.
   */
  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  /**
   * Returns a string representation of the participant.
   *
   * @return a string representation of the participant.
   */
  @Override
  public String toString() {
    return "Participant{"
        + "id=" + id
        + ", horseId=" + horseId
        + ", name='" + name + '\''
        + ", dateOfBirth=" + dateOfBirth
        + '}';
  }
}
