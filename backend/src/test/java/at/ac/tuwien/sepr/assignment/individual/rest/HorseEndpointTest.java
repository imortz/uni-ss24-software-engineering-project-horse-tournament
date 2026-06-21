package at.ac.tuwien.sepr.assignment.individual.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import at.ac.tuwien.sepr.assignment.individual.TestBase;
import at.ac.tuwien.sepr.assignment.individual.dto.BreedDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseDetailDto;
import at.ac.tuwien.sepr.assignment.individual.dto.HorseListDto;
import at.ac.tuwien.sepr.assignment.individual.type.Sex;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * Tests for the HorseEndpoint class.
 */
@ActiveProfiles({"test", "datagen"}) // enable "test" spring profile during test execution in order to pick up configuration from application-test.yml
@SpringBootTest
@EnableWebMvc
@WebAppConfiguration
public class HorseEndpointTest extends TestBase {

  @Autowired
  private WebApplicationContext webAppContext;
  private MockMvc mockMvc;

  @Autowired
  ObjectMapper objectMapper;

  @BeforeEach
  public void setup() {
    this.mockMvc = MockMvcBuilders.webAppContextSetup(webAppContext).build();
  }

  /**
   * Test to verify that getting a nonexistent URL returns a 404 status code.
   */
  @Test
  public void gettingNonexistentUrlReturns404() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders
            .get("/asdf123")
        ).andExpect(status().isNotFound());
  }

  /**
   * Test to verify that getting all horses returns the expected result.
   */
  @Test
  public void gettingAllHorses() throws Exception {
    byte[] body = mockMvc
        .perform(MockMvcRequestBuilders
            .get("/horses")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn().getResponse().getContentAsByteArray();

    List<HorseListDto> horseResult = objectMapper.readerFor(HorseListDto.class)
        .<HorseListDto>readValues(body).readAll();

    assertThat(horseResult).isNotNull();
    assertThat(horseResult)
        .hasSize(32)
        .extracting(HorseListDto::id, HorseListDto::name, HorseListDto::sex, HorseListDto::dateOfBirth)
        .contains(
            tuple(-1L, "Wendy", Sex.FEMALE, LocalDate.of(2019, 8, 5)),
            tuple(-32L, "Luna", Sex.FEMALE, LocalDate.of(2018, 10, 10)),
            tuple(-21L, "Bella", Sex.FEMALE, LocalDate.of(2003, 7, 6)),
            tuple(-2L, "Hugo", Sex.MALE, LocalDate.of(2020, 2, 20)));
  }

  /**
   * Test to verify that searching horses by breed "Wel" returns three horses.
   */
  @Test
  public void searchByBreedWelFindsThreeHorses() throws Exception {
    var body = mockMvc
        .perform(MockMvcRequestBuilders
            .get("/horses")
            .queryParam("breed", "Wel")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn().getResponse().getContentAsByteArray();

    var horsesIterator = objectMapper.readerFor(HorseListDto.class)
        .<HorseListDto>readValues(body);
    assertNotNull(horsesIterator);
    var horses = new ArrayList<HorseListDto>();
    horsesIterator.forEachRemaining(horses::add);
    // We don't have height and weight of the horses here, so no reason to test for them.
    assertThat(horses)
        .extracting("id", "name", "sex", "dateOfBirth", "breed.name")
        .as("ID, Name, Sex, Date of Birth, Breed Name")
        .containsExactlyInAnyOrder(
            tuple(-32L, "Luna", Sex.FEMALE, LocalDate.of(2018, 10, 10), "Welsh Cob"),
            tuple(-21L, "Bella", Sex.FEMALE, LocalDate.of(2003, 7, 6), "Welsh Cob"),
            tuple(-2L, "Hugo", Sex.MALE, LocalDate.of(2020, 2, 20), "Welsh Pony")
        );
  }

  /**
   * Test to verify that searching horses by birth date between 2017 and 2018 returns four horses.
   */
  @Test
  public void searchByBirthDateBetween2017And2018ReturnsFourHorses() throws Exception {
    var body = mockMvc
        .perform(MockMvcRequestBuilders
            .get("/horses")
            .queryParam("bornEarliest", LocalDate.of(2017, 3, 5).toString())
            .queryParam("bornLatest", LocalDate.of(2018, 10, 10).toString())
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn().getResponse().getContentAsByteArray();

    var horsesResult = objectMapper.readerFor(HorseListDto.class)
        .<HorseListDto>readValues(body);
    assertNotNull(horsesResult);

    var horses = new ArrayList<HorseListDto>();
    horsesResult.forEachRemaining(horses::add);

    assertThat(horses)
        .hasSize(4)
        .extracting(HorseListDto::id, HorseListDto::name, HorseListDto::sex, HorseListDto::dateOfBirth, (h) -> h.breed().name())
        .containsExactlyInAnyOrder(
            tuple(-24L, "Rocky", Sex.MALE, LocalDate.of(2018, 8, 19),
                "Dartmoor Pony"),
            tuple(-26L, "Daisy", Sex.FEMALE, LocalDate.of(2017, 12, 1),
                "Hanoverian"),
            tuple(-31L, "Leo", Sex.MALE, LocalDate.of(2017, 3, 5),
                "Haflinger"),
            tuple(-32L, "Luna", Sex.FEMALE, LocalDate.of(2018, 10, 10),
                "Welsh Cob"));
  }

  /**
   * Test to verify that posting a valid horse data returns a status of Created (201).
   */
  @Test
  public void post_whenGivenValidHorseData_responseStatusShouldBeCreated() throws Exception {
    var horse = new HorseDetailDto(null, "Moritz", Sex.MALE, LocalDate.of(2002, 6, 17), 1.76F, 78, new BreedDto(-1, "Andalusian"));

    mockMvc
        .perform(MockMvcRequestBuilders
            .post("/horses")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(horse))
        ).andExpect(status().isCreated());
  }

  /**
   * Test to verify that posting invalid horse data with an invalid height returns an error.
   */
  @Test
  public void post_whenGivenInvalidHorseHeight_responseShouldContainError() throws Exception {
    var horse = new HorseDetailDto(null, "Lena", Sex.FEMALE, LocalDate.of(2003, 8, 19), 4.5F, 52, new BreedDto(-1, "Andalusian"));

    var res = mockMvc
        .perform(MockMvcRequestBuilders
            .post("/horses")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(horse))
        ).andExpect(status().is4xxClientError())
        .andReturn().getResponse().getContentAsByteArray();

    var errorResult = objectMapper.readerFor(ValidationErrorRestDto.class)
        .<ValidationErrorRestDto>readValue(res);
    assertNotNull(errorResult);

    assertThat(errorResult.errors())
        .contains("Horse height must be bigger than 0 and at max 3 m");
  }

  /**
   * Test to verify that posting invalid horse data with an invalid weight returns an error.
   */
  @Test
  public void post_whenGivenInvalidHorseWeight_responseShouldContainError() throws Exception {
    var horse = new HorseDetailDto(null, "Lena", Sex.FEMALE, LocalDate.of(2003, 8, 19), 1.6F, 3000, new BreedDto(-1, "Andalusian"));

    var res = mockMvc
        .perform(MockMvcRequestBuilders
            .post("/horses")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(horse))
        ).andExpect(status().is4xxClientError())
        .andReturn().getResponse().getContentAsByteArray();

    var errorResult = objectMapper.readerFor(ValidationErrorRestDto.class)
        .<ValidationErrorRestDto>readValue(res);
    assertNotNull(errorResult);

    assertThat(errorResult.errors())
        .contains("Horse weight must be bigger than 0 and at max 2000 kg");
  }

  /**
   * Test to verify that posting invalid horse data with an invalid breed ID returns an error.
   */
  @Test
  public void post_whenGivenInvalidBreedId_responseShouldContainError() throws Exception {
    var horse = new HorseDetailDto(null, "Lena", Sex.FEMALE, LocalDate.of(2003, 8, 19), 1.6F, 200, new BreedDto(10, "XYZ"));

    var res = mockMvc
        .perform(MockMvcRequestBuilders
            .post("/horses")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(horse))
        ).andExpect(status().is4xxClientError())
        .andReturn().getResponse().getContentAsByteArray();

    var errorResult = objectMapper.readerFor(ValidationErrorRestDto.class)
        .<ValidationErrorRestDto>readValue(res);
    assertNotNull(errorResult);

    assertThat(errorResult.errors())
        .contains("Breed with ID 10 does not exist");
  }
}
