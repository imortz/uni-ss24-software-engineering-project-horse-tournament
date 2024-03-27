package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;
import java.util.Objects;

public class TournamentParticipant implements Comparable<TournamentParticipant> {

  private Long id;
  private Long horseId;

  private String name;

  private LocalDate dateOfBirth;

  private Long tournamentId;
  private Integer entryNumber;
  private Integer roundReached;

  public TournamentParticipant(Long id, Long horseId, String name, LocalDate dateOfBirth, Long tournamentId, Integer entryNumber, Integer roundReached) {
    this.id = id;
    this.horseId = horseId;
    this.name = name;
    this.dateOfBirth = dateOfBirth;
    this.tournamentId = tournamentId;
    this.entryNumber = entryNumber;
    this.roundReached = roundReached;
  }

  public TournamentParticipant(Long id, Long horseId, Long tournamentId, Integer entryNumber, Integer roundReached) {
    this.id = id;
    this.horseId = horseId;
    this.tournamentId = tournamentId;
    this.entryNumber = entryNumber;
    this.roundReached = roundReached;
  }


  public Long getId() {
    return id;
  }

  public Long getHorseId() {
    return horseId;
  }

  public Long getTournamentId() {
    return tournamentId;
  }

  public Integer getEntryNumber() {
    return entryNumber;
  }

  public Integer getRoundReached() {
    return roundReached;
  }


  public void setName(String name) {
    this.name = name;
  }

  public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public String getName() {
    return name;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  @Override
  public int compareTo(TournamentParticipant o) {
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
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TournamentParticipant that = (TournamentParticipant) o;
    return Objects.equals(id, that.id)
        && Objects.equals(horseId, that.horseId)
        && Objects.equals(name, that.name)
        && Objects.equals(dateOfBirth, that.dateOfBirth)
        && Objects.equals(tournamentId, that.tournamentId)
        && Objects.equals(entryNumber, that.entryNumber)
        && Objects.equals(roundReached, that.roundReached);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, horseId, name, dateOfBirth, tournamentId, entryNumber, roundReached);
  }

  @Override
  public String toString() {
    return "TournamentParticipant{"
        + "id=" + id
        + ", horseId=" + horseId
        + ", name='" + name + '\''
        + ", dateOfBirth=" + dateOfBirth
        + ", tournamentId=" + tournamentId
        + ", entryNumber=" + entryNumber
        + ", roundReached=" + roundReached
        + '}';
  }
}
