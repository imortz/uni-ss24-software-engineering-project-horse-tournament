package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;

import java.time.LocalDate;
import java.util.Collection;

/**
 * Data Access Object for standings.
 * Implements access functionality to the application's persistent data store regarding standings.
 */
public interface StandingDao {

  /**
   * Saves a tournament standing to the persistent data store
   *
   * @param standingDto the tournament participant which should be saved
   */
  void saveAll(Collection<StandingDto> standingDto);


  /**
   * Get a list of all tournament standings given its tournament ID from persistent data store
   *
   * @param id the tournament id
   * @return a collection of standings
   */
  Collection<Standing> getStandingsByTournamentId(long id);


  /**
   * Get a list of all tournament standings from the participating horses in the tournament with ID since a date from persistent data store
   *
   * @param id tournament id
   * @param from the date to look from for standings
   * @param to the date to look to for standings
   * @return a collection of standings
   */
  Collection<Standing> getPastRankingsFromParticipantsInTournamentWithId(long id, LocalDate from, LocalDate to);


  /**
   * Deletes all standings from tournament with ID
   *
   * @param id ID
   * @throws NotFoundException if no tournament with given id is found
   */
  void deleteAllByTournamentId(long id) throws NotFoundException;

}
