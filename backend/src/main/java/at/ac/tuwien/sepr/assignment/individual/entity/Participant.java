package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Participant {

  private long id;
  private Long horseId;

  private String name;

  private LocalDate dateOfBirth;


  public Participant(Long id, Long horseId, String name, LocalDate dateOfBirth) {
    this.id = id;
    this.horseId = horseId;
    this.name = name;
    this.dateOfBirth = dateOfBirth;
  }


  public long getId() {
    return id;
  }

  public Long getHorseId() {
    return horseId;
  }

  public String getName() {
    return name;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  @Override
  public String toString() {
    return "Participant{"
        + "id=" + id
        + ", horseId=" + horseId
        + ", name='" + name + '\''
        + ", dateOfBirth=" + dateOfBirth
        + '}';
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Participant that = (Participant) o;
    return id == that.id && Objects.equals(horseId, that.horseId) && Objects.equals(name, that.name)
        && Objects.equals(dateOfBirth, that.dateOfBirth);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, horseId, name, dateOfBirth);
  }
}
