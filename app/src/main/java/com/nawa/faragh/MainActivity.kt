package com.nawa.faragh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.nawa.faragh.ui.theme.FaraghTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FaraghTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FaraghPlaceholder(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }

}

@Composable
fun FaraghPlaceholder(
    modifier: Modifier
) {
    Text(
        text = stringResource(R.string.app_name)
    )
}


