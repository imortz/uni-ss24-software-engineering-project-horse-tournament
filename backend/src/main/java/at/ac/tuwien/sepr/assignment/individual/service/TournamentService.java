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
   * @param tournamentDetailDto the tournament to save
   * @return the saved tournament.
   * @throws ValidationException if the data in the tournamentDetailDto is in itself incorrect (no name, name too long …)
   */
  TournamentCreateDto save(TournamentCreateDto tournamentDetailDto) throws ValidationException;

  /**
   * Returns a tournament with its specific standings
   *
   * @param id the tournaments id
   * @return the found tournament
   * @throws NotFoundException if the tournament with the specific id is not found
   */
  TournamentStandingsDto getById(long id) throws NotFoundException;

  /**
   * Updates standings of tournament with ID
   *
   * @param id               id of the tournament to update
   * @param standingsTreeDto the new standings
   * @return the updated standings
   * @throws ValidationException if the standings are not valid
   * @throws NotFoundException   if no tournament with id exists in database
   * @throws ConflictException   if the new standings are in conflict the ones saved in persistent store
   *                             (e.g. Match was changed, even tough winner was already entered)
   */
  TournamentStandingsTreeDto update(long id, TournamentStandingsTreeDto standingsTreeDto) throws ValidationException, NotFoundException, ConflictException;
}
