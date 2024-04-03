package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.ParticipantCreateDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Participant;

import java.util.Collection;

/**
 * Data Access Object for participants.
 * Implements access functionality to the application's persistent data store regarding participants.
 */
public interface ParticipantDao {

  /**
   * Saves a collection of tournament participants to the persistent data store
   *
   * @param ps the tournament participants which should be saved
   */
  void saveAll(Collection<ParticipantCreateDto> ps);


  /**
   * Returns a collection of all tournament participants given a tournament ID
   *
   * @param id tournament id
   * @return a collection of tournament participants
   */
  Collection<Participant> getAllByTournamentId(long id);
}
