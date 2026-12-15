package com.example.todo.ui.vault

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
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
import com.example.todo.ui.theme.AppColors
import com.example.todo.ui.theme.Dimens
import com.example.todo.resources.Res
import com.example.todo.resources.authenticate_with_biometrics
import com.example.todo.resources.biometrics_locked
import com.example.todo.resources.biometrics_verified
import com.example.todo.resources.profile_info
import com.example.todo.resources.reauthenticate_biometrics
import com.example.todo.resources.vault
import com.example.todo.resources.vault_encryption_desc
import com.example.todo.resources.vault_protected
import com.example.todo.resources.vault_unlocked
import org.jetbrains.compose.resources.stringResource

@Composable
fun VaultSecurityTab(
    isAuthenticated: Boolean,
    userProfile: com.example.todo.model.UserProfile,
    onAuthenticate: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.PaddingLarge),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Security,
            contentDescription = stringResource(Res.string.vault),
            tint = if (isAuthenticated) AppColors.SuccessGreen else AppColors.WarningAmber,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(Dimens.PaddingMedium))

        Text(
            text = if (isAuthenticated) stringResource(Res.string.vault_unlocked) else stringResource(Res.string.vault_protected),
            fontSize = Dimens.TextHeading,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextWhite
        )

        Text(
            text = stringResource(Res.string.vault_encryption_desc),
            fontSize = Dimens.TextSmall,
            color = AppColors.TextGray,
            modifier = Modifier.padding(bottom = Dimens.PaddingLarge)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppColors.CardBackgroundDark),
            shape = RoundedCornerShape(Dimens.CornerRadiusMedium)
        ) {
            Column(modifier = Modifier.padding(Dimens.PaddingMedium)) {
                Text(text = stringResource(Res.string.profile_info), fontWeight = FontWeight.Bold, color = AppColors.AccentBlue)
                Spacer(modifier = Modifier.height(Dimens.PaddingSmall))
                Text(text = "Name: ${userProfile.name}", color = AppColors.TextWhite)
                Text(text = "Email: ${userProfile.email}", color = AppColors.TextGray)
                Spacer(modifier = Modifier.height(Dimens.PaddingMedium))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isAuthenticated) Icons.Default.CheckCircle else Icons.Default.Lock,
                        contentDescription = null,
                        tint = if (isAuthenticated) AppColors.SuccessGreen else AppColors.WarningAmber
                    )
                    Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
                    Text(
                        text = if (isAuthenticated) stringResource(Res.string.biometrics_verified) else stringResource(Res.string.biometrics_locked),
                        color = AppColors.TextWhite,
                        fontSize = Dimens.TextMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(Dimens.PaddingLarge))

        Button(
            onClick = onAuthenticate,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isAuthenticated) AppColors.CardBackgroundMedium else AppColors.PrimaryBlue
            ),
            shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Fingerprint, contentDescription = null, tint = AppColors.TextWhite)
            Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
            Text(if (isAuthenticated) stringResource(Res.string.reauthenticate_biometrics) else stringResource(Res.string.authenticate_with_biometrics))
        }
    }
}