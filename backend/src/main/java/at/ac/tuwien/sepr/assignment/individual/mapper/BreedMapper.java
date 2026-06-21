package at.ac.tuwien.sepr.assignment.individual.mapper;

import at.ac.tuwien.sepr.assignment.individual.dto.BreedDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Breed;
import at.ac.tuwien.sepr.assignment.individual.service.BreedService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.invoke.MethodHandles;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Class mapper for breed
 */
@Component
public class BreedMapper {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  /**
   * Constructor for breed mapper
   */
  public BreedMapper() {
  }

  /**
   * Maps breed entity to breed dto
   *
   * @param breed entity which should be mapped
   * @return breed dto
   */
  public BreedDto entityToDto(Breed breed) {
    LOG.trace("entityToDto({})", breed);
    return new BreedDto(breed.getId(), breed.getName());
  }

}
