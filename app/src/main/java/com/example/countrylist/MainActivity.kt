package com.example.countrylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.countrylist.ui.theme.CountryListTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CountryListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Pass innerPadding to LazyColumn
                    CountryListScreen(innerPadding)
                }
            }
        }
    }
}

// Pass the Scaffold's innerPadding to LazyColumn
@Composable
fun CountryListScreen(innerPadding: PaddingValues) {

    LazyColumn(
        contentPadding = innerPadding, // <-- fixed here
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(CountryList) { country ->
            CountryRow(country)
            Divider()
        }
    }
}

@Composable
fun CountryRow(country: Country) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = country.flag),
            contentDescription = "${country.name} flag",
            modifier = Modifier.size(50.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(text = country.name)
            Text(text = "Capital: ${country.capital}") // <-- ensure Country.kt has this property
        }
    }
}