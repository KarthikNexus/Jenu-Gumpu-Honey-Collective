package com.mindmatrix.jenugumpu.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mindmatrix.jenugumpu.R
import com.mindmatrix.jenugumpu.data.entity.HoneyLog
import com.mindmatrix.jenugumpu.ui.viewmodel.HoneyViewModel
import com.mindmatrix.jenugumpu.util.ProfitCalculator

@Composable
fun DashboardScreen(viewModel: HoneyViewModel) {
    val totalStock by viewModel.totalQuantity.collectAsState(initial = 0.0)
    val logs by viewModel.allLogs.collectAsState(initial = emptyList())
    val profitCalculator = ProfitCalculator()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.total_collective_stock),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "${totalStock ?: 0.0} kg",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Divider()

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(logs) { log ->
                HoneyLogCard(log, profitCalculator)
            }
        }
    }
}

@Composable
fun HoneyLogCard(log: HoneyLog, profitCalculator: ProfitCalculator) {
    var filteringCostInput by remember { mutableStateOf("") }
    var estimatedProfit by remember { mutableStateOf(0.0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.floral_source, log.floralSource),
                style = MaterialTheme.typography.titleLarge
            )
            Text(text = stringResource(R.string.quantity_kg, log.quantity.toString()))
            Text(text = stringResource(R.string.batch_id, log.batchID))

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = filteringCostInput,
                onValueChange = { filteringCostInput = it },
                label = { Text(stringResource(R.string.filtering_costs)) },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val cost = filteringCostInput.toDoubleOrNull() ?: 0.0
                    // Assuming a selling price of 500 per kg for profit estimation
                    val revenue = log.quantity * 500.0
                    estimatedProfit = profitCalculator.calculateProfit(revenue, cost)
                },
                modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
            ) {
                Text(stringResource(R.string.calculate_profit))
            }

            if (estimatedProfit != 0.0) {
                Text(
                    text = stringResource(R.string.estimated_earnings, estimatedProfit.toString()),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
