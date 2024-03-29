package at.ac.tuwien.sepr.assignment.individual.dto;

import java.time.LocalDate;
import java.util.Objects;

public record StandingDetailDto(
    TournamentParticipantDto participant,
    Integer entryNumber,
    Integer roundReached
) {

  @Override
  public TournamentParticipantDto participant() {
    return participant;
  }

  @Override
  public Integer entryNumber() {
    return entryNumber;
  }

  @Override
  public Integer roundReached() {
    return roundReached;
  }

}
