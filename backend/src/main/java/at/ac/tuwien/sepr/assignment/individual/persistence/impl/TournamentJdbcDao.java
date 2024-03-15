package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Tournament;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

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

  private final JdbcTemplate jdbcTemplate;
  private final NamedParameterJdbcTemplate jdbcNamed;

  public TournamentJdbcDao(
      NamedParameterJdbcTemplate jdbcNamed,
      JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.jdbcNamed = jdbcNamed;
  }

  @Override
  public Collection<Tournament> search(TournamentSearchDto searchParameters) {
    LOG.trace("search({})", searchParameters);

    var params = new BeanPropertySqlParameterSource(searchParameters);

    return jdbcNamed.query(SQL_SELECT_SEARCH, params, this::mapRow);
  }

  private Tournament mapRow(ResultSet result, int rownum) throws SQLException {
    return new Tournament(result.getLong("id"),
        result.getString("name"),
        result.getDate("start_date").toLocalDate(),
        result.getDate("end_date").toLocalDate()
    );
  }
}
