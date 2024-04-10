package at.ac.tuwien.sepr.assignment.individual.rest;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseSearchDto;
import at.ac.tuwien.sepr.assignment.individual.exception.ConflictException;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.service.HorseService;

import java.lang.invoke.MethodHandles;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * REST controller for managing horse resources.
 * Handles HTTP requests related to horse CRUD operations.
 */
@RestController
@RequestMapping(path = HorseEndpoint.BASE_PATH)
public class HorseEndpoint {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  static final String BASE_PATH = "/horses";

  private final HorseService service;

  /**
   * Constructor for HorseEndpoint.
   *
   * @param service The service responsible for handling horse-related operations.
   */
  public HorseEndpoint(HorseService service) {
    this.service = service;
  }

  /**
   * Endpoint for searching horses based on specified parameters.
   *
   * @param searchParameters The parameters for searching horses.
   * @return A stream of HorseListDto objects matching the search criteria.
   */
  @GetMapping
  public Stream<HorseListDto> searchHorses(HorseSearchDto searchParameters) {
    LOG.info("GET " + BASE_PATH);
    LOG.debug("request parameters: {}", searchParameters);
    return service.search(searchParameters);
  }

  /**
   * Endpoint for retrieving detailed information about a specific horse by its ID.
   *
   * @param id The ID of the horse to retrieve.
   * @return The detailed information about the horse with the specified ID.
   * @throws NotFoundException if the horse with the specified ID is not found.
   */
  @GetMapping("{id}")
  public HorseDetailDto getById(@PathVariable long id) throws NotFoundException {
    LOG.info("GET " + BASE_PATH + "/{}", id);
    return service.getById(id);
  }

  /**
   * Endpoint for updating information about a specific horse.
   *
   * @param id       The ID of the horse to update.
   * @param toUpdate The updated information about the horse.
   * @return The updated information about the horse.
   * @throws ValidationException if the provided horse information is not valid.
   * @throws NotFoundException   if the horse with the specified ID is not found.
   * @throws ConflictException   if there is a conflict while updating the horse information.
   */
  @PutMapping("{id}")
  public HorseDetailDto update(@PathVariable long id, @RequestBody HorseDetailDto toUpdate) throws ValidationException, NotFoundException, ConflictException {
    LOG.info("PUT " + BASE_PATH + "/{}", toUpdate);
    LOG.debug("Body of request:\n{}", toUpdate);

    return service.update(toUpdate.withId(id));
  }

  /**
   * Endpoint for creating a new horse.
   *
   * @param toSave The information about the horse to save.
   * @return The detailed information about the newly created horse.
   * @throws ValidationException if the provided horse information is not valid.
   * @throws ConflictException   if there is a conflict while saving the horse information.
   */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public HorseDetailDto save(@RequestBody HorseDetailDto toSave) throws ValidationException, ConflictException {
    LOG.info("POST " + BASE_PATH + "/{}", toSave);
    LOG.debug("Body of request: {}", toSave);

    return service.save(toSave);
  }

  /**
   * Endpoint for deleting a horse by its ID.
   *
   * @param id The ID of the horse to delete.
   * @throws NotFoundException if the horse with the specified ID is not found.
   * @throws ConflictException if there is a conflict while deleting the horse.
   */
  @DeleteMapping("{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable long id) throws NotFoundException, ConflictException {
    LOG.info("DELETE " + BASE_PATH + "/{}", id);

    service.delete(id);
  }

}
