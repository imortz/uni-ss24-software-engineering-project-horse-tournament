import {Injectable} from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {environment} from '../../environments/environment';
import {map, Observable, tap, throwError} from 'rxjs';
import {formatIsoDate} from '../util/date-helper';
import {
  TournamentCreateDto, TournamentDetailDto, TournamentDetailParticipantDto,
  TournamentListDto,
  TournamentSearchParams,
  TournamentStandingsDto, TournamentStandingsTreeDto
} from "../dto/tournament";
import {LegacyMessageIdMigrationSerializer} from "@angular/localize/tools";
import {HorseListDto} from "../dto/horse";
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
    // TODO this is not implemented yet!
    return throwError(() => ({message: "Not implemented yet"}));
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



}
