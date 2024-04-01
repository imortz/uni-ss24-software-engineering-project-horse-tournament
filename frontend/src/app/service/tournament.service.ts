import {Injectable} from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {environment} from '../../environments/environment';
import {map, Observable, tap, throwError} from 'rxjs';
import {formatIsoDate} from '../util/date-helper';
import {
  TournamentCreateDto, TournamentDetailDto,
  TournamentListDto,
  TournamentSearchParams, TournamentStandingsDto,
} from "../dto/tournament";
import {Horse} from "../dto/horse";
const baseUri = environment.backendUrl + '/tournaments';

class ErrorDto {
  constructor(public message: String) {}
}

@Injectable({
  providedIn: 'root'
})
export class TournamentService {
  constructor(
    private http: HttpClient
  ) {
  }


  public create(tournament: TournamentCreateDto): Observable<TournamentDetailDto> {
    return this.http.post<TournamentDetailDto>(baseUri, tournament);
  }

  public search(searchParams: TournamentSearchParams): Observable<TournamentListDto[]>{
    if(searchParams.name === '') {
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
      .pipe(tap(tournament => tournament.map(t => {
        t.startDate = new Date(t.startDate); // Parse date string
        t.endDate = new Date(t.endDate); // Parse date string
      })));
  }

  getById(number: number) : Observable<TournamentStandingsDto> {
    return this.http.get<TournamentStandingsDto>(`${baseUri}/${number}`);
  }

  update(standings: TournamentStandingsDto) : Observable<any> {
    return this.http.put<any>(
      `${baseUri}`,
      standings
    )
  }

  getFirstRoundStandings(id: number): Observable<TournamentStandingsDto> {
    console.log(`getFirstRoundStandings(${id})`)
    return this.http.get<TournamentStandingsDto>(`${baseUri}/first-round/${id}`,)
  }
}
