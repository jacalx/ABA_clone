package com.abaclone.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import com.abaclone.mobile.data.FirebaseRepository
import com.abaclone.mobile.data.MockData
import com.abaclone.mobile.data.RegistrationState
import com.abaclone.mobile.model.QuickAction
import com.abaclone.mobile.model.UserAccount
import com.abaclone.mobile.ui.components.BalanceCard
import com.abaclone.mobile.ui.components.MiniAppRow
import com.abaclone.mobile.ui.components.PromoCarousel
import com.abaclone.mobile.ui.components.QuickActionGrid
import com.abaclone.mobile.ui.components.TransactionRow
import com.abaclone.mobile.ui.theme.AbaGold
import com.abaclone.mobile.ui.theme.AbaHomeBgBottom
import com.abaclone.mobile.ui.theme.AbaHomeBgTop
import com.abaclone.mobile.ui.theme.AbaMaroon

@Composable
fun HomeScreen(
    onSeeAllTransactions: () -> Unit,
    onAccountClick: () -> Unit
) {
    var userName by remember { mutableStateOf(RegistrationState.fullName.ifEmpty { MockData.account.holderName }) }
    var userBalance by remember { mutableStateOf(MockData.account.balance) }

    LaunchedEffect(Unit) {
        FirebaseRepository.fetchAndPopulateProfile {
            // After populating RegistrationState, also update local UI state
            if (RegistrationState.fullName.isNotEmpty()) userName = RegistrationState.fullName
        }
        FirebaseRepository.getCurrentUserProfile { name, balance ->
            if (name != null) userName = name
            if (balance != null) userBalance = balance
        }
    }

    val currentAccount = UserAccount(
        holderName = userName,
        accountNumber = MockData.account.accountNumber,
        balance = userBalance
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(AbaHomeBgTop, AbaHomeBgBottom)))
            .padding(horizontal = 20.dp)
    ) {
        item { Spacer(Modifier.height(16.dp)) }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(2.dp, AbaGold, CircleShape)
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(AbaGold.copy(alpha = 0.25f))
                    )
                    Column(modifier = Modifier.padding(start = 10.dp)) {
                        Text("Welcome!", fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
                        Text(
                            userName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = AbaGold
                        )
                    }
                }
                Row {
                    Icon(Icons.Filled.ChatBubbleOutline, contentDescription = "Messages", tint = Color.White.copy(alpha = 0.7f))
                    Icon(
                        Icons.Filled.NotificationsNone,
                        contentDescription = "Notifications",
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier.padding(start = 16.dp)
                    )
                    Box(
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .size(26.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(AbaMaroon),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("@", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item { Spacer(Modifier.height(18.dp)) }

        item { BalanceCard(account = currentAccount) }

        item { Spacer(Modifier.height(22.dp)) }

        item {
            QuickActionGrid(
                actions = MockData.quickActions,
                onActionClick = { action ->
                    if (action.label == "Account") onAccountClick()
                }
            )
        }

        item { Spacer(Modifier.height(22.dp)) }

        item {
            Text("News & Promotions", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AbaGold)
            Spacer(Modifier.height(10.dp))
            PromoCarousel(promos = MockData.promos)
        }

        item { Spacer(Modifier.height(22.dp)) }

        item {
            Text("Mini App", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AbaGold)
            Spacer(Modifier.height(10.dp))
            MiniAppRow(apps = MockData.miniApps)
        }

        item { Spacer(Modifier.height(24.dp)) }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent activity", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                Text(
                    "See all",
                    fontSize = 13.sp,
                    color = AbaGold,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable(onClick = onSeeAllTransactions)
                )
            }
        }

        items(MockData.transactions.take(5)) { tx ->
            TransactionRow(transaction = tx, darkMode = true)
            HorizontalDivider(color = Color.White.copy(alpha = 0.08f))
        }

        item { Spacer(Modifier.height(90.dp)) }
    }
}
