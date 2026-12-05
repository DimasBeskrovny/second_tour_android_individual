package ru.nto.guestmanagement.mobile.task.a3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.model.PassScreenState
import ru.nto.guestmanagement.mobile.ui.TestIds

@Composable
fun PassLoadControls(
    state: PassScreenState,
    onRefresh: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, Arrangement.spacedBy(8.dp), Alignment.CenterHorizontally) {
        when (state) {
            PassScreenState.InitialLoading -> LoadingIndicator()
            is PassScreenState.InitialError -> {
                Text(state.message, Modifier.testTag(TestIds.PASS_ERROR))
                Button(onClick = onRetry, modifier = Modifier.testTag(TestIds.PASS_RETRY)) {
                    Text(stringResource(R.string.action_retry))
                }
            }
            is PassScreenState.Content -> {
                if (state.isRefreshing) {
                    LoadingIndicator()
                } else if (state.isOffline) {
                    Text(stringResource(R.string.offline), Modifier.testTag(TestIds.PASS_OFFLINE))
                }
                Button(
                    onClick = onRefresh,
                    modifier = Modifier.testTag(TestIds.PASS_REFRESH),
                    enabled = !state.isRefreshing,
                ) {
                    Text(stringResource(R.string.action_refresh))
                }
            }
        }
    }
}

@Composable
private fun LoadingIndicator() {
    CircularProgressIndicator(Modifier.testTag(TestIds.PASS_LOADING))
}
