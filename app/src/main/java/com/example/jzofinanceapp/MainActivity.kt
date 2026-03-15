package com.example.jzofinanceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
        // Header con avatar, saludo y menu hamburguesa
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar circular
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE0D6CC)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Avatar",
                        modifier = Modifier.size(28.dp),
                        tint = Color(0xFF5D4E37)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Hola ${usuario.nombre}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Bienvenido",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjetas resumen: 1 grande izquierda + 2 chicas derecha
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tarjeta grande - Actividad de la Semana
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFE8F5E9)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = "Actividad",
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Actividad",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "de la Semana",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }

            // Columna derecha con 2 tarjetas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Tarjeta Ventas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFF5E6D3)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Ventas",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "$280.99",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                }

                // Tarjeta Ganancias
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFE8E0F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Ganancias",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "$280.99",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Encabezado de transacciones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Transactions",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = {}) {
                Text(
                    text = "See All",
                    color = Color.Gray
                )
            }
        }

        // Lista de transacciones con LazyColumn
        val transacciones = listOf(
            Transaction("Supermarket", "Groceries", 45.99, "10:30 AM", Icons.Default.ShoppingCart),
            Transaction("Gas Station", "Fuel", -30.50, "12:15 PM", Icons.Default.ShoppingCart),
            Transaction("Coffee Shop", "Food & Drinks", 5.75, "8:00 AM", Icons.Default.ShoppingCart),
            Transaction("Electronics Store", "Electronics", 299.99, "Yesterday", Icons.Default.ShoppingCart),
            Transaction("Bookstore", "Books", 22.50, "Yesterday", Icons.Default.ShoppingCart),
            Transaction("Restaurant", "Dining", 15.00, "Monday", Icons.Default.ShoppingCart),
            Transaction("Pharmacy", "Groceries", 12.30, "Sunday", Icons.Default.ShoppingCart),
            Transaction("Uber", "Fuel", 18.75, "Saturday", Icons.Default.ShoppingCart),
            Transaction("Netflix", "Electronics", 15.99, "Friday", Icons.Default.ShoppingCart),
            Transaction("Pizza Place", "Food & Drinks", 23.50, "Friday", Icons.Default.ShoppingCart)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(transacciones) { transaccion ->
                TransactionItem(transaccion)
            }
        }
    }
}

// Composable para cada transaccion
@Composable
fun TransactionItem(transaccion: Transaction) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icono circular negro con carrito blanco
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color(0xFF2C2C2C)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = transaccion.icono,
                contentDescription = transaccion.categoria,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Nombre y categoria
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaccion.nombre,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Text(
                text = transaccion.categoria,
                color = Color.Gray,
                fontSize = 13.sp
            )
        }

        // Monto y hora
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "$${String.format("%.2f", transaccion.monto)}",
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp
            )
            Text(
                text = transaccion.hora,
                color = Color.Gray,
                fontSize = 13.sp
            )
        }
    }

    // Linea divisora
    HorizontalDivider(
        modifier = Modifier.padding(start = 60.dp),
        color = Color(0xFFE0E0E0)
    )
}

@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    JZOFinanceAppTheme {
        HomeScreen()
    }
}
