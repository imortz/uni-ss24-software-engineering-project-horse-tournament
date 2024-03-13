package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.HorseSearchDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class TournamentServiceImpl implements TournamentService {
  private final TournamentDao dao;
  private final TournamentMapper mapper;

  public TournamentServiceImpl(TournamentDao tournamentDao, TournamentMapper mapper) {
    this.dao = tournamentDao;
    this.mapper = mapper;
  }

  @Override
  public Stream<TournamentListDto> search(TournamentSearchDto searchParameters) {
    return dao.search(searchParameters).stream().map(mapper::entityToListDto);
  }
}
