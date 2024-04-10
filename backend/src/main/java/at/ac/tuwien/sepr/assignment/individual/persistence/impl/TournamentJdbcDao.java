package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.exception.FatalException;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JDBC implementation of the TournamentDao interface.
 * Handles persistence operations for tournament entities using JDBC.
 */
@Repository
public class TournamentJdbcDao implements TournamentDao {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  private static final String TABLE_NAME = "tournament";

  private static final String SQL_SELECT_SEARCH = "SELECT "
      + "t.id as \"id\", t.name as \"name\", t.start_date as \"start_date\", t.end_date as \"end_date\""
      + " FROM " + TABLE_NAME + " t "
      + " WHERE (:name IS NULL OR UPPER(t.name) LIKE UPPER('%'||:name||'%'))"
      + " AND ("
      + ":startDate IS NULL AND :endDate IS NULL"
      + " OR :startDate IS NOT NULL AND :endDate IS NULL AND :startDate <= t.start_date"
      + " OR :startDate IS NULL AND :endDate IS NOT NULL AND t.end_date <= :endDate"
      + " OR :startDate IS NOT NULL AND :endDate IS NOT NULL AND :startDate <= t.end_date AND t.start_date <= :endDate)"
      + " ORDER BY t.start_date desc";

  private static final String SQL_SELECT_BY_ID = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";

  private final JdbcTemplate jdbcTemplate;
  private final NamedParameterJdbcTemplate jdbcNamed;
  private final SimpleJdbcInsert insertTournament;

  /**
   * Constructs a new TournamentJdbcDao with the specified JDBC template.
   *
   * @param jdbcNamed     the named parameter JDBC template to use for database operations
   * @param jdbcTemplate the JDBC template to use for database operations
   */
  public TournamentJdbcDao(
      NamedParameterJdbcTemplate jdbcNamed,
      JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.jdbcNamed = jdbcNamed;
    this.insertTournament = new SimpleJdbcInsert(jdbcTemplate)
        .withTableName(TABLE_NAME)
        .usingGeneratedKeyColumns("id");
  }

  @Override
  public Collection<Tournament> search(TournamentSearchDto searchParameters) {
    LOG.trace("search({})", searchParameters);

    var params = new BeanPropertySqlParameterSource(searchParameters);

    return jdbcNamed.query(SQL_SELECT_SEARCH, params, this::mapRow);
  }

  @Override
  public Tournament save(TournamentCreateDto tournamentCreateDto) {
    LOG.trace("save({})", tournamentCreateDto);

    final Map<String, Object> parameters = new HashMap<>();
    parameters.put("NAME", tournamentCreateDto.name());
    parameters.put("START_DATE", tournamentCreateDto.startDate());
    parameters.put("END_DATE", tournamentCreateDto.endDate());

    var tournamentId = insertTournament.executeAndReturnKey(parameters);

    return new Tournament(tournamentId.longValue(), tournamentCreateDto.name(), tournamentCreateDto.startDate(), tournamentCreateDto.endDate());
  }

  @Override
  public Tournament getById(long id) throws NotFoundException {
    LOG.trace("getById({})", id);

    List<Tournament> tournaments;
    tournaments = jdbcTemplate.query(SQL_SELECT_BY_ID, this::mapRow, id);

    if (tournaments.isEmpty()) {
      throw new NotFoundException("No tournament with ID %d found".formatted(id));
    }
    if (tournaments.size() > 1) {
      // This should never happen!!
      throw new FatalException("Too many tournaments with ID %d found".formatted(id));
    }

    return tournaments.get(0);

  }

  /**
   * Maps a row from the database to a Tournament object.
   *
   * @param result the ResultSet containing the data from the database
   * @param rownum the current row number
   * @return a Tournament object mapped from the database row
   * @throws SQLException if an SQL exception occurs
   */
  private Tournament mapRow(ResultSet result, int rownum) throws SQLException {
    LOG.trace("mapRow({}, {})", result, rownum);

    return new Tournament(result.getLong("id"),
        result.getString("name"),
        result.getDate("start_date").toLocalDate(),
        result.getDate("end_date").toLocalDate()
    );
  }
}
