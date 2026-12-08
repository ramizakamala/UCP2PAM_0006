package com.example.ternakku.uicontroller.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.ternakku.R
import androidx.compose.ui.unit.dp
import com.example.ternakku.ui.theme.CoklatTerjual
import com.example.ternakku.ui.theme.KremTerjual
import com.example.ternakku.ui.theme.TealMuda
import com.example.ternakku.ui.theme.TealUtama

@Composable
fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val tersedia = status.equals("tersedia", ignoreCase = true)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = if (tersedia) TealMuda else KremTerjual
    ) {
        Text(
            text = stringResource(if (tersedia) R.string.status_tersedia else R.string.status_terjual),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = if (tersedia) TealUtama else CoklatTerjual,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun IkonTernak(
    modifier: Modifier = Modifier,
    ukuran: Int = 48,
    ikon: ImageVector = Icons.Outlined.Pets
) {
    Box(
        modifier = modifier
            .size(ukuran.dp)
            .clip(CircleShape)
            .background(TealMuda),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = null,
            tint = TealUtama,
            modifier = Modifier.size((ukuran * 0.52).dp)
        )
    }
}
