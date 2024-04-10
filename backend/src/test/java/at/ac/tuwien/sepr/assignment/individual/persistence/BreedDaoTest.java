package at.ac.tuwien.sepr.assignment.individual.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import at.ac.tuwien.sepr.assignment.individual.TestBase;
import at.ac.tuwien.sepr.assignment.individual.dto.BreedDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseDetailDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Breed;

import java.time.LocalDate;
import java.util.Set;

import at.ac.tuwien.sepr.assignment.individual.entity.Horse;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.type.Sex;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Tests for the BreedDao class.
 */
@ActiveProfiles({"test", "datagen"})
@SpringBootTest
public class BreedDaoTest extends TestBase {
  @Autowired
  BreedDao dao;

  /**
   * Test to verify that searching for one existing breed successfully finds the breed.
   */
  @Test
  public void searchForOneExistingBreedSuccessfullyFindsBreed() {
    var foundBreeds = dao.findBreedsById(Set.of(-1L));
    assertNotNull(foundBreeds);
    assertThat(foundBreeds)
        .usingRecursiveFieldByFieldElementComparator()
        .containsExactlyInAnyOrder((new Breed()).setId(-1).setName("Andalusian"));
  }


  /**
   * Test to verify that searching for three existing breeds successfully finds the breeds.
   */
  @Test
  public void searchForThreeExistingBreedSuccessfullyFindsThreeBreeds() {
    var foundBreeds = dao.findBreedsById(Set.of(-1L, -3L, -11L));
    assertNotNull(foundBreeds);
    assertThat(foundBreeds)
        .usingRecursiveFieldByFieldElementComparator()
        .containsExactlyInAnyOrder(
            (new Breed()).setId(-1).setName("Andalusian"),
            (new Breed()).setId(-3).setName("Arabian"),
            (new Breed()).setId(-11).setName("Lipizzaner"));
  }

  /**
   * Test to verify that searching for one existing and one non-existing breed successfully finds the existing breed.
   */
  @Test
  public void searchForOneExistingAndOneNonexistingBreedSuccessfullyFindsExistingBreed() {
    var foundBreeds = dao.findBreedsById(Set.of(-1L, -99999L));
    assertNotNull(foundBreeds);
    assertThat(foundBreeds)
        .usingRecursiveFieldByFieldElementComparator()
        .containsExactlyInAnyOrder((new Breed()).setId(-1).setName("Andalusian"));
  }

  /**
   * Test to verify that searching for one non-existing breed successfully finds nothing.
   */
  @Test
  public void searchForOneNonexistingBreedSuccessfullyFindsNothing() {
    var foundBreeds = dao.findBreedsById(Set.of(-99999L));
    assertNotNull(foundBreeds);
    assertThat(foundBreeds).isEmpty();
  }
}
