package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDetailDto;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;

import java.util.Collection;

public interface TournamentParticipantDao {

  /**
   * Saves a tournament participant to the persistent data store
   *
   * @param tournamentParticipant the tournament participant which should be saved
   * @return the saved tournament participant (with its id)
   */
  TournamentParticipant save(TournamentParticipantDetailDto tournamentParticipant);

  /**
   * Get a list of tournament participants given its tournament ID
   *
   * @param id the tournament id
   * @return a collection of tournament participants
   */
  Collection<TournamentParticipant> getByTournamentId(long id);
}
