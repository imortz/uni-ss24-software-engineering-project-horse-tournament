package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentParticipantDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Map;

@Repository
public class TournamentParticipantJdbcDao implements TournamentParticipantDao {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  private static final String TABLE_NAME = "tournament_horse";

  private final JdbcTemplate jdbcTemplate;
  private final NamedParameterJdbcTemplate jdbcNamed;
  private final SimpleJdbcInsert insertTournamentParticipant;

  public TournamentParticipantJdbcDao(
      NamedParameterJdbcTemplate jdbcNamed,
      JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.jdbcNamed = jdbcNamed;
    this.insertTournamentParticipant = new SimpleJdbcInsert(jdbcTemplate)
        .withTableName(TABLE_NAME)
        .usingGeneratedKeyColumns("id");
  }


  @Override
  public TournamentParticipant save(TournamentParticipantDto tournamentParticipant) {
    LOG.trace("save({})", tournamentParticipant);

    final Map<String, Object> parameters = new HashMap<>();
    parameters.put("HORSE_ID", tournamentParticipant.horseId());
    parameters.put("TOURNAMENT_ID", tournamentParticipant.tournamentId());
    parameters.put("ENTRY_NUMBER", tournamentParticipant.entryNumber());
    parameters.put("ROUND_REACHED", tournamentParticipant.roundReached());

    var id = insertTournamentParticipant.executeAndReturnKey(parameters);

    return new TournamentParticipant(id.longValue(), tournamentParticipant.horseId(), tournamentParticipant.name(), tournamentParticipant.dateOfBirth(),
        tournamentParticipant.tournamentId(), tournamentParticipant.entryNumber(), tournamentParticipant.roundReached());
  }
}
