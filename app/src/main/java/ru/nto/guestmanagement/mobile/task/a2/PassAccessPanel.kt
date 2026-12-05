package ru.nto.guestmanagement.mobile.task.a2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonSkippableComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.data.TimeProvider
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.ui.PassQr
import ru.nto.guestmanagement.mobile.ui.TestIds
import ru.nto.guestmanagement.mobile.ui.statusColor

@Composable
@NonSkippableComposable
fun PassAccessPanel(data: PassData, timeProvider: TimeProvider, modifier: Modifier = Modifier) {
    val status = calculatePassStatus(data.pass, data.scans, timeProvider.now())
    val (label, colorId) = when (status) {
        PassStatus.ACTIVE -> R.string.pass_status_active to R.color.status_active
        PassStatus.NOT_STARTED -> R.string.pass_status_not_started to R.color.status_not_started
        PassStatus.EXPIRED -> R.string.pass_status_expired to R.color.status_expired
        PassStatus.EXHAUSTED -> R.string.pass_status_exhausted to R.color.status_exhausted
        PassStatus.BLOCKED -> R.string.pass_status_blocked to R.color.status_blocked
    }
    val color = colorResource(colorId)
    Column(modifier, Arrangement.spacedBy(12.dp), Alignment.CenterHorizontally) {
        Text(
            stringResource(label),
            Modifier.testTag(TestIds.PASS_STATUS).statusColor(color),
            color = color,
            style = MaterialTheme.typography.titleMedium,
        )
        if (status == PassStatus.ACTIVE) {
            PassQr(data.pass.qrCode)
        } else {
            Text(stringResource(R.string.qr_unavailable), Modifier.testTag(TestIds.PASS_QR_HIDDEN))
        }
    }
}
