package com.thusith.machimate.ui.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thusith.machimate.ui.theme.CharcoalBase
import com.thusith.machimate.ui.theme.CharcoalElevated
import com.thusith.machimate.ui.theme.SafetyAmber
import com.thusith.machimate.ui.theme.SlateTextSecondaryLight

@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToAuth: () -> Unit,
    viewModel: SplashViewModel = viewModel()
) {
    val destination by viewModel.destination.collectAsStateWithLifecycle()
    var startAnimation by remember { mutableStateOf(false) }

    val progress by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.15f,
        animationSpec = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
        label = "splash_progress"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
    }

    LaunchedEffect(destination) {
        when (destination) {
            SplashDestination.NavigateToHome -> onNavigateToHome()
            SplashDestination.NavigateToAuth -> onNavigateToAuth()
            SplashDestination.Loading -> Unit
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CharcoalBase) // #1F2733 exact match to Figma Splash
            .padding(horizontal = 32.dp)
    ) {
        // Center Emblem + Branding
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GearWrenchLogo(modifier = Modifier.size(110.dp))

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "MachiMate",
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.5).sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Connecting Idle Machinery\nwith Hands That Build",
                color = Color(0xFFE2E8F0),
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center
            )
        }

        // Bottom Progress Indicator + Jobsite Label
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 52.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .width(96.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = SafetyAmber,
                trackColor = CharcoalElevated // #2B3544
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "BUILT FOR THE JOBSITE",
                color = SlateTextSecondaryLight, // #94A3B8
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.8.sp
            )
        }
    }
}

@Composable
fun GearWrenchLogo(
    modifier: Modifier = Modifier,
    cutoutColor: Color = CharcoalBase
) {
    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val outerRadius = size.minDimension * 0.46f
        val innerRadius = size.minDimension * 0.35f
        val teethCount = 10

        // Gear teeth
        for (i in 0 until teethCount) {
            val angleDeg = i * (360f / teethCount)
            rotate(degrees = angleDeg, pivot = center) {
                drawRoundRect(
                    color = SafetyAmber,
                    topLeft = Offset(center.x - size.width * 0.065f, center.y - outerRadius),
                    size = Size(
                        width = size.width * 0.13f,
                        height = size.height * 0.16f
                    ),
                    cornerRadius = CornerRadius(6f, 6f)
                )
            }
        }

        // Gear body
        drawCircle(color = SafetyAmber, radius = innerRadius, center = center)

        // Diagonal Wrench cutout
        rotate(degrees = -45f, pivot = center) {
            drawLine(
                color = cutoutColor,
                start = Offset(center.x - innerRadius * 0.58f, center.y),
                end = Offset(center.x + innerRadius * 0.35f, center.y),
                strokeWidth = size.minDimension * 0.11f,
                cap = StrokeCap.Round
            )
            drawCircle(
                color = cutoutColor,
                radius = size.minDimension * 0.13f,
                center = Offset(center.x + innerRadius * 0.42f, center.y)
            )
            drawRoundRect(
                color = SafetyAmber,
                topLeft = Offset(center.x + innerRadius * 0.40f, center.y - size.minDimension * 0.055f),
                size = Size(
                    width = size.minDimension * 0.16f,
                    height = size.minDimension * 0.11f
                )
            )
        }
    }
}