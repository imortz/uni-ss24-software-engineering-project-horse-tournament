package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;

public class TournamentParticipant {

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

  public String getName() {
    return name;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }
}
