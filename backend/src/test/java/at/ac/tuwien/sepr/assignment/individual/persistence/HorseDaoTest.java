package at.ac.tuwien.sepr.assignment.individual.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import at.ac.tuwien.sepr.assignment.individual.TestBase;
import at.ac.tuwien.sepr.assignment.individual.dto.BreedDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Horse;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.service.HorseService;
import at.ac.tuwien.sepr.assignment.individual.type.Sex;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Tests for the HorseDao class.
 */
@ActiveProfiles({"test", "datagen"})
// enable "test" spring profile during test execution in order to pick up configuration from application-test.yml
@SpringBootTest
public class HorseDaoTest extends TestBase {

  @Autowired
  HorseDao horseDao;

  /**
   * Valid horse data for testing.
   */
  private static final HorseDetailDto validHorseData =
      new HorseDetailDto(null, "Lena", Sex.FEMALE, LocalDate.of(2003, 8, 19), 1.6F, 200, new BreedDto(-15, "Shetland Pony"));

  /**
   * Invalid horse data for testing (weight exceeds maximum).
   */
  private static final HorseDetailDto
      invalidHorseData_TooHeavy = new HorseDetailDto(null, "Lena", Sex.FEMALE, LocalDate.of(2003, 8, 19), 1.6F, 3000, new BreedDto(-15, "Shetland Pony"));

  /**
   * Test to verify searching horses by breed "Wel".
   */
  @Test
  public void searchByBreedWelFindsThreeHorses() {
    var searchDto = new HorseSearchDto(null, null, null, null, "Wel", null);
    var horses = horseDao.search(searchDto);
    assertNotNull(horses);
    assertThat(horses)
        .usingRecursiveFieldByFieldElementComparator()
        .containsExactlyInAnyOrder(
            (new Horse())
                .setId(-32L)
                .setName("Luna")
                .setSex(Sex.FEMALE)
                .setDateOfBirth(LocalDate.of(2018, 10, 10))
                .setHeight(1.62f)
                .setWeight(670)
                .setBreedId(-19L),
            (new Horse())
                .setId(-21L)
                .setName("Bella")
                .setSex(Sex.FEMALE)
                .setDateOfBirth(LocalDate.of(2003, 7, 6))
                .setHeight(1.50f)
                .setWeight(580)
                .setBreedId(-19L),
            (new Horse())
                .setId(-2L)
                .setName("Hugo")
                .setSex(Sex.MALE)
                .setDateOfBirth(LocalDate.of(2020, 2, 20))
                .setHeight(1.20f)
                .setWeight(320)
                .setBreedId(-20L));
  }

  /**
   * Test to verify searching horses by birth date between 2017 and 2018.
   */
  @Test
  public void searchByBirthDateBetween2017And2018ReturnsFourHorses() {
    var searchDto = new HorseSearchDto(null, null,
        LocalDate.of(2017, 3, 5),
        LocalDate.of(2018, 10, 10),
        null, null);
    var horses = horseDao.search(searchDto);
    assertNotNull(horses);
    assertThat(horses)
        .hasSize(4)
        .usingRecursiveFieldByFieldElementComparator()
        .containsExactlyInAnyOrder(
            (new Horse())
                .setId(-24L)
                .setName("Rocky")
                .setSex(Sex.MALE)
                .setDateOfBirth(LocalDate.of(2018, 8, 19))
                .setHeight(1.42f)
                .setWeight(480)
                .setBreedId(-6L),
            (new Horse())
                .setId(-26L)
                .setName("Daisy")
                .setSex(Sex.FEMALE)
                .setDateOfBirth(LocalDate.of(2017, 12, 1))
                .setHeight(1.28f)
                .setWeight(340)
                .setBreedId(-9L),
            (new Horse())
                .setId(-31L)
                .setName("Leo")
                .setSex(Sex.MALE)
                .setDateOfBirth(LocalDate.of(2017, 3, 5))
                .setHeight(1.70f)
                .setWeight(720)
                .setBreedId(-8L),
            (new Horse())
                .setId(-32L)
                .setName("Luna")
                .setSex(Sex.FEMALE)
                .setDateOfBirth(LocalDate.of(2018, 10, 10))
                .setHeight(1.62f)
                .setWeight(670)
                .setBreedId(-19L));
  }

  /**
   * Test to verify saving a horse with valid data.
   */
  @Test
  public void save_whenGivenValidData_shouldReturn() {
    var h = horseDao.save(validHorseData);

    assertThat(h)

        .usingRecursiveComparison()
        .isEqualTo(new Horse()
            .setId(1L)
            .setName(validHorseData.name())
            .setHeight(validHorseData.height())
            .setWeight(validHorseData.weight())
            .setSex(validHorseData.sex())
            .setDateOfBirth(validHorseData.dateOfBirth())
            .setBreedId(validHorseData.breed().id())
        );
  }

  /**
   * Test to verify deleting a horse when given an invalid ID.
   */
  @Test
  public void delete_whenGivenInvalidId_shouldThrow() {
    assertThrows(NotFoundException.class, () -> horseDao.delete(1));
  }

  /**
   * Test to verify getting a horse by ID when the ID is valid.
   */
  @Test
  public void getById_whenGivenValidID_shouldReturn() {
    var horse = assertDoesNotThrow(() -> horseDao.getById(-1));
    assertThat(horse)
        .isNotNull()
        .usingRecursiveComparison()
        .isEqualTo(new Horse()
            .setId(-1L)
            .setName("Wendy")
            .setHeight(1.40F)
            .setWeight(380)
            .setSex(Sex.FEMALE)
            .setDateOfBirth(LocalDate.of(2019, 8, 5))
            .setBreedId(-15L)
        );
  }

  /**
   * Test to verify deleting a horse when given a valid ID.
   */
  @Test
  public void delete_whenGivenValidId_entityShouldNotExistInDb() {
    assertDoesNotThrow(() -> horseDao.delete(-20));

    assertThrows(NotFoundException.class, () -> horseDao.getById(-20));
  }
}
