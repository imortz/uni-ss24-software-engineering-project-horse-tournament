package at.ac.tuwien.sepr.assignment.individual.persistence;

import at.ac.tuwien.sepr.assignment.individual.dto.BreedSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Breed;

import java.util.Collection;
import java.util.Set;

/**
 * Data Access Object for breeds.
 * Implements access functionality to the application's persistent data store regarding breeds.
 */
public interface BreedDao {
  /**
   * Retrieves all breeds from the persistent data store
   *
   * @return a collection of all breeds
   */
  Collection<Breed> allBreeds();

  /**
   * Retrieves all breeds from the persistent data store which IDs are contained in breedIDs
   *
   * @param breedIds a set of breedIds
   * @return a collection of matched breeds
   */
  Collection<Breed> findBreedsById(Set<Long> breedIds);

  /**
   * Retrieves all breeds which match the searchParams
   *
   * @param searchParams different parameters to search for breeds with
   * @return a collection of matched breeds
   */
  Collection<Breed> search(BreedSearchDto searchParams);
}
