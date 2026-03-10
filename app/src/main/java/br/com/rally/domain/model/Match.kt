package br.com.rally.domain.model

data class Match(
    val id: String,
    val homeTeamName: String,
    val awayTeamName: String,
)

data class MatchSet(
    val number: Int,
    val homeScore: Int,
    val awayScore: Int,
)

data class MatchAction(
    val id: String,
    val player: Player,
    val matchId: String,
    val actionType: ActionType,
    val rating: ActionRating,
)
