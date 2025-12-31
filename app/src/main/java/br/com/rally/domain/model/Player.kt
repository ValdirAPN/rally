package br.com.rally.domain.model

data class Player(
    val id: String,
    val name: String,
    val number: Int,
    val position: PlayerPosition,
)

enum class PlayerPosition(val presentation: String,) {
    SETTER("Levantador(a)"),
    OUTSIDE_HITTER("Ponteiro(a)"),
    OPPOSITE("Oposto(a)"),
    MIDDLE_BLOCKER("Central"),
    LIBERO("Líbero")
}
