package com.example.todo.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo.model.Expense
import com.example.todo.ui.ExpenseItemCard
import com.example.todo.resources.Res
import com.example.todo.resources.recent_transactions
import com.example.todo.resources.unlock
import com.example.todo.resources.vault_locked_warning
import com.example.todo.ui.theme.AppColors
import com.example.todo.ui.theme.Dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun DashboardTab(
    expenses: List<Expense>,
    isAuthenticated: Boolean,
    onAuthenticate: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.PaddingMedium)
    ) {
        if (!isAuthenticated) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimens.PaddingMedium),
                colors = CardDefaults.cardColors(containerColor = AppColors.CardBackgroundMedium)
            ) {
                Row(
                    modifier = Modifier.padding(Dimens.PaddingMedium),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = null,
                            tint = AppColors.WarningAmber
                        )
                        Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
                        Text(
                            text = stringResource(Res.string.vault_locked_warning),
                            fontSize = Dimens.TextSmall,
                            color = AppColors.TextWhite
                        )
                    }
                    Button(
                        onClick = onAuthenticate,
                        colors = ButtonDefaults.buttonColors(containerColor = AppColors.WarningAmber)
                    ) {
                        Text(stringResource(Res.string.unlock), color = AppColors.TextBlack, fontSize = Dimens.TextSmall)
                    }
                }
            }
        }

        Text(
            text = stringResource(Res.string.recent_transactions),
            fontSize = Dimens.TextLarge,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextWhite,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(Dimens.PaddingSmall)) {
            items(expenses) { expense ->
                ExpenseItemCard(expense)
            }
        }
    }
}