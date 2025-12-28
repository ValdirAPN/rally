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
