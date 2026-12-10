package com.feliks.app.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.feliks.app.ui.theme.FeliksGold
import com.feliks.app.ui.theme.FeliksMutedText
import com.feliks.app.ui.theme.FeliksSuccess


// First screen
@Composable
fun HomeScreen() {
    // Estudo pessoal = LazyColumn permite rolar a tela verticalmente
    // Itens carregados quando necessário.
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

        contentPadding = PaddingValues(
            horizontal = 20.dp,
            vertical = 24.dp
        ),

        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header
        item {
            HeaderSection()
        }

        // Title and description
        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Visão geral",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                Text(
                    text = "Acompanhe o desempenho dos seus imóveis.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FeliksMutedText
                )

                Text(
                    text = "Dados de demonstração",
                    style = MaterialTheme.typography.labelMedium,
                    color = FeliksGold
                )
            }
        }

        // Summary
        item {
            PortfolioSummaryCard()
        }

        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Resumo geral",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricCard(
                        title = "À venda",
                        value = "12",
                        modifier = Modifier.weight(1f),
                    )

                    MetricCard(
                        title = "Aluguel",
                        value = "8",
                        modifier = Modifier.weight(1f),
                    )

                    MetricCard(
                        title = "Em análise",
                        value = "4",
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // Recent property list
        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Imóveis recentes",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                PropertyCard(
                    name = "Residencial Alameda",
                    description = "Apartamento • Centro",
                    price = "R$ 450.000",
                    status = "À venda",
                    statusColor = FeliksGold
                )

                PropertyCard(
                    name = "Casa Jardim Europa",
                    description = "Casa • Jardim Europa",
                    price = "R$ 3.200/mês",
                    status = "Aluguel",
                    statusColor = FeliksSuccess
                )
            }
        }
    }
}


// Header with APP name and Icon
@Composable
private fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "FELIKS",
                color = FeliksGold,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )

            Text(
                text = "GESTÃO IMOBILIÁRIA",
                color = FeliksMutedText,
                fontSize = 10.sp,
                letterSpacing = 1.sp,
            )
        }

        // Icon
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Box(
                modifier = Modifier.size(44.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "F",
                    color = FeliksGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }
    }
}

// Total propertys card
@Composable
private fun PortfolioSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containedColor = FeliksGold
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "IMÓVEIS CADASTRADOS",
                        color = Color(0xFF302313),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 1.sp
                    )
                    
                    Text(
                        text = "24",
                        color = Color(0xFF12161C),
                        fontSize = 40.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color.White.copy(alpha = 0.30f)
                ) {
                    Text(
                        text = "+4 este mês",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 7.dp
                        ),
                        color = Color(0xFF302313),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold 
                    )
                }
            }
            
            Text(
                text = "Imóveis no seu portfólio.",
                color = Color(0xFF302313),
                fontSize = 13.sp
            )
        }
    }
}

// Metric card
@Composable
private fun MetricCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = CardDefaults.cardColors(
            containedColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = value,
                color = FeliksGold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = title,
                color = FeliksMutedText,
                fontSize = 11.sp
            )
        }
    }
}

// Show property card
@Composable
private fun PropertyCard(
    name: String,
    description: String,
    price: String,
    status: String,
    statusColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardDefaults.cardColors(
            containedColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = name,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.dp
                    )
                    
                    Text(
                        text = description,
                        color = FeliksMutedText,
                        fontSize = 12.sp
                    )
                }
                
                // Property status
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = statusColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = status,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = statusColor,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Text(
                text = price,
                color = FeliksGold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
} 