package com.abaclone.mobile.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abaclone.mobile.ui.components.PrimaryAuthButton
import com.abaclone.mobile.ui.theme.AbaTealDark
import com.abaclone.mobile.ui.theme.AbaTealLight
import kotlinx.coroutines.delay

@Composable
fun OtpScreen(onNext: () -> Unit) {
    var secondsLeft by remember { mutableIntStateOf(30) }
    var codeArrived by remember { mutableStateOf(false) }
    val code = "9999"

    LaunchedEffect(Unit) {
        delay(1200)
        codeArrived = true
    }

    LaunchedEffect(codeArrived) {
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft -= 1
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(AbaTealLight, AbaTealDark)))
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(40.dp))

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.9f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Sms, contentDescription = null, tint = AbaTealDark, modifier = Modifier.size(32.dp))
        }

        Spacer(Modifier.height(20.dp))
        Text("SMS Code Verification", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(14.dp))
        Text("00:%02d".format(secondsLeft), color = Color.White.copy(alpha = 0.7f), fontSize = 16.sp)

        Spacer(Modifier.height(16.dp))
        Text(
            "For security reason the keyboard is locked.\nAfter receiving SMS simply tap on 4 digit number that will appear above keyboard.",
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 13.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            lineHeight = 18.sp
        )

        Spacer(Modifier.height(28.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            code.forEach { digit ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        if (codeArrived) digit.toString() else "",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .width(28.dp)
                            .height(1.dp)
                            .background(Color.White.copy(alpha = 0.6f))
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))
        PrimaryAuthButton(text = "NEXT", enabled = codeArrived, onClick = onNext)
    }
}
