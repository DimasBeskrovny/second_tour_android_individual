package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.model.PassDetails
import ru.nto.guestmanagement.mobile.ui.TestIds
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateFormat = DateTimeFormatter.ofPattern("dd.MM.uuuu", Locale.ROOT)
private val timeFormat = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT)
private val dateTimeFormat = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm", Locale.ROOT)

@Composable
fun PassHolderCard(pass: PassDetails, modifier: Modifier = Modifier) {
    val from = pass.validFrom
    val to = pass.validTo
    val period = if (from.toLocalDate() == to.toLocalDate()) {
        stringResource(R.string.pass_valid_same_day, from.format(dateFormat), from.format(timeFormat), to.format(timeFormat))
    } else {
        stringResource(R.string.pass_valid_range, from.format(dateTimeFormat), to.format(dateTimeFormat))
    }
    val limit = if (pass.maxEntries == 1) {
        stringResource(R.string.pass_single_entry)
    } else {
        stringResource(entriesLimitText(pass.maxEntries), pass.maxEntries)
    }

    Card(modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                pass.visitor.fullName,
                Modifier.testTag(TestIds.PASS_HOLDER),
                style = MaterialTheme.typography.titleLarge,
            )
            pass.visitor.organization?.takeIf { it.isNotBlank() }?.let {
                Text(it, Modifier.testTag(TestIds.PASS_ORGANIZATION))
            }
            Text(period, Modifier.testTag(TestIds.PASS_VALID_PERIOD))
            Text(limit, Modifier.testTag(TestIds.PASS_ENTRIES_LIMIT))
        }
    }
}

private fun entriesLimitText(entries: Int): Int = when {
    entries % 100 in 11..14 -> R.string.pass_entries_limit_many
    entries % 10 == 1 -> R.string.pass_entries_limit_one
    entries % 10 in 2..4 -> R.string.pass_entries_limit_few
    else -> R.string.pass_entries_limit_many
}
