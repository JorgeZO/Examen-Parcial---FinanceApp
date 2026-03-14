package com.example.jzofinanceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jzofinanceapp.data.SummaryCard
import com.example.jzofinanceapp.data.Transaction
import com.example.jzofinanceapp.data.User
import com.example.jzofinanceapp.ui.theme.JZOFinanceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JZOFinanceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    val usuario = User("Juan", 15000.0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header con saludo y menu hamburguesa
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Hola ${usuario.nombre}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Bienvenido de vuelta",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Tarjetas resumen
        val tarjetas = listOf(
            SummaryCard("Actividad Semanal", "$12,500", Color(0xFF4285F4)),
            SummaryCard("Ventas Totales", "$45,300", Color(0xFF34A853)),
            SummaryCard("Ganancias Totales", "$18,200", Color(0xFFFF8C00))
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tarjetas) { tarjeta ->
                SummaryCardItem(tarjeta)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Encabezado de transacciones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Transactions",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = {}) {
                Text(
                    text = "See All",
                    color = Color(0xFF4285F4)
                )
            }
        }

        // Lista de transacciones con LazyColumn
        val transacciones = listOf(
            Transaction("Walmart", "Groceries", -45.50, "10:30 AM", Icons.Default.ShoppingCart),
            Transaction("Shell", "Fuel", -35.00, "09:15 AM", Icons.Default.Place),
            Transaction("Starbucks", "Food & Drinks", -8.75, "08:00 AM", Icons.Default.Star),
            Transaction("Amazon", "Electronics", -299.99, "Yesterday", Icons.Default.Phone),
            Transaction("Barnes & Noble", "Books", -22.50, "Yesterday", Icons.Default.Face),
            Transaction("Refund - Restaurant", "Dining", 15.00, "Monday", Icons.Default.Favorite)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(transacciones) { transaccion ->
                TransactionItem(transaccion)
            }
        }
    }
}

// Composable para cada tarjeta resumen
@Composable
fun SummaryCardItem(tarjeta: SummaryCard) {
    Card(
        modifier = Modifier
            .width(180.dp)
            .height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = tarjeta.color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = tarjeta.titulo,
                color = Color.White,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = tarjeta.monto,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Composable para cada transaccion
@Composable
fun TransactionItem(transaccion: Transaction) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono de categoria en circulo
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE8EAF6)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = transaccion.icono,
                    contentDescription = transaccion.categoria,
                    tint = Color(0xFF3F51B5),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Nombre y categoria
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaccion.nombre,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp
                )
                Text(
                    text = transaccion.categoria,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            // Monto y hora
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = if (transaccion.monto >= 0) "+$${String.format("%.2f", transaccion.monto)}"
                           else "-$${String.format("%.2f", -transaccion.monto)}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = if (transaccion.monto >= 0) Color(0xFF34A853) else Color(0xFFEA4335)
                )
                Text(
                    text = transaccion.hora,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    JZOFinanceAppTheme {
        HomeScreen()
    }
}
