import {Component} from "@angular/core";
import {TournamentListDto, TournamentSearchParams} from "../../dto/tournament";
import {TournamentService} from "../../service/tournament.service";
import {ToastrService} from "ngx-toastr";
import {debounceTime, Subject} from "rxjs";


@Component({
  selector: 'app-tournament',
  styleUrls: ['./tournament.component.scss'],
  templateUrl: './tournament.component.html',
})
export class TournamentComponent{

  tournaments : TournamentListDto[] = []
  searchParams: TournamentSearchParams = {};
  private _startDate: string | null = null;
  private _endDate: string | null = null;
  searchChangedObservable = new Subject<void>();

  get endDate(): string | null{
    return this._endDate;
  }

  set endDate(date: string){
    this.searchChanged()

    this._endDate = date;
  }

  get startDate(): string | null{
    return this._startDate;
  }

  set startDate(date: string){
    this.searchChanged();

    this._startDate = date;
  }

  private isDateSet(date: string | null){
    return !(date == null || date === "")
  }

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
    if (!this.isDateSet(this.startDate)) {
      delete this.searchParams.startDate;
    } else {
      this.searchParams.startDate = new Date(this.startDate!);
    }
    if (!this.isDateSet(this.endDate)) {
      delete this.searchParams.endDate;
    } else {
      this.searchParams.endDate = new Date(this.endDate!);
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
