export type MatchStatus = 'SCHEDULED' | 'COMPLETED' | 'CANCELED';

export interface MemberSummary {
  id: number;
  displayName: string;
}

export interface MatchParticipantSummary {
  id: number;
  member: MemberSummary;
  teamCode: 'A' | 'B';
  goals: number;
  goalkeeper: boolean;
}

export interface MatchRetrospective {
  matchId: number;
  teamAScore: number;
  teamBScore: number;
  participants: MatchParticipantSummary[];
  comments: MatchComment[];
}

export interface MatchComment {
  id: number;
  author: MemberSummary;
  content: string;
  createdAt: string;
}
