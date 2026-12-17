package com.example.module3practice36

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun PracticeApp(widthSizeClass: WindowWidthSizeClass, counterViewModel: CounterViewModel) {
    val navController = rememberNavController()
    val currentWidthSizeClass by rememberUpdatedState(widthSizeClass)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(
            navController = navController,
            startDestination = "Home",
            modifier = Modifier.safeDrawingPadding()
        ) {
            composable("Home") {
                HomeScreen(
                    widthSizeClass = currentWidthSizeClass,
                    count = counterViewModel.count,
                    onIncrease = counterViewModel::increment,
                    onOpenDetails = { navController.navigate("Details") }
                )
            }
            composable("Details") {
                DetailsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

@Composable
private fun HomeScreen(
    widthSizeClass: WindowWidthSizeClass,
    count: Int,
    onIncrease: () -> Unit,
    onOpenDetails: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Главная", style = MaterialTheme.typography.headlineSmall)

        when (widthSizeClass) {
            WindowWidthSizeClass.Compact -> Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CounterCard(count, onIncrease)
                DetailsLink(onOpenDetails)
            }
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CounterCard(count, onIncrease, Modifier.weight(1f))
                DetailsLink(onOpenDetails, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CounterCard(count: Int, onIncrease: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Счётчик", style = MaterialTheme.typography.titleMedium)
            Text(count.toString(), style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onIncrease) {
                Text("Увеличить")
            }
        }
    }
}

@Composable
private fun DetailsLink(onOpenDetails: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Как работает счётчик", style = MaterialTheme.typography.titleMedium)
            Text(
                "Значение счётчика сохраняется при повороте экрана.",
                style = MaterialTheme.typography.bodyMedium
            )
            OutlinedButton(onClick = onOpenDetails) {
                Text("Открыть детали")
            }
        }
    }
}

@Composable
private fun DetailsScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Детали", style = MaterialTheme.typography.headlineSmall)
        Text(
            "При повороте Android пересоздаёт окно приложения. Счётчик хранится в ViewModel, " +
                "поэтому новое окно показывает то же число.",
            style = MaterialTheme.typography.bodyMedium
        )
        OutlinedButton(onClick = onBack) {
            Text("Назад")
        }
    }
}
