package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;
import java.util.Objects;

public class TournamentParticipant {
  private Long horseId;

  private String name;

  private LocalDate dateOfBirth;

  private Long tournamentId;

  public TournamentParticipant(Long horseId, String name, LocalDate dateOfBirth, Long tournamentId) {
    this.horseId = horseId;
    this.name = name;
    this.dateOfBirth = dateOfBirth;
    this.tournamentId = tournamentId;
  }

  public TournamentParticipant(Long horseId, Long tournamentId) {
    this.horseId = horseId;
    this.tournamentId = tournamentId;
  }

  public Long getHorseId() {
    return horseId;
  }

  public String getName() {
    return name;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public Long getTournamentId() {
    return tournamentId;
  }

}
