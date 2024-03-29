import {Component, input, Input} from '@angular/core';
import {ParticipantDto, StandingDto, TournamentStandingsTreeDto} from "../../../../dto/tournament";
import {of} from "rxjs";

enum TournamentBranchPosition {
  FINAL_WINNER,
  UPPER,
  LOWER,
}

@Component({
  selector: 'app-tournament-standings-branch',
  templateUrl: './tournament-standings-branch.component.html',
  styleUrls: ['./tournament-standings-branch.component.scss']
})
export class TournamentStandingsBranchComponent {
  protected readonly TournamentBranchPosition = TournamentBranchPosition;
  @Input() disabled: boolean = false;
  @Input() branchPosition = TournamentBranchPosition.FINAL_WINNER;
  @Input() treeBranch: TournamentStandingsTreeDto | undefined;
  @Input() allParticipants: ParticipantDto[] = [];


  get isUpperHalf(): boolean {
    return this.branchPosition === TournamentBranchPosition.UPPER;
  }

  get isLowerHalf(): boolean {
    return this.branchPosition === TournamentBranchPosition.LOWER;
  }

  get isFinalWinner(): boolean {
    return this.branchPosition === TournamentBranchPosition.FINAL_WINNER;
  }

  suggestions = (input: string) => {
    // The candidates are either the participants of the previous round matches in this branch
    // or, if this is the first round, all participant horses
    const allCandidates = this.treeBranch?.branches?.map(b => b.thisStanding)
      ?? this.allParticipants.map(p => {
        return <StandingDto>{participant: p, entryNumber: -1, roundReached: -1}
      });

    const results = allCandidates
      .filter(x => !!x)
      .map(x => <StandingDto><unknown>x)
      .filter((x) =>
        x.participant.name.toUpperCase().match(new RegExp(`.*${input.toUpperCase()}.*`)));
    return of(results);
  };

  public formatParticipant(standing: StandingDto | null): string {
    return standing
      ? `${standing.participant.name} (${new Date(standing.participant.dateOfBirth).toLocaleDateString()})`
      : "";
  }
}
