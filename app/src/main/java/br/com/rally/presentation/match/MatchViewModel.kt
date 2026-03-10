package br.com.rally.presentation.match

import androidx.lifecycle.ViewModel
import br.com.rally.domain.model.ActionType
import br.com.rally.domain.model.ActionRating
import br.com.rally.domain.model.Match
import br.com.rally.domain.model.MatchAction
import br.com.rally.domain.model.MatchSet
import br.com.rally.domain.model.Player
import br.com.rally.domain.model.PlayerPosition
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class MatchUiState(
    val match: Match = Match(
        id = "1",
        homeTeamName = "Vortex",
        awayTeamName = "GAM's",
    ),
    val homeScore: Int = 0,
    val awayScore: Int = 0,
    val sets: List<MatchSet> = emptyList(),
    val inCourtPlayers: List<Player> = emptyList(),
    val players: List<Player> = emptyList(),
    val selectedPlayer: Player? = null,
    val selectedActionType: ActionType? = null,
    val selectedRating: ActionRating? = null,
    val actions: List<MatchAction> = emptyList()
) {
    fun isRegisterButtonEnabled(): Boolean =
        selectedPlayer != null && selectedActionType != null && selectedRating != null
}

@OptIn(ExperimentalUuidApi::class)
class MatchViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MatchUiState(
        players = PLAYERS,
        inCourtPlayers = PLAYERS,
        actions = listOf(
            MatchAction(
                id = Uuid.random().toHexString(),
                player = PLAYERS[1],
                matchId = "1",
                actionType = ActionType.ATTACK,
                rating = ActionRating.EXCELLENT
            ),
            MatchAction(
                id = Uuid.random().toHexString(),
                player = PLAYERS[0],
                matchId = "1",
                actionType = ActionType.BLOCK,
                rating = ActionRating.GOOD
            ),
            MatchAction(
                id = Uuid.random().toHexString(),
                player = PLAYERS[4],
                matchId = "1",
                actionType = ActionType.DEFENSE,
                rating = ActionRating.EXCELLENT
            ),
            MatchAction(
                id = Uuid.random().toHexString(),
                player = PLAYERS[2],
                matchId = "1",
                actionType = ActionType.SET,
                rating = ActionRating.GOOD
            ),
        )
    ))
    val uiState = _uiState.asStateFlow()

    fun updateHomeScore() {
        _uiState.update { state -> state.copy(homeScore = state.homeScore + 1) }
    }

    fun updateAwayScore() {
        _uiState.update { state -> state.copy(awayScore = state.awayScore + 1) }
    }

    fun nextSet() {
        _uiState.update { state ->
            val finishedSet = MatchSet(
                number = state.sets.size + 1,
                homeScore = state.homeScore,
                awayScore = state.awayScore
            )
            state.copy(
                sets = state.sets + finishedSet,
                homeScore = 0,
                awayScore = 0,
            )
        }
    }

    fun setSelectedPlayer(player: Player) {
        _uiState.update { state ->
            state.copy(
                selectedPlayer = if (state.selectedPlayer == player) {
                    null
                } else player
            )
        }
    }

    fun setSelectedAction(actionType: ActionType) {
        _uiState.update { state ->
            state.copy(
                selectedActionType = if (state.selectedActionType == actionType) {
                    null
                } else actionType
            )
        }
    }

    fun setSelectedRating(rating: ActionRating) {
        _uiState.update { state ->
            state.copy(
                selectedRating = if (state.selectedRating == rating) {
                    null
                } else rating
            )
        }
    }

    fun registerAction() {
        _uiState.update { state ->
            if (state.selectedPlayer == null || state.selectedActionType == null || state.selectedRating == null) {
                return
            }
            val action = MatchAction(
                id = Uuid.random().toHexString(),
                player = state.selectedPlayer,
                matchId = state.match.id,
                actionType = state.selectedActionType,
                rating = state.selectedRating,
            )
            state.copy(
                selectedPlayer = null,
                selectedActionType = null,
                selectedRating = null,
                actions = state.actions + action,
            )
        }
    }

    fun rotatePlayers() {
        _uiState.update { state ->
            val players = state.inCourtPlayers
            state.copy(
                inCourtPlayers = listOf(
                    players[3],
                    players[0],
                    players[1],
                    players[4],
                    players[5],
                    players[2]
                )
            )
        }
    }
}

private val PLAYERS = listOf(
    Player(
        id = "1",
        name = "Paloma",
        position = PlayerPosition.OUTSIDE_HITTER,
        number = 12,
    ),
    Player(
        id = "2",
        name = "Priscila",
        position = PlayerPosition.MIDDLE_BLOCKER,
        number = 20,
    ),
    Player(
        id = "3",
        name = "Ericka",
        position = PlayerPosition.SETTER,
        number = 8,
    ),
    Player(
        id = "4",
        name = "Isabela",
        position = PlayerPosition.OUTSIDE_HITTER,
        number = 9,
    ),
    Player(
        id = "5",
        name = "Yasmin",
        position = PlayerPosition.LIBERO,
        number = 1,
    ),
    Player(
        id = "6",
        name = "Ana Júlia",
        position = PlayerPosition.OPPOSITE,
        number = 17,
    ),
)