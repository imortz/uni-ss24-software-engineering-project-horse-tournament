package at.ac.tuwien.sepr.assignment.individual.entity;

import java.util.Objects;

public class Standing implements Comparable<Standing> {

  private Participant participant;
  private Integer entryNumber;
  private Integer roundReached;

  public Standing(Participant participant, Integer entryNumber, Integer roundReached) {
    this.participant = participant;
    this.entryNumber = entryNumber;
    this.roundReached = roundReached;
  }

  public Participant getParticipant() {
    return participant;
  }

  public Integer getEntryNumber() {
    return entryNumber;
  }

  public Integer getRoundReached() {
    return roundReached;
  }

  @Override
  public int compareTo(Standing o) {
    if (roundReached > o.roundReached) {
      return 1;
    } else if (roundReached < o.roundReached) {
      return -1;
    }

    // roundReached == o.roundReached
    if (entryNumber > o.entryNumber) {
      return 1;
    } else if (entryNumber < o.entryNumber) {
      return -1;
    } else {
      return 0;
    }

  }


  @Override
  public String toString() {
    return "Standing{"
        + "participant=" + participant
        + ", entryNumber=" + entryNumber
        + ", roundReached=" + roundReached
        + '}';
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Standing standing = (Standing) o;
    return Objects.equals(participant, standing.participant) && Objects.equals(entryNumber, standing.entryNumber)
        && Objects.equals(roundReached, standing.roundReached);
  }

  @Override
  public int hashCode() {
    return Objects.hash(participant, entryNumber, roundReached);
  }

}
