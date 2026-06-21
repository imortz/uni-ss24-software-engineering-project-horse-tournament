import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { map, Observable, tap, throwError } from 'rxjs';
import { formatIsoDate } from '../util/date-helper';
import {
  TournamentCreateDto, TournamentDetailDto,
  TournamentListDto,
  TournamentSearchParams, TournamentStandingsDto,
} from "../dto/tournament";
import { Horse } from "../dto/horse";

// Base URI for the tournaments endpoint
const baseUri = environment.backendUrl + '/tournaments';

/**
 * Represents a service for managing tournaments.
 */
@Injectable({
  providedIn: 'root'
})
export class TournamentService {
  constructor(private http: HttpClient) {}

  /**
   * Creates a new tournament.
   * @param {TournamentCreateDto} tournament - The details of the tournament to create.
   * @returns {Observable<TournamentDetailDto>} An observable containing the details of the created tournament.
   */
  public create(tournament: TournamentCreateDto): Observable<TournamentDetailDto> {
    return this.http.post<TournamentDetailDto>(baseUri, tournament);
  }

  /**
   * Searches for tournaments based on the provided search parameters.
   * @param {TournamentSearchParams} searchParams - The parameters to filter the tournaments by.
   * @returns {Observable<TournamentListDto[]>} An observable containing an array of tournament lists.
   */
  public search(searchParams: TournamentSearchParams): Observable<TournamentListDto[]> {
    if (searchParams.name === '') {
      delete searchParams.name;
    }

    let params = new HttpParams();
    if (searchParams.name) {
      params = params.append('name', searchParams.name);
    }
    if (searchParams.startDate) {
      params = params.append('startDate', formatIsoDate(searchParams.startDate));
    }
    if (searchParams.endDate) {
      params = params.append('endDate', formatIsoDate(searchParams.endDate));
    }

    return this.http.get<TournamentListDto[]>(baseUri, { params })
      .pipe(
        tap(tournaments => tournaments.map(tournament => {
          tournament.startDate = new Date(tournament.startDate); // Parse date string
          tournament.endDate = new Date(tournament.endDate); // Parse date string
        }))
      );
  }

  /**
   * Retrieves the details of a tournament by its ID.
   * @param {number} id - The ID of the tournament to retrieve.
   * @returns {Observable<TournamentStandingsDto>} An observable containing the standings of the tournament.
   */
  getById(id: number): Observable<TournamentStandingsDto> {
    return this.http.get<TournamentStandingsDto>(`${baseUri}/${id}`);
  }

  /**
   * Updates the standings of a tournament.
   * @param {TournamentStandingsDto} standings - The updated standings of the tournament.
   * @returns {Observable<any>} An observable representing the result of the update operation.
   */
  update(standings: TournamentStandingsDto): Observable<any> {
    return this.http.put<any>(baseUri, standings);
  }

  /**
   * Retrieves the standings of the first round of a tournament by its ID.
   * @param {number} id - The ID of the tournament.
   * @returns {Observable<TournamentStandingsDto>} An observable containing the standings of the first round.
   */
  getFirstRoundStandings(id: number): Observable<TournamentStandingsDto> {
    console.log(`getFirstRoundStandings(${id})`);
    return this.http.get<TournamentStandingsDto>(`${baseUri}/first-round/${id}`);
  }
}
