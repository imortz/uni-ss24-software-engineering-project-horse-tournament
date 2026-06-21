package at.ac.tuwien.sepr.assignment.individual.entity;

import at.ac.tuwien.sepr.assignment.individual.type.Sex;

import java.time.LocalDate;

/**
 * Represents a horse.
 */
public class Horse {
  private Long id;
  private String name;
  private Sex sex;
  private LocalDate dateOfBirth;
  private float height;
  private float weight;
  private Long breedId;

  /**
   * Constructor for horse
   */
  public Horse() {

  }

  /**
   * Get the ID of the horse.
   *
   * @return The ID of the horse.
   */
  public Long getId() {
    return id;
  }

  /**
   * Set the ID of the horse.
   *
   * @param id The ID of the horse.
   * @return This instance of Horse.
   */
  public Horse setId(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get the name of the horse.
   *
   * @return The name of the horse.
   */
  public String getName() {
    return name;
  }

  /**
   * Set the name of the horse.
   *
   * @param name The name of the horse.
   * @return This instance of Horse.
   */
  public Horse setName(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get the sex of the horse.
   *
   * @return The sex of the horse.
   */
  public Sex getSex() {
    return sex;
  }

  /**
   * Set the sex of the horse.
   *
   * @param sex The sex of the horse.
   * @return This instance of Horse.
   */
  public Horse setSex(Sex sex) {
    this.sex = sex;
    return this;
  }

  /**
   * Get the date of birth of the horse.
   *
   * @return The date of birth of the horse.
   */
  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  /**
   * Set the date of birth of the horse.
   *
   * @param dateOfBirth The date of birth of the horse.
   * @return This instance of Horse.
   */
  public Horse setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
    return this;
  }

  /**
   * Get the height of the horse.
   *
   * @return The height of the horse.
   */
  public float getHeight() {
    return height;
  }

  /**
   * Set the height of the horse.
   *
   * @param height The height of the horse.
   * @return This instance of Horse.
   */
  public Horse setHeight(float height) {
    this.height = height;
    return this;
  }

  /**
   * Get the weight of the horse.
   *
   * @return The weight of the horse.
   */
  public float getWeight() {
    return weight;
  }

  /**
   * Set the weight of the horse.
   *
   * @param weight The weight of the horse.
   * @return This instance of Horse.
   */
  public Horse setWeight(float weight) {
    this.weight = weight;
    return this;
  }

  /**
   * Get the breed ID of the horse.
   *
   * @return The breed ID of the horse.
   */
  public Long getBreedId() {
    return breedId;
  }

  /**
   * Set the breed ID of the horse.
   *
   * @param breedId The breed ID of the horse.
   * @return This instance of Horse.
   */
  public Horse setBreedId(Long breedId) {
    this.breedId = breedId;
    return this;
  }

  /**
   * Override of the toString method to provide a string representation of the Horse object.
   *
   * @return A string representation of the Horse object.
   */
  @Override
  public String toString() {
    return "Horse{"
        + "id=" + id
        + ", name='" + name + '\''
        + ", sex=" + sex
        + ", dateOfBirth=" + dateOfBirth
        + ", height=" + height
        + ", weight=" + weight
        + ", breed=" + breedId
        + '}';
  }
}
