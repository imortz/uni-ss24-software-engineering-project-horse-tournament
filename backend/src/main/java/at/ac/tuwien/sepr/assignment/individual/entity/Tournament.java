package at.ac.tuwien.sepr.assignment.individual.entity;

import java.time.LocalDate;

public class Tournament {
  private Long id;
  private String name;
  private LocalDate startDate;
  private LocalDate endDate;

  private TournamentParticipant[] participants = null;

  public Tournament(Long id, String name, LocalDate startDate, LocalDate endDate) {
    this.id = id;
    this.name = name;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public TournamentParticipant[] getParticipants() {
    return participants;
  }

  public void setParticipants(TournamentParticipant[] participants) {
    this.participants = participants;
  }
}
