package at.ac.tuwien.sepr.assignment.individual.service;

import at.ac.tuwien.sepr.assignment.individual.dto.TournamentCreateDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentListDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentParticipantDto;
import at.ac.tuwien.sepr.assignment.individual.dto.TournamentSearchDto;
import at.ac.tuwien.sepr.assignment.individual.entity.TournamentParticipant;
import at.ac.tuwien.sepr.assignment.individual.exception.ValidationException;
import at.ac.tuwien.sepr.assignment.individual.mapper.TournamentMapper;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentDao;
import at.ac.tuwien.sepr.assignment.individual.persistence.TournamentParticipantDao;
import org.springframework.stereotype.Service;

import java.util.stream.IntStream;
import java.util.stream.Stream;

@Service
public class TournamentServiceImpl implements TournamentService {
  private final TournamentDao dao;
  private final TournamentMapper mapper;

  private final TournamentParticipantDao participantDao;

  public TournamentServiceImpl(TournamentDao tournamentDao, TournamentMapper mapper, TournamentParticipantDao participantDao) {
    this.dao = tournamentDao;
    this.mapper = mapper;
    this.participantDao = participantDao;
  }

  @Override
  public Stream<TournamentListDto> search(TournamentSearchDto searchParameters) {
    return dao.search(searchParameters).stream().map(mapper::entityToListDto);
  }

  @Override
  public TournamentCreateDto save(TournamentCreateDto tournamentDetailDto) throws ValidationException {
    // Saves tournament
    var tournament = dao.save(tournamentDetailDto);

    // Transforms horse selection to participants
    var participantsDtos = IntStream.range(0, tournamentDetailDto.participants().length).mapToObj(i -> {
      var horse = tournamentDetailDto.participants()[i];
      return new TournamentParticipantDto(null, horse.id(), horse.name(), horse.dateOfBirth(), tournament.getId(), i, 0);
    });

    tournament.setParticipants(
        // Saves tournament participants to persistent data store and returns them as array
        participantsDtos.map(participantDao::save).toArray(TournamentParticipant[]::new));

    return mapper.entityToCreateDto(tournament);
  }
}
