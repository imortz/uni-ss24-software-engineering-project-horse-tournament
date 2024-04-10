import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { map, Observable, tap } from 'rxjs';
import { environment } from 'src/environments/environment';
import { Horse, HorseListDto } from '../dto/horse';
import { HorseSearch } from '../dto/horse';
import { formatIsoDate } from '../util/date-helper';

// Base URI for the horses endpoint
const baseUri = environment.backendUrl + '/horses';

/**
 * Service for managing horse-related operations.
 */
@Injectable({
  providedIn: 'root'
})
export class HorseService {

  constructor(private http: HttpClient) { }

  /**
   * Retrieves a horse by its ID.
   * @param {number} id - The ID of the horse to retrieve.
   * @returns {Observable<Horse>} An observable containing the horse with the specified ID.
   */
  getById(id: number): Observable<Horse> {
    return this.http.get<Horse>(`${baseUri}/${id}`);
  }

  /**
   * Searches for horses based on the provided search parameters.
   * @param {HorseSearch} searchParams - The parameters to filter the search by.
   * @returns {Observable<HorseListDto[]>} An observable containing an array of horse lists.
   */
  search(searchParams: HorseSearch): Observable<HorseListDto[]> {
    if (searchParams.name === '') {
      delete searchParams.name;
    }
    let params = new HttpParams();
    if (searchParams.name) {
      params = params.append('name', searchParams.name);
    }
    if (searchParams.sex) {
      params = params.append('sex', searchParams.sex);
    }
    if (searchParams.bornEarliest) {
      params = params.append('bornEarliest', formatIsoDate(searchParams.bornEarliest));
    }
    if (searchParams.bornLastest) {
      params = params.append('bornLatest', formatIsoDate(searchParams.bornLastest));
    }
    if (searchParams.breedName) {
      params = params.append('breed', searchParams.breedName);
    }
    if (searchParams.limit) {
      params = params.append('limit', searchParams.limit);
    }
    return this.http.get<HorseListDto[]>(baseUri, { params })
      .pipe(tap(horses => horses.map(h => {
        h.dateOfBirth = new Date(h.dateOfBirth); // Parse date string
      })));
  }

  /**
   * Creates a new horse in the system.
   * @param {Horse} horse - The data for the horse to be created.
   * @returns {Observable<Horse>} An observable representing the created horse.
   */
  create(horse: Horse): Observable<Horse> {
    return this.http.post<Horse>(baseUri, horse);
  }

  /**
   * Updates an existing horse in the system.
   * @param {Horse} horse - The data for the horse to be updated.
   * @returns {Observable<Horse>} An observable representing the updated horse.
   */
  update(horse: Horse): Observable<Horse> {
    return this.http.put<Horse>(`${baseUri}/${horse.id}`, horse);
  }

  /**
   * Deletes an existing horse from the system.
   * @param {number} id - The ID of the horse to be deleted.
   * @returns {Observable<any>} An observable representing the result of the deletion operation.
   */
  delete(id: number): Observable<any> {
    return this.http.delete<Horse>(`${baseUri}/${id}`);
  }

}
