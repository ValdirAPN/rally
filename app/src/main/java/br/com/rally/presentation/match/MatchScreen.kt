package br.com.rally.presentation.match

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.rally.domain.model.ActionRating
import br.com.rally.domain.model.ActionType
import br.com.rally.domain.model.MatchSet
import br.com.rally.domain.model.Player
import br.com.rally.ui.components.RallyButton
import br.com.rally.ui.components.RallyButtonVariant
import br.com.rally.ui.components.RallyIcon
import br.com.rally.ui.components.RallyScreen
import br.com.rally.ui.components.RallyText
import br.com.rally.ui.theme.RallyColors
import br.com.rally.ui.theme.RallyType
import kotlinx.serialization.Serializable

@Serializable
object MatchScreen {

    @Composable
    fun Content(
        state: MatchUiState,
        onClickHomeTeam: () -> Unit,
        onClickAwayTeam: () -> Unit,
        onClickNextSet: () -> Unit,
        onClickRotate: () -> Unit,
        onClickPlayer: (Player) -> Unit,
        onClickAction: (ActionType) -> Unit,
        onClickRating: (ActionRating) -> Unit,
        onClickRegisterAction: () -> Unit,
        modifier: Modifier = Modifier
    ) {

        var showMatchActionsModal by remember { mutableStateOf(false) }

        if (showMatchActionsModal) {
            MatchActionsModal(state.actions) {
                showMatchActionsModal = false
            }
        }

        RallyScreen {
            Column(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(Modifier.height(8.dp))
                MatchScore(
                    homeScore = state.homeScore,
                    awayScore = state.awayScore,
                    sets = state.sets,
                    onClickHomeTeam = onClickHomeTeam,
                    onClickAwayTeam = onClickAwayTeam,
                    onClickNextSet = onClickNextSet,
                )
                PlayersSection(
                    players = state.inCourtPlayers,
                    selectedPlayer = state.selectedPlayer,
                    onClickRotate = onClickRotate,
                    onClickPlayer = onClickPlayer,
                )
                Spacer(Modifier.weight(1f))
                ActionButtons(
                    selectedActionType = state.selectedActionType,
                    onClickAction = onClickAction,
                )
                ActionRatingButtons(
                    selectedRating = state.selectedRating,
                    onClickRating = onClickRating,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RallyButton(
                        label = "Listar ações",
                        onClick = { showMatchActionsModal = true },
                        variant = RallyButtonVariant.NEUTRAL_SUBTLE,
                        modifier = Modifier.weight(1f),
                    )
                    RallyButton(
                        label = "Registrar",
                        onClick = onClickRegisterAction,
                        enabled = state.isRegisterButtonEnabled(),
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(8.dp))
            }
        }

    }

    @Composable
    private fun MatchScore(
        homeScore: Int,
        awayScore: Int,
        sets: List<MatchSet>,
        onClickHomeTeam: () -> Unit,
        onClickAwayTeam: () -> Unit,
        onClickNextSet: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = 1.dp,
                        color = RallyColors.border,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .background(RallyColors.backgroundSurface)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onClickHomeTeam() }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(RallyColors.primary)
                        )
                        RallyText(
                            "Vortex",
                            fontWeight = FontWeight.Bold,
                            color = RallyColors.contentHigh
                        )
                    }
                    RallyText(
                        "$homeScore : $awayScore",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        color = RallyColors.contentHigh,
                    )
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onClickAwayTeam() }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        RallyText(
                            "GAM's",
                            fontWeight = FontWeight.Bold,
                            color = RallyColors.contentHigh
                        )
                        Box(
                            Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(RallyColors.primary)
                        )
                    }
                }

                if (sets.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        sets.forEach { set ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                RallyText(
                                    text = "Set ${set.number}",
                                    style = RallyType.bodySmall,
                                    color = RallyColors.contentHigh
                                )
                                RallyText(
                                    text = "${set.homeScore} : ${set.awayScore}",
                                    fontWeight = FontWeight.Bold,
                                    color = RallyColors.contentHigh
                                )
                            }
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RallyButton(
                    "Finalizar Jogo",
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    icon = RallyIcon.CHECK_CIRCLE
                )
                RallyButton(
                    "Próximo Set",
                    onClick = onClickNextSet,
                    modifier = Modifier.weight(1f),
                    icon = RallyIcon.SKIP_FORWARD
                )
            }
        }
    }

    @Composable
    private fun PlayersSection(
        players: List<Player>,
        selectedPlayer: Player?,
        onClickPlayer: (Player) -> Unit,
        onClickRotate: () -> Unit,
        modifier: Modifier = Modifier
    ) {

        Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RallyButton(
                    "Substituir",
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    isCompact = true,
                    icon = RallyIcon.SWAP
                )
                RallyButton(
                    "Líbero",
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    isCompact = true,
                    icon = RallyIcon.ARROWS_COUNTER_CLOCK_WISE
                )
                RallyButton(
                    "Rotação",
                    onClick = onClickRotate,
                    modifier = Modifier.weight(1f),
                    isCompact = true,
                    icon = RallyIcon.ARROWS_CLOCK_WISE
                )
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(
                    items = players,
                    key = { it.id }
                ) { player ->

                    PlayerButton(
                        player = player,
                        isSelected = selectedPlayer == player,
                        onClick = { onClickPlayer(player) },
                        modifier = Modifier
                            .aspectRatio(1f)
                            .animateItem(
                                placementSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                                )
                            )
                    )
                }
            }
        }

    }

    @Composable
    private fun PlayerButton(
        player: Player,
        isSelected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier
    ) {
        val (background, color) = if (isSelected) {
            RallyColors.primary to RallyColors.contentHighOnPrimary
        } else RallyColors.backgroundSurface to RallyColors.contentHigh
        Column(
            modifier = modifier
                .clip(RoundedCornerShape(12.dp))
                .background(background)
                .clickable { onClick() }
                .border(
                    width = 1.dp,
                    color = RallyColors.border,
                    shape = RoundedCornerShape(12.dp)
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            RallyText(
                text = player.number.toString(),
                color = color,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            )
            Spacer(Modifier.height(4.dp))
            RallyText(
                text = player.name,
                color = color,
                fontWeight = FontWeight.Bold,
                style = RallyType.bodyMedium,
            )
            RallyText(
                text = player.position.presentation,
                color = color.copy(alpha = 0.8f),
                style = RallyType.bodySmall,
            )
        }
    }


    @Composable
    private fun ActionButtons(
        selectedActionType: ActionType?,
        onClickAction: (ActionType) -> Unit,
        modifier: Modifier = Modifier,
    ) {

        LazyVerticalGrid(
            modifier = modifier,
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(ActionType.entries) { action ->
                ActionButton(
                    actionType = action,
                    isSelected = action == selectedActionType,
                    onClick = { onClickAction(action) },
                )
            }
        }
    }

    @Composable
    private fun ActionButton(
        actionType: ActionType,
        isSelected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier
    ) {

        val (background, color, fontWeight) = if (isSelected) {
            Triple(
                RallyColors.primary,
                RallyColors.contentHighOnPrimary,
                FontWeight.Bold
            )
        } else {
            Triple(
                RallyColors.backgroundSurface,
                RallyColors.contentHigh,
                FontWeight.Normal
            )
        }


        Box(
            modifier = modifier
                .clip(RoundedCornerShape(12.dp))
                .background(background)
                .clickable { onClick() }
                .padding(12.dp)
                .height(24.dp),
            contentAlignment = Alignment.Center
        ) {
            RallyText(
                text = actionType.presentation,
                color = color,
                fontWeight = fontWeight,
                style = RallyType.bodySmall,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }

    @Composable
    private fun ActionRatingButtons(
        selectedRating: ActionRating?,
        onClickRating: (ActionRating) -> Unit,
        modifier: Modifier = Modifier,
    ) {
        Row(modifier, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            ActionRating.entries.forEach { rating ->
                ActionRatingButton(
                    rating = rating,
                    onClick = { onClickRating(rating) },
                    isSelected = rating == selectedRating
                )
            }
        }
    }

    @Composable
    private fun RowScope.ActionRatingButton(
        rating: ActionRating,
        isSelected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {

        val (background, color, fontWeight) = if (isSelected) {
            Triple(
                RallyColors.primary,
                RallyColors.contentHighOnPrimary,
                FontWeight.Bold
            )
        } else {
            Triple(
                RallyColors.backgroundSurface,
                RallyColors.contentHigh,
                FontWeight.Normal
            )
        }


        Box(
            modifier = modifier
                .weight(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(background)
                .clickable { onClick() }
                .padding(12.dp)
                .height(24.dp),
            contentAlignment = Alignment.Center
        ) {
            RallyText(
                text = rating.presentation,
                color = color,
                fontWeight = fontWeight,
                style = RallyType.bodySmall
            )
        }
    }
}