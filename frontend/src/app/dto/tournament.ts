import {HorseSelection} from "./horse";

export interface TournamentSearchParams {
  name?: string;
  startDate?: Date;
  endDate?: Date;
}

export interface TournamentListDto {
  id: number;
  name: string;
  startDate: Date;
  endDate: Date;
}

export interface TournamentCreateDto {
  name: string;
  startDate: Date;
  endDate: Date;
  participants: HorseSelection[];
}

export interface TournamentDetailDto {
  id: number;
  name: string;
  startDate: Date;
  endDate: Date;
  participants: ParticipantDto[];
}

export interface StandingDto {
  participant: ParticipantDto,
  entryNumber?: number;
  roundReached?: number;
}

export interface ParticipantDto {
  horseId: number;
  name: string;
  dateOfBirth: Date;
}

export interface TournamentStandingsTreeDto {
  thisStanding: StandingDto | null;
  branches?: TournamentStandingsTreeDto[];
}


export interface TournamentStandingsDto {
  id: number;
  name: string;
  participants: ParticipantDto[];
  tree: TournamentStandingsTreeDto;
}
