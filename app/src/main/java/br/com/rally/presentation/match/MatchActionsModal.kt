package br.com.rally.presentation.match

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import br.com.rally.domain.model.MatchAction
import br.com.rally.ui.components.RallyIcon
import br.com.rally.ui.components.RallyIconButton
import br.com.rally.ui.components.RallyText
import br.com.rally.ui.theme.RallyColors
import br.com.rally.ui.theme.RallyType

@Composable
fun MatchActionsModal(
    actions: List<MatchAction>,
    onDismissRequest: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.padding(16.dp),
            color = RallyColors.backgroundBody,
            contentColor = RallyColors.contentHigh,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, RallyColors.border)
        ) {
            Column {
                Box(Modifier
                    .fillMaxWidth()
                    .padding(8.dp)) {
                    RallyIconButton(
                        icon = RallyIcon.X,
                        onClick = onDismissRequest,
                        modifier = Modifier.align(
                            Alignment.CenterEnd
                        )
                    )
                    RallyText(
                        text = "Ações Registradas",
                        style = RallyType.titleMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Center)
                    )
                }
                Spacer(Modifier.height(8.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(actions) { action ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RallyText(
                                    action.player.number.toString(),
                                    color = RallyColors.contentHigh.copy(alpha = 0.8f),
                                    style = RallyType.bodySmall,
                                    modifier = Modifier.width(16.dp),
                                    textAlign = TextAlign.End,
                                )
                                RallyText(action.player.name, style = RallyType.bodyMedium)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                RallyText(
                                    text = action.actionType.icon,
                                    style = RallyType.bodyMedium,
                                )
                                RallyText(
                                    text = action.rating.icon,
                                    style = RallyType.bodyMedium,
                                )
                            }
                        }
                    }
                    item {
                        if (actions.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                RallyText("Nenhuma ação foi registrada.")
                            }
                        }
                    }
                }
            }
        }
    }
}