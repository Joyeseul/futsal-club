import { requestJson } from './http';
import type { MatchRetrospective } from '../types/match';

export function getMatchRetrospective(matchId: number): Promise<MatchRetrospective> {
  return requestJson<MatchRetrospective>(`/matches/${matchId}/retrospective`);
}
