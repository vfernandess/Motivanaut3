package com.voidx.motivanaut.feature.quote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautTextStyles

@Composable
fun QuoteProgressIndicator(current: Int, total: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier
                .background(
                    color = MotivonautColors.White10,
                    shape = RoundedCornerShape(22.dp)
                )
                .border(
                    width = 1.dp,
                    color = MotivonautColors.White15,
                    shape = RoundedCornerShape(22.dp)
                )
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = current.toString(),
                style = MotivonautTextStyles.ProgressValue,
                color = MotivonautColors.BrandCyan
            )
            Text(
                text = "/",
                style = MotivonautTextStyles.ProgressDivider,
                color = MotivonautColors.White40
            )
            Text(
                text = total.toString(),
                style = MotivonautTextStyles.ProgressValue,
                color = MotivonautColors.White40
            )
        }
    }
}
