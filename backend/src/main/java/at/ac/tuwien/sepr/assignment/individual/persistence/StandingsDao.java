package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;

import java.util.Collection;
import java.util.List;

public interface StandingsDao {

  /**
   * Saves a tournament standing to the persistent data store
   *
   * @param standingDetailDto the tournament participant which should be saved
   */
  void saveAll(Collection<StandingDetailDto> standingDetailDto);

  /**
   * Saves a tournament participant (special form of a tournament standing where entryNumber and roundReached are both -1)
   * to the persistent data store
   *
   * @param ps the tournament participants which should be saved
   */
  default void saveAllParticipants(Collection<TournamentParticipantDto> ps) {
    saveAll(ps.stream().map(p -> new StandingDetailDto(p, -1, -1)).toList());
  }

  /**
   * Get a list of all tournament standings given its tournament ID from persistent data store
   *
   * @param id the tournament id
   * @return a collection of standings
   */
  Collection<Standing> getStandingsByTournamentId(long id);


  /**
   * Deletes all standings from tournament with ID, except standings in form of tournament participants,
   *
   * @param id ID
   * @throws NotFoundException if no tournament with given id is found
   */
  void deleteStandingsByTournamentId(long id) throws NotFoundException;
}
