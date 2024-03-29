package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Standing implements Comparable<Standing> {

  private TournamentParticipant participant;
  private Integer entryNumber;
  private Integer roundReached;

  public Standing(TournamentParticipant participant, Integer entryNumber, Integer roundReached) {
    this.participant = participant;
    this.entryNumber = entryNumber;
    this.roundReached = roundReached;
  }

  public TournamentParticipant getParticipant() {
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

}
