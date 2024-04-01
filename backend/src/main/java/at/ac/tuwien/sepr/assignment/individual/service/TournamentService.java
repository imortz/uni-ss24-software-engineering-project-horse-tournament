package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;

import java.util.stream.Stream;

/**
 * Service for working with tournaments.
 */
public interface TournamentService {

  /**
   * Search for tournaments in the persistent data store matching all provided fields.
   * The name is considered a match, if the search string is a substring of the field in tournament.
   *
   * @param searchParameters the search parameters to use in filtering.
   * @return the tournaments where the given fields match.
   */
  Stream<TournamentListDto> search(TournamentSearchDto searchParameters);

  /**
   * Saves tournament to the persistent data store.
   *
   * @param tournamentCreateDto the tournament to save
   * @throws ValidationException if the data in the tournamentDetailDto is in itself incorrect (no name, name too long …)
   */
  void save(TournamentCreateDto tournamentCreateDto) throws ValidationException;

  /**
   * Returns a tournament with its specific standings
   *
   * @param id the tournaments id
   * @return the found tournament
   * @throws NotFoundException if the tournament with the specific id is not found
   */
  TournamentStandingsDto getById(long id) throws NotFoundException;

  /**
   * Updates standings of tournament
   *
   * @param standingsDto the new standings
   * @throws ValidationException if the standings are not valid
   * @throws NotFoundException   if no tournament with id does not exist in database
   */
  void update(TournamentStandingsDto standingsDto) throws ValidationException, NotFoundException;


  /**
   * Fills first round standings of the tournament with ID based on the horses' performances in the last 12 months
   *
   * @param id ID
   * @return the tournament standings
   * @throws NotFoundException if no tournament with id does not exist in database
   */
  TournamentStandingsDto getFirstRoundStandingsForTournamentById(long id) throws NotFoundException;

}
