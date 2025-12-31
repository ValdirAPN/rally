package br.com.rally.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.rally.ui.theme.RallyColors

@Composable
fun RallyButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    variant: RallyButtonVariant = RallyButtonVariant.DEFAULT,
    isCompact: Boolean = false,
    icon: RallyIcon? = null,
) {

    val (height, fontSize) = if (isCompact) {
        36.dp to 12.sp
    } else 48.dp to 14.sp

    val (color, contentColor) = if (enabled) {
        variant.color() to variant.contentColor()
    } else variant.disabledColor() to variant.disabledContentColor()

    Surface(
        onClick = onClick,
        modifier = modifier
            .semantics { role = Role.Button },
        enabled = enabled,
        color = color,
        contentColor = contentColor,
        shape = RoundedCornerShape(12.dp),
    ) {
        Row(
            modifier = Modifier
                .height(height)
                .width(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon?.let {
                Icon(painter = painterResource(it.resId), contentDescription = null)
                Spacer(Modifier.width(6.dp))
            }
            Text(
                text = label,
                fontWeight = FontWeight.Medium,
                fontSize = fontSize
            )
        }
    }
}

enum class RallyButtonVariant(
    val color: @Composable () -> Color,
    val contentColor: @Composable () -> Color,
    val disabledColor: @Composable () -> Color,
    val disabledContentColor: @Composable () -> Color
) {
    DEFAULT(
        color = { RallyColors.primary },
        contentColor = { RallyColors.onPrimary },
        disabledColor = { RallyColors.primary.copy(0.2f) },
        disabledContentColor = { RallyColors.onPrimary },
    ),
    NEUTRAL_SUBTLE(
        color = { RallyColors.backgroundSurface },
        contentColor = { RallyColors.onBackgroundSurface },
        disabledColor = { RallyColors.backgroundSurface.copy(alpha = 0.05f) },
        disabledContentColor = { RallyColors.onBackgroundSurface.copy(alpha = 0.5f) },
    )
}