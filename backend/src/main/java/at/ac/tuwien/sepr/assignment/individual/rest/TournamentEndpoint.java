package at.ac.tuwien.sepr.assignment.individual.rest;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentStandingsTreeDto;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.service.TournamentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.lang.invoke.MethodHandles;
import java.util.stream.Stream;

/**
 * REST endpoint for handling tournament-related requests.
 */
@RestController
@RequestMapping(path = TournamentEndpoint.BASE_PATH)
public class TournamentEndpoint {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  static final String BASE_PATH = "/tournaments";

  private final TournamentService service;

  /**
   * Constructs a new TournamentEndpoint with the specified tournament service.
   *
   * @param service the tournament service to use
   */
  public TournamentEndpoint(TournamentService service) {
    this.service = service;
  }

  /**
   * Search for tournaments based on the provided search parameters.
   *
   * @param searchParameters the search parameters
   * @return a stream of tournament list DTOs
   */
  @GetMapping
  public Stream<TournamentListDto> searchTournaments(TournamentSearchDto searchParameters) {
    LOG.info("GET " + BASE_PATH);
    LOG.debug("request parameters: {}", searchParameters);
    return service.search(searchParameters);
  }

  /**
   * Create a new tournament.
   *
   * @param tournamentCreatDto the DTO containing information about the tournament to create
   * @throws ValidationException if the tournament creation request is invalid
   */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public void create(@RequestBody TournamentCreateDto tournamentCreatDto) throws ValidationException {
    LOG.info("POST " + BASE_PATH);
    LOG.debug("request parameters: {}", tournamentCreatDto);
    this.service.save(tournamentCreatDto);
  }

  /**
   * Get tournament standings by ID.
   *
   * @param id the ID of the tournament
   * @return the tournament standings DTO
   * @throws NotFoundException if the tournament with the specified ID is not found
   */
  @GetMapping("{id}")
  public TournamentStandingsDto getById(@PathVariable long id) throws NotFoundException {
    LOG.info("GET " + BASE_PATH + "/{}", id);
    return this.service.getById(id);
  }

  /**
   * Update tournament standings.
   *
   * @param standingsDto the DTO containing updated tournament standings
   * @throws ValidationException if the tournament standings update request is invalid
   * @throws NotFoundException if the tournament with the specified ID is not found
   */
  @PutMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void update(@RequestBody TournamentStandingsDto standingsDto)
      throws ValidationException, NotFoundException {
    LOG.info("PUT " + BASE_PATH);
    LOG.debug("request parameters: {}", standingsDto);
    this.service.update(standingsDto);
  }

  /**
   * Get first round standings for a tournament by ID.
   *
   * @param id the ID of the tournament
   * @return the tournament standings DTO for the first round
   * @throws NotFoundException if the tournament with the specified ID is not found
   */
  @GetMapping("first-round/{id}")
  public TournamentStandingsDto getFirstRoundStandings(@PathVariable long id)
      throws NotFoundException {
    LOG.info("GET " + BASE_PATH + "/first-round" + "/{}", id);

    return this.service.getFirstRoundStandingsForTournamentById(id);
  }
}
