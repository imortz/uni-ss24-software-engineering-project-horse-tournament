import {Component, OnInit} from "@angular/core";
import {TournamentListDto, TournamentSearchParams} from "../../dto/tournament";
import {TournamentService} from "../../service/tournament.service";
import {ToastrService} from "ngx-toastr";
import {debounceTime, Subject} from "rxjs";

@Component({
  selector: 'app-tournament',
  templateUrl: './tournament.component.html',
})
export class TournamentComponent{

  tournaments : TournamentListDto[] = []
  searchParams: TournamentSearchParams = {};
  startDate: string | null = null;
  endDate: string | null = null;
  searchChangedObservable = new Subject<void>();

  constructor(
    private service: TournamentService,
    private notification: ToastrService
  ) { }

  ngOnInit(): void {
    this.reloadTournaments();
    this.searchChangedObservable
      .pipe(debounceTime(300))
      .subscribe({next: () => this.reloadTournaments()});
  }

  public reloadTournaments() {
    console.log("reloadTournaments()")
    if (this.startDate == null || this.startDate === "") {
      delete this.searchParams.startDate;
    } else {
      this.searchParams.startDate = new Date(this.startDate);
    }
    if (this.endDate == null || this.endDate === "") {
      delete this.searchParams.endDate;
    } else {
      this.searchParams.endDate = new Date(this.endDate);
    }
    this.service.search(this.searchParams)
      .subscribe({
        next: data => {
          this.tournaments = data
        },
        error: res => {
          console.error('Error fetching tournaments', res);
          const errorMessage = res.status === 0
            ? 'Is the backend up?'
            : res.message.message;
          this.notification.error(errorMessage, 'Could Not Fetch Tournaments');
        }
      });
  }

  searchChanged(): void {
    this.searchChangedObservable.next();
  }
}
