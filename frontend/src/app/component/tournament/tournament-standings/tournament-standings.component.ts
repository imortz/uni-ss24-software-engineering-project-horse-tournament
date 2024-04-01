import {Component, OnInit} from '@angular/core';
import {TournamentStandingsDto} from "../../../dto/tournament";
import {TournamentService} from "../../../service/tournament.service";
import {ActivatedRoute} from "@angular/router";
import {NgForm} from "@angular/forms";
import {Location} from "@angular/common";
import {ToastrService} from "ngx-toastr";
import {ErrorFormatterService} from "../../../service/error-formatter.service";

@Component({
  selector: 'app-tournament-standings',
  templateUrl: './tournament-standings.component.html',
  styleUrls: ['./tournament-standings.component.scss']
})
export class TournamentStandingsComponent implements OnInit {
  standings: TournamentStandingsDto | undefined;

  public constructor(
    private service: TournamentService,
    private errorFormatter: ErrorFormatterService,
    private route: ActivatedRoute,
    private notification: ToastrService,
    private location: Location,
  ) {
  }

  public ngOnInit() {
      this.route.params.subscribe(params => {
        this.service.getById(+params['id']).subscribe({
          next: data => {
            this.standings = data;
          },
          error: error => {
            this.notification.error(this.errorFormatter.format(error), "Error while loading tournament",  {
              enableHtml: true,
            })
          }
        })
      })

  }

  public submit(form: NgForm) {
    console.log(form)

    this.service.update(this.standings!).subscribe({
      complete: () => {
        this.notification.success("Successfully updated tournament");
      },
      error: error => {
        this.notification.error(this.errorFormatter.format(error), "Error while updating tournament",  {
          enableHtml: true,
        })
      }
    })
  }

  public generateFirstRound() {
    if(!this.standings)
      return;

    this.service.getFirstRoundStandings(this.standings?.id).subscribe({
      next: data => {
        this.standings = data;
        this.notification.success("Successfully generated standings of first round");
      },
      error: error => {
        this.notification.error(this.errorFormatter.format(error), "Error while generating first rounds", {
          enableHtml: true
        })
      }
    })
  }
}
