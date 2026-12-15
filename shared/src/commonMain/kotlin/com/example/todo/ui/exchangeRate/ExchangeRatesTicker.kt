package com.example.todo.ui.exchangeRate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todo.resources.Res
import com.example.todo.resources.live_usd_rates
import com.example.todo.resources.refresh
import com.example.todo.ui.theme.AppColors
import com.example.todo.ui.theme.Dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun ExchangeRatesTicker(
    rates: Map<String, Double>,
    onRefresh: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Dimens.PaddingSmall),
        colors = CardDefaults.cardColors(containerColor = AppColors.CardBackgroundDark),
        shape = RoundedCornerShape(Dimens.CornerRadiusMedium)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = Dimens.PaddingSmall),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(Res.string.live_usd_rates),
                fontSize = Dimens.TextSmall,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextGray
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium)) {
                items(rates.toList()) { (curr, rate) ->
                    Text(
                        text = "$curr: ${((rate * 100).toLong() / 100.0)}",
                        fontSize = Dimens.TextMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = AppColors.AccentBlue
                    )
                }
            }

            IconButton(onClick = onRefresh, modifier = Modifier.size(24.dp)) {
                Icon(Icons.Default.Refresh, contentDescription = stringResource(Res.string.refresh), tint = AppColors.TextGray)
            }
        }
    }
}