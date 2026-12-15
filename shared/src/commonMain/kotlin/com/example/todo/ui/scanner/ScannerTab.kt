package com.example.todo.ui.scanner

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.todo.resources.Res
import com.example.todo.resources.camera
import com.example.todo.resources.capture_receipt_photo
import com.example.todo.resources.receipt_image
import com.example.todo.resources.receipt_scanner_subtitle
import com.example.todo.resources.scanned_receipt_preview
import com.example.todo.resources.smart_receipt_scanner
import com.example.todo.ui.theme.AppColors
import com.example.todo.ui.theme.Dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun ScannerTab(
    scannedReceiptUrl: String?,
    onScanClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.PaddingLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.CameraAlt,
            contentDescription = stringResource(Res.string.camera),
            tint = AppColors.AccentBlue,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(Dimens.PaddingMedium))

        Text(
            text = stringResource(Res.string.smart_receipt_scanner),
            fontSize = Dimens.TextTitle,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextWhite
        )

        Text(
            text = stringResource(Res.string.receipt_scanner_subtitle),
            fontSize = Dimens.TextSmall,
            color = AppColors.TextGray,
            modifier = Modifier.padding(top = 4.dp, bottom = Dimens.PaddingLarge)
        )

        Button(
            onClick = onScanClick,
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryBlue),
            shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Icon(Icons.Default.CameraAlt, contentDescription = null, tint = AppColors.TextWhite)
            Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
            Text(stringResource(Res.string.capture_receipt_photo), color = AppColors.TextWhite, fontWeight = FontWeight.Bold)
        }

        if (scannedReceiptUrl != null) {
            Spacer(modifier = Modifier.height(Dimens.PaddingLarge))
            Text(stringResource(Res.string.scanned_receipt_preview), fontSize = Dimens.TextMedium, color = AppColors.TextLightGray)
            Spacer(modifier = Modifier.height(Dimens.PaddingSmall))
            AsyncImage(
                model = scannedReceiptUrl,
                contentDescription = stringResource(Res.string.receipt_image),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(200.dp, 120.dp)
                    .clip(RoundedCornerShape(Dimens.CornerRadiusMedium))
                    .border(1.dp, AppColors.AccentBlue, RoundedCornerShape(Dimens.CornerRadiusMedium))
            )
        }
    }
}