package at.ac.tuwien.sepr.assignment.individual.dto;

/**
 * Represents a DTO (Data Transfer Object) for standings in a competition.
 *
 * @param participant The participant associated with the standing.
 * @param entryNumber The entry number of the participant in the competition.
 * @param roundReached The round reached by the participant in the competition.
 */
public record StandingDto(
    ParticipantDto participant,
    Integer entryNumber,
    Integer roundReached
) {

  /**
   * Returns the participant associated with the standing.
   *
   * @return The participant associated with the standing.
   */
  @Override
  public ParticipantDto participant() {
    return participant;
  }

  /**
   * Returns the entry number of the participant in the competition.
   *
   * @return The entry number of the participant in the competition.
   */
  @Override
  public Integer entryNumber() {
    return entryNumber;
  }

  /**
   * Returns the round reached by the participant in the competition.
   *
   * @return The round reached by the participant in the competition.
   */
  @Override
  public Integer roundReached() {
    return roundReached;
  }

}
