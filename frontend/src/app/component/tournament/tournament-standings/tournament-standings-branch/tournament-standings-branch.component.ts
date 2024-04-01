import {Component, input, Input, Output} from '@angular/core';
import {ParticipantDto, TournamentStandingsTreeDto} from "../../../../dto/tournament";
import {empty, of} from "rxjs";
import { EventEmitter } from '@angular/core';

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
    const allCandidates = this.treeBranch?.branches?.map(b => b.thisParticipant)
      ?? this.allParticipants

    const results = allCandidates
      .filter(x => !!x)
      .map(x => <ParticipantDto><unknown>x)
      .filter((x) =>
        x.name.toUpperCase().match(`.*${x.name.toUpperCase()}.*`));
    return of(results);
  };

  public formatParticipant(participant: ParticipantDto | null): string {
    return participant
      ? `${participant.name} (${new Date(participant.dateOfBirth).toLocaleDateString()})`
      : "";
  }
}
