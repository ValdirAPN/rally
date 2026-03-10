package br.com.rally.domain.model

enum class ActionType(
    val presentation: String,
    val icon: String,
) {
    SERVE(presentation = "\uD83C\uDFD0 Saque", icon = "\uD83C\uDFD0"),
    ATTACK(presentation = "\uD83D\uDCA5 Ataque", icon = "\uD83D\uDCA5"),
    BLOCK(presentation = "\uD83E\uDDF1 Bloqueio", icon = "\uD83E\uDDF1"),
    RECEPTION(presentation = "\uD83E\uDD32 Recepção", icon = "\uD83E\uDD32"),
    DEFENSE(presentation = "\uD83D\uDEE1\uFE0F Defesa", icon = "\uD83D\uDEE1\uFE0F"),
    SET(presentation = "\uD83C\uDFAF Levantamento", icon = "\uD83C\uDFAF")
}

enum class ActionRating(
    val presentation: String,
    val icon: String,
) {
    POOR(presentation = "\uD83D\uDD34 Ruim", icon = "\uD83D\uDD34"),
    GOOD(presentation = "\uD83D\uDFE1 Bom", icon = "\uD83D\uDFE1"),
    EXCELLENT(presentation = "\uD83D\uDFE2 Excelente", icon = "\uD83D\uDFE2")
}