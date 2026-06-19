import { computed, ref } from 'vue';
import { getMatchRetrospective } from '../api/matches';
import type { MatchRetrospective } from '../types/match';

export function useMatchRetrospective(matchId: number) {
  const retrospective = ref<MatchRetrospective | null>(null);
  const loading = ref(false);
  const error = ref<Error | null>(null);

  const teamAGoals = computed(() => sumGoals('A'));
  const teamBGoals = computed(() => sumGoals('B'));
  const unknownTeamAGoals = computed(() => Math.max((retrospective.value?.teamAScore ?? 0) - teamAGoals.value, 0));
  const unknownTeamBGoals = computed(() => Math.max((retrospective.value?.teamBScore ?? 0) - teamBGoals.value, 0));
  const hasScoreMismatch = computed(() => {
    if (!retrospective.value) return false;
    return retrospective.value.teamAScore !== teamAGoals.value || retrospective.value.teamBScore !== teamBGoals.value;
  });

  async function load() {
    loading.value = true;
    error.value = null;
    try {
      retrospective.value = await getMatchRetrospective(matchId);
    } catch (caught) {
      error.value = caught instanceof Error ? caught : new Error('Unknown retrospective load error');
    } finally {
      loading.value = false;
    }
  }

  function sumGoals(teamCode: 'A' | 'B') {
    return retrospective.value?.participants
      .filter((participant) => participant.teamCode === teamCode)
      .reduce((sum, participant) => sum + participant.goals, 0) ?? 0;
  }

  return { retrospective, loading, error, teamAGoals, teamBGoals, unknownTeamAGoals, unknownTeamBGoals, hasScoreMismatch, load };
}
