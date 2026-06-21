package at.ac.tuwien.sepr.assignment.individual.entity;

/**
 * Breed entity class
 */
public class Breed {
  private long id;
  private String name;

  /**
   * Initializes breed
   */
  public Breed() {
  }

  /**
   * Returns breeds id
   *
   * @return breed id
   */
  public long getId() {
    return id;
  }

  /**
   * Sets breed id
   *
   * @param id id
   * @return this with new id
   */
  public Breed setId(long id) {
    this.id = id;
    return this;
  }

  /**
   * Returns breeds name
   *
   * @return breed name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets breed name
   *
   * @param name new name
   * @return this
   */
  public Breed setName(String name) {
    this.name = name;
    return this;
  }
}
