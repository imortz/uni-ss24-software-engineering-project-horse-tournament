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

export interface ParticipantDto {
  horseId: number;
  name: string;
  dateOfBirth: Date;
}

export interface TournamentStandingsTreeDto {
  thisParticipant: ParticipantDto | null;
  branches?: TournamentStandingsTreeDto[];
}


export interface TournamentStandingsDto {
  id: number;
  name: string;
  participants: ParticipantDto[];
  tree: TournamentStandingsTreeDto;
}
