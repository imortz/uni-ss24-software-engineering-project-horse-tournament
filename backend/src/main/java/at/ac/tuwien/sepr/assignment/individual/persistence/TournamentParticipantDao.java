package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;

public interface TournamentParticipantDao {

  /**
   * Saves a tournament participant to the persistent data store
   *
   * @param tournamentParticipant the tournament participant which should be saved
   * @return the saved tournament participant (with its id)
   */
  TournamentParticipant save(TournamentParticipantDto tournamentParticipant);
}
