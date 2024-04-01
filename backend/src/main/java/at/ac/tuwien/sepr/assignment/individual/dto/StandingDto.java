package at.ac.tuwien.sepr.assignment.individual.dto;

public record StandingDto(
    ParticipantDto participant,
    Integer entryNumber,
    Integer roundReached
) {

  @Override
  public ParticipantDto participant() {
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
