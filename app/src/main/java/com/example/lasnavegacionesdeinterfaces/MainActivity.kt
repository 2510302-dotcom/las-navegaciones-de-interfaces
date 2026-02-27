package com.example.lasnavegacionesdeinterfaces



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppPrincipal()
            }
        }
    }
}

// --- TODA LA LÓGICA EN UN SOLO LUGAR ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPrincipal() {
    // Estado para controlar qué pantalla vemos: "inicio", "datos" o "precios"
    var pantallaActual by remember { mutableStateOf("inicio") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(16.dp))
                Text("MENÚ", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Datos Propios") },
                    selected = pantallaActual == "datos",
                    onClick = {
                        pantallaActual = "datos"
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("Lista de Precios") },
                    selected = pantallaActual == "precios",
                    onClick = {
                        pantallaActual = "precios"
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Hola Nombre!") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            },
            floatingActionButton = {
                // El botón de "Regresar" de tu dibujo (flecha abajo a la derecha)
                if (pantallaActual != "inicio") {
                    FloatingActionButton(onClick = { pantallaActual = "inicio" }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Volver")
                    }
                }
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                when (pantallaActual) {
                    "inicio" -> PantallaInicio()
                    "datos" -> PantallaDatos()
                    "precios" -> PantallaPrecios()
                }
            }
        }
    }
}

@Composable
fun PantallaInicio() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Borra el Text(text = "LOGO"...) y pon esto:
        Image(
            painter = painterResource(id = R.drawable.mi_logo),
            contentDescription = "Logo de la aplicación",
            modifier = Modifier.size(250.dp) // Aquí controlas el tamaño
        )
    }
}

@Composable
fun PantallaDatos() {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Círculo del perfil de tu dibujo
        Image(
            painter = painterResource(id = R.drawable.mi_foto),
            contentDescription = "Mi Foto",
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .border(3.dp, Color.White, CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("Nombre: CRISTIAN CESAR", fontSize = 20.sp)
        Text("Apellido: VELASCO VERGARA", fontSize = 20.sp)
        Text("Edad: 21", fontSize = 20.sp)
        Text("Dirección: SAN BARTOLO TUTOTEPEC HIDALGO CALLE 2", fontSize = 18.sp, color = Color.DarkGray)
    }
}

@Composable
fun PantallaPrecios() {
    val productos = listOf("Producto 1" to "$100", "Producto 2" to "$50", "Producto 3" to "$200", "Producto 4" to "$15")

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(productos) { producto ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(producto.first, fontSize = 18.sp)
                Text(producto.second, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            HorizontalDivider()
        }
    }
}