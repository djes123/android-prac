package com.example.spisoksdetalyami.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.preferences.FilterSettings
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    onBack: () -> Unit,
    viewModel: FilterViewModel = koinViewModel<FilterViewModel>()
) {
    val settings: FilterSettings = viewModel.settings.collectAsState().value
    val sortOptions = listOf("stars", "forks", "updated")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Filters") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = settings.query,
                onValueChange = { viewModel.updateQuery(it) },
                label = { Text("Search query") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Text("Sort by", style = MaterialTheme.typography.titleSmall)
            sortOptions.forEach { option ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(option, modifier = Modifier.padding(top = 12.dp))
                    RadioButton(
                        selected = settings.sort == option,
                        onClick = { viewModel.updateSort(option) }
                    )
                }
            }

            OutlinedTextField(
                value = settings.language,
                onValueChange = { viewModel.updateLanguage(it) },
                label = { Text("Language (e.g. Kotlin, Java)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.saveAndApply()
                    onBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Apply filters")
            }
        }
    }
}