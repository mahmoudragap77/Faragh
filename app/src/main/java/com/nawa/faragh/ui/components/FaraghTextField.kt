package com.nawa.faragh.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.faragh.ui.theme.FaraghTheme

@Composable
fun FaraghTextField(
    state: TextFieldState,
    label: String,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            state = state,
            label = {
                Text(text = label)
            },
            isError = errorMessage != null,
            lineLimits = TextFieldLineLimits.SingleLine,
            shape = MaterialTheme.shapes.medium,
            outputTransformation = if (isPassword) {
                OutputTransformation {
                    if (length > 0) {
                        replace(0, length, "•".repeat(length))
                    }
                }
            } else {
                null
            },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        )
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 6.dp, start = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FaraghTextFieldPreview() {
    FaraghTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            FaraghTextField(
                state = rememberTextFieldState("mahmoud@mail.com"),
                label = "البريد الإلكتروني"
            )
            Spacer(Modifier.height(16.dp))
            FaraghTextField(
                state = rememberTextFieldState("123456"),
                label = "كلمة السر",
                isPassword = true,
                errorMessage = "كلمة السر قصيرة"
            )
        }
    }
}