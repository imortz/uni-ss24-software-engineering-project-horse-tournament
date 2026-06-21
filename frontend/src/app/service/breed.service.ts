import { Injectable } from "@angular/core";
import { HttpClient, HttpParams } from "@angular/common/http";
import { environment } from "../../environments/environment";
import { Breed } from "../dto/breed";
import { Observable } from "rxjs";

// Base URI for the breeds endpoint
const baseUri = environment.backendUrl + "/breeds";

/**
 * Service for managing breed-related operations.
 */
@Injectable({
  providedIn: 'root'
})
export class BreedService {

  constructor(private http: HttpClient) {}

  /**
   * Retrieves breeds by name.
   * @param {string} name - The name of the breed to search for.
   * @param {number | undefined} limit - (Optional) The maximum number of results to return.
   * @returns {Observable<Breed[]>} An observable containing an array of breeds matching the provided name.
   */
  public breedsByName(name: string, limit: number | undefined): Observable<Breed[]> {
    let params = new HttpParams();
    params = params.append("name", name);
    if (limit != null) {
      params = params.append("limit", limit);
    }
    return this.http.get<Breed[]>(baseUri, { params });
  }
}
