package br.com.rally

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.rally.presentation.match.MatchScreen
import br.com.rally.presentation.match.MatchViewModel
import br.com.rally.ui.theme.RallyTheme
import br.com.rally.ui.theme.Slate700
import br.com.rally.ui.theme.Slate950
import kotlin.math.max

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        setContent {
            RallyTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                ) { innerPadding ->
                    RallyBackground()
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(horizontal = 16.dp)
                    ) {

                        val matchViewModel by viewModels<MatchViewModel>()
                        val state by matchViewModel.uiState.collectAsStateWithLifecycle()

                        MatchScreen.Content(
                            state = state,
                            onClickHomeTeam = matchViewModel::updateHomeScore,
                            onClickAwayTeam = matchViewModel::updateAwayScore,
                            onClickNextSet = matchViewModel::nextSet,
                            onClickRotate = matchViewModel::rotatePlayers,
                            onClickPlayer = matchViewModel::setSelectedPlayer,
                            onClickAction = matchViewModel::setSelectedAction,
                            onClickRating = matchViewModel::setSelectedRating,
                            onClickRegisterAction = matchViewModel::registerAction,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RallyBackground() {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val width = constraints.maxWidth.toFloat()
        val height = constraints.maxHeight.toFloat()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Slate700,
                            Slate950
                        ),
                        center = Offset(
                            x = width * 0.2f,
                            y = height * 0.1f
                        ),
                        // scaled up to match the stretched Figma gradient
                        radius = max(width, height) * 0.7f
                    )
                )
        )
    }
}