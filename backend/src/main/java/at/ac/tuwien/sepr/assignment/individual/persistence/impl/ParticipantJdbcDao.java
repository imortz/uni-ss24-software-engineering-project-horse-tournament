package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.ParticipantCreateDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Participant;
import at.ac.tuwien.sepr.assignment.individual.persistence.ParticipantDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JDBC implementation of the ParticipantDao interface.
 * Handles persistence operations for participant entities using JDBC.
 */
@Repository
public class ParticipantJdbcDao implements ParticipantDao {
  /**
   * logger
   */
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  /**
   * table name
   */
  public static final String TABLE_NAME = "participant";

  private static final String SQL_SEARCH_BY_TOURNAMENT_ID = "SELECT p.id as id, h.id as horse_id, h.name as name, h.date_of_birth as date_of_birth FROM "
      + TABLE_NAME + " p "
      + " INNER JOIN horse h ON horse_id = h.id WHERE tournament_id = ?";

  private final JdbcTemplate jdbcTemplate;

  private final SimpleJdbcInsert insertParticipant;


  /**
   * Constructs a new ParticipantJdbcDao with the specified JDBC template.
   *
   * @param jdbcTemplate the JDBC template to use for database operations
   */
  public ParticipantJdbcDao(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.insertParticipant = new SimpleJdbcInsert(jdbcTemplate)
        .withTableName(TABLE_NAME)
        .usingGeneratedKeyColumns("id");
  }

  @Override
  public void saveAll(Collection<ParticipantCreateDto> ps) {
    LOG.trace("saveAll({})", ps);

    List<Map<String, Object>> parameters = new ArrayList<>();

    for (var p : ps) {
      var m = new HashMap<String, Object>();

      m.put("horse_id", p.horseId());
      m.put("tournament_id", p.tournamentId());

      parameters.add(m);
    }

    insertParticipant.executeBatch(parameters.toArray(Map[]::new));

  }

  @Override
  public Collection<Participant> getAllByTournamentId(long id) {
    LOG.trace("getAllByTournamentId({})", id);
    return jdbcTemplate.query(SQL_SEARCH_BY_TOURNAMENT_ID, this::mapRow, id);
  }

  private Participant mapRow(ResultSet result, int row) throws SQLException {
    LOG.trace("mapRow({}, {})", result, row);
    return new Participant(result.getLong("id"), result.getLong("horse_id"), result.getString("name"),
        result.getDate("date_of_birth").toLocalDate());
  }
}
