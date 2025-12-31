package br.com.rally.domain.model

enum class Action(val presentation: String) {
    SERVE(presentation = "\uD83C\uDFD0 Saque"),
    ATTACK(presentation = "\uD83D\uDCA5 Ataque"),
    BLOCK(presentation = "\uD83E\uDDF1 Bloqueio"),
    RECEPTION(presentation = "\uD83E\uDD32 Recepção"),
    DEFENSE(presentation = "\uD83D\uDEE1\uFE0F Defesa"),
    SET(presentation = "\uD83C\uDFAF Levantamento")
}

enum class ActionRating(val presentation: String) {
    POOR(presentation = "\uD83D\uDD34 Ruim"),
    GOOD(presentation = "\uD83D\uDFE1 Bom"),
    EXCELLENT(presentation = "\uD83D\uDFE2 Excelente")
}