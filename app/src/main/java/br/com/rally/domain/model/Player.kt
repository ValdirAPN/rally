package br.com.rally.domain.model

data class Player(
    val id: String,
    val name: String,
    val number: Int,
    val position: PlayerPosition,
)

enum class PlayerPosition {
    SETTER,
    OUTSIDE_HITTER,
    OPPOSITE,
    MIDDLE_BLOCKER,
    LIBERO
}
