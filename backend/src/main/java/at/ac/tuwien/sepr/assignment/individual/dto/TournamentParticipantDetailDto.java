package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;

public record TournamentParticipantDetailDto(
    Long id,
    Long horseId,
    String name,
    LocalDate dateOfBirth,
    Long tournamentId,
    Integer entryNumber,
    Integer roundReached
) {

  @Override
  public Long id() {
    return id;
  }

  @Override
  public Long horseId() {
    return horseId;
  }

  @Override
  public Long tournamentId() {
    return tournamentId;
  }

  @Override
  public Integer entryNumber() {
    return entryNumber;
  }

  @Override
  public Integer roundReached() {
    return roundReached;
  }

  @Override
  public String name() {
    return name;
  }

  @Override
  public LocalDate dateOfBirth() {
    return dateOfBirth;
  }
}
