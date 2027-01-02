package com.nawa.faragh.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.faragh.R
import com.nawa.faragh.ui.theme.FaraghTheme

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun EmptyView(
    message: String = stringResource(R.string.empty_title),
    icon: ImageVector = Icons.Default.Info,
    modifier: Modifier = Modifier,
) {
    StateMessage(icon = icon, message = message, modifier = modifier)
}

@Composable
fun ErrorView(
    message: String = stringResource(R.string.error_title),
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    StateMessage(
        icon = Icons.Default.Warning,
        message = message,
        modifier = modifier
    ) {
        FaraghButton(
            text = stringResource(R.string.retry),
            onClick = onRetryClick
        )
    }
}

@Composable
private fun StateMessage(
    icon: ImageVector,
    message: String,
    modifier: Modifier = Modifier,
    action: @Composable (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(48.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        if (action != null) {
            Spacer(Modifier.height(20.dp))
            action()
        }
    }
}

@Preview(showBackground = true, heightDp = 300)
@Composable
private fun LoadingViewPreview() {
    FaraghTheme { LoadingView() }
}

@Preview(showBackground = true, heightDp = 300)
@Composable
private fun EmptyViewPreview() {
    FaraghTheme { EmptyView() }
}

@Preview(showBackground = true, heightDp = 300)
@Composable
private fun ErrorViewPreview() {
    FaraghTheme { ErrorView(onRetryClick = {}) }
}