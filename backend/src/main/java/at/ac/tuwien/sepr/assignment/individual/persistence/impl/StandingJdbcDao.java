package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDto;
import at.ac.tuwien.sepr.assignment.individual.dto.StandingSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.Participant;
import at.ac.tuwien.sepr.assignment.individual.persistence.StandingDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;

/**
 * JDBC implementation of the StandingDao interface.
 * Handles persistence operations for standing entities using JDBC.
 */
@Repository
public class StandingJdbcDao implements StandingDao {
  /**
   * logger
   */
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  /**
   * table name
   */
  public static final String TABLE_NAME = "standing";

  private static final String SQL_SEARCH_STANDINGS_BY_TOURNAMENT_ID = "SELECT * FROM " + TABLE_NAME
      + " INNER JOIN participant p ON participant_id = p.id"
      + " INNER JOIN horse h ON horse_id = h.id WHERE tournament_id = ?";

  private static final String SQL_LIMITED_SEARCH_STANDINGS_BY_TOURNAMENT_ID = "SELECT p.id as id, h.id as horse_id, h.name as name"
      + ", s.entry_number as entry_number, h.date_of_birth as date_of_birth, s.round_reached as round_reached FROM standing s"
      + " INNER JOIN participant p ON p.id = s.participant_id"
      + " INNER JOIN tournament t ON t.id = p.tournament_id"
      + " INNER JOIN horse h ON h.id = p.horse_id"
      + " WHERE p.horse_id IN (SELECT horse_id FROM participant WHERE tournament_id = :tournamentId)"
      + " AND t.start_date >= :from"
      + " AND t.start_date < :to"
      + " GROUP BY h.id, t.id";

  private static final String SQL_INSERT = "INSERT INTO " + TABLE_NAME
      + " (participant_id, entry_number, round_reached)"
      + " VALUES (?, ?, ?)";

  private static final String SQL_DELETE = "DELETE FROM " + TABLE_NAME
      + " WHERE participant_id IN"
      + " (SELECT participant_id FROM " + TABLE_NAME
      + " INNER JOIN participant p ON participant_id = p.id WHERE tournament_id = ?)";
  private final JdbcTemplate jdbcTemplate;
  private final NamedParameterJdbcTemplate jdbcNamed;

  /**
   * Constructs a new StandingJdbcDao with the specified JDBC template.
   *
   * @param jdbcNamed     the named parameter JDBC template to use for database operations
   * @param jdbcTemplate the JDBC template to use for database operations
   */
  public StandingJdbcDao(
      NamedParameterJdbcTemplate jdbcNamed,
      JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.jdbcNamed = jdbcNamed;
  }

  @Override
  public void saveAll(Collection<StandingDto> standingDto) {
    LOG.trace("saveAll({})", standingDto);

    jdbcTemplate.batchUpdate(SQL_INSERT,
        standingDto,
        standingDto.size(),
        (PreparedStatement ps, StandingDto s) -> {
          ps.setLong(1, s.participant().id());
          ps.setInt(2, s.entryNumber());
          ps.setInt(3, s.roundReached());
        });
  }

  @Override
  public Collection<Standing> getStandingsByTournamentId(long id) {
    LOG.trace("getStandingsByTournamentId({})", id);

    return jdbcTemplate.query(SQL_SEARCH_STANDINGS_BY_TOURNAMENT_ID, this::mapRow, id);
  }

  @Override
  public Collection<Standing> getPastRankingsFromParticipantsInTournamentWithId(long id, LocalDate from, LocalDate to) {
    LOG.trace("getStandingsFromDate({})", from);

    BeanPropertySqlParameterSource params = new BeanPropertySqlParameterSource(new StandingSearchDto(id, from, to));

    LOG.trace("params: {}", params);

    return jdbcNamed.query(SQL_LIMITED_SEARCH_STANDINGS_BY_TOURNAMENT_ID, params, this::mapRow);
  }

  @Override
  public void deleteAllByTournamentId(long id) {
    LOG.trace("deleteStandingsByTournamentId({})", id);
    jdbcTemplate.update(SQL_DELETE, id);
  }

  private Standing mapRow(ResultSet result, int rownum) throws SQLException {
    LOG.trace("mapRow({}, {})", result, rownum);

    return new Standing(
        mapRowParticipants(result),
        result.getInt("entry_number"),
        result.getInt("round_reached"));
  }

  private Participant mapRowParticipants(ResultSet result) throws SQLException {
    LOG.trace("mapRowParticipants({})", result);

    return new Participant(result.getLong("id"), result.getLong("horse_id"), result.getString("name"),
        result.getDate("date_of_birth").toLocalDate());
  }
}
