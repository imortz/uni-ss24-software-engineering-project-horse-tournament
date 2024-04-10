package at.ac.tuwien.sepr.assignment.individual.entity;

import java.util.Objects;

/**
 * Represents a standing in a competition.
 */
public class Standing {

  private Participant participant;
  private Integer entryNumber;
  private Integer roundReached;

  /**
   * Constructs a new Standing instance.
   *
   * @param participant  The participant associated with the standing.
   * @param entryNumber  The entry number of the participant in the competition.
   * @param roundReached The round reached by the participant in the competition.
   */
  public Standing(Participant participant, Integer entryNumber, Integer roundReached) {
    this.participant = participant;
    this.entryNumber = entryNumber;
    this.roundReached = roundReached;
  }

  /**
   * Gets the participant associated with the standing.
   *
   * @return the participant associated with the standing.
   */
  public Participant getParticipant() {
    return participant;
  }

  /**
   * Gets the entry number of the participant in the competition.
   *
   * @return the entry number of the participant in the competition.
   */
  public Integer getEntryNumber() {
    return entryNumber;
  }

  /**
   * Gets the round reached by the participant in the competition.
   *
   * @return the round reached by the participant in the competition.
   */
  public Integer getRoundReached() {
    return roundReached;
  }

  /**
   * Returns a string representation of the standing.
   *
   * @return a string representation of the standing.
   */
  @Override
  public String toString() {
    return "Standing{"
        + "participant=" + participant
        + ", entryNumber=" + entryNumber
        + ", roundReached=" + roundReached
        + '}';
  }
}
