import {Component, OnInit} from '@angular/core';
import {TournamentStandingsDto, TournamentStandingsTreeDto} from "../../../dto/tournament";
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

    if(this.hasStandings(this.standings.tree)){
      this.notification.warning("Standings are not empty. First round matches can not be generated")
      return;
    }


    this.service.getFirstRoundStandings(this.standings?.id).subscribe({
      next: data => {
        this.standings = data;
        this.notification.success("Successfully generated first round matches");
      },
      error: error => {
        this.notification.error(this.errorFormatter.format(error), "Error while generating first rounds", {
          enableHtml: true
        })
      }
    })
  }


  private hasStandings(node: TournamentStandingsTreeDto) : boolean {
    if(node.thisParticipant !== null) return true;

    if(node.branches! == null) return false;

    if (node.branches![0] != null){
      if(this.hasStandings(node.branches![0])) return true;
    }

    if (node.branches![1] != null){
      if(this.hasStandings(node.branches![1])) return true;
    }

    return false;
  }
}
