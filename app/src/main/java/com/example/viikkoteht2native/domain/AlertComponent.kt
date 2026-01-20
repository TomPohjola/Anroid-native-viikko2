package com.example.viikkoteht2native.domain

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Alert(showDialog: Boolean,
          onDismiss: () -> Unit) {
    if (showDialog) {
        Column(modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            AlertDialog(
                title = {
                    Text("Päivämäärä virheellinen formaatti")
                },
                text = {
                    Text(text = "Anna päivämäärä muodossa day-mon-year, esim: 10-10-2020.")
                },
                onDismissRequest = onDismiss,
                confirmButton = {
                    TextButton(onClick = onDismiss) {
                        Text("OK")
                    }
                },
                dismissButton = {}
            )
        }
    }
}