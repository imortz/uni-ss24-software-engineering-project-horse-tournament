package at.ac.tuwien.sepr.assignment.individual.persistence.impl;

import at.ac.tuwien.sepr.assignment.individual.dto.StandingDetailDto;
import at.ac.tuwien.sepr.assignment.individual.entity.Standing;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.NotFoundException;
import at.ac.tuwien.sepr.assignment.individual.persistence.StandingsDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.lang.invoke.MethodHandles;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Repository
public class StandingsJdbcDao implements StandingsDao {
  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
  public static final String TABLE_NAME = "tournament_horse";

  private static final String SQL_SEARCH_STANDINGS_BY_TOURNAMENT_ID = "SELECT * FROM " + TABLE_NAME
      + " INNER JOIN horse h ON horse_id = h.id WHERE tournament_id = ?";

  private static final String SQL_SEARCH_PARTICIPANTS_BY_TOURNAMENT_ID = SQL_SEARCH_STANDINGS_BY_TOURNAMENT_ID
      + " AND entry_number = -1 AND round_reached = -1";

  private static final String SQL_INSERT = "INSERT INTO " + TABLE_NAME
      + " (horse_id, tournament_id, entry_number, round_reached)"
      + " VALUES (?, ?, ? ,?)";

  private static final String SQL_DELETE = "DELETE FROM " + TABLE_NAME
      + " WHERE tournament_id = ? AND round_reached != -1 AND entry_number != -1;";
  private final JdbcTemplate jdbcTemplate;
  private final NamedParameterJdbcTemplate jdbcNamed;
  private final SimpleJdbcInsert insertTournamentParticipant;

  public StandingsJdbcDao(
      NamedParameterJdbcTemplate jdbcNamed,
      JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
    this.jdbcNamed = jdbcNamed;
    this.insertTournamentParticipant = new SimpleJdbcInsert(jdbcTemplate)
        .withTableName(TABLE_NAME);


  }

  @Override
  public void saveAll(Collection<StandingDetailDto> standingDetailDto) {
    LOG.trace("saveAll({})", standingDetailDto);

    jdbcTemplate.batchUpdate(SQL_INSERT,
        standingDetailDto,
        standingDetailDto.size(),
        (PreparedStatement ps, StandingDetailDto s) -> {
          ps.setLong(1, s.participant().horseId());
          ps.setLong(2, s.participant().tournamentId());
          ps.setInt(3, s.entryNumber());
          ps.setInt(4, s.roundReached());
        });


  }

  @Override
  public Collection<Standing> getStandingsByTournamentId(long id) {
    LOG.trace("getStandingsByTournamentId({})", id);

    return jdbcTemplate.query(SQL_SEARCH_STANDINGS_BY_TOURNAMENT_ID, this::mapRow, id);
  }

  @Override
  public void deleteStandingsByTournamentId(long id) {
    LOG.trace("deleteStandingsByTournamentId({})", id);
    jdbcTemplate.update(SQL_DELETE, id);
  }

  private Standing mapRow(ResultSet result, int rownum) throws SQLException {
    return new Standing(
        mapRowParticipants(result),
        result.getInt("entry_number"),
        result.getInt("round_reached"));
  }

  private TournamentParticipant mapRowParticipants(ResultSet result) throws SQLException {
    return new TournamentParticipant(result.getLong("horse_id"), result.getString("name"),
        result.getDate("date_of_birth").toLocalDate(),
        result.getLong("tournament_id"));
  }


}
