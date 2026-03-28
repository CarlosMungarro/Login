package mungarro.carlos.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import mungarro.carlos.login.Control.Carrito
import mungarro.carlos.login.Data.Producto
import mungarro.carlos.login.ui.theme.Screens.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        val prefs = PreferenceManager(this)

        enableEdgeToEdge()

        setContent {

            var screenState by remember {
                mutableStateOf(
                    if (prefs.isLoggedIn()) "HOME"
                    else "LOGIN"
                )
            }

            if (screenState == "LOGIN") {

                LoginScreen {

                    prefs.saveLoginStatus(true)

                    screenState = "HOME"

                }

            } else {

                HomeScreen {

                    prefs.logout()

                    screenState = "LOGIN"

                }

            }

        }

    }

}

@Composable
fun HomeScreen(onLogoutClick: () -> Unit) {

    val context = LocalContext.current

    val carritoPrefs = remember {
        Carrito(context)
    }

    var pantallaActual by remember {
        mutableStateOf("PRODUCTOS")
    }

    var productoSeleccionado by remember {
        mutableStateOf<Producto?>(null)
    }

    val carrito = remember {
        mutableStateListOf<Producto>().apply {

            addAll(
                carritoPrefs.obtenerCarrito()
            )

        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Box(
            modifier = Modifier.weight(1f)
        ) {

            when (pantallaActual) {

                "PRODUCTOS" -> ProductosScreen(

                    onCarritoClick = {
                        pantallaActual = "CARRITO"
                    },

                    onProductoClick = {

                        productoSeleccionado = it

                        pantallaActual = "DETALLE"

                    },

                    onAgregarClick = {

                        carrito.add(it)

                        carritoPrefs.guardarCarrito(carrito)

                    }

                )

                "DETALLE" -> productoSeleccionado?.let {

                    DetalleProductoScreen(

                        producto = it,

                        onAgregarClick = {

                            carrito.add(it)

                            carritoPrefs.guardarCarrito(carrito)

                        },

                        onVolverClick = {

                            pantallaActual = "PRODUCTOS"

                        }

                    )

                }

                "CARRITO" -> CarritoScreen(

                    lista = carrito,

                    onEliminarClick = { producto ->

                        carrito.remove(producto)

                        carritoPrefs.guardarCarrito(carrito)

                    },

                    onVolverClick = {

                        pantallaActual = "PRODUCTOS"

                    }

                )

            }

        }

        Button(
            onClick = onLogoutClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .navigationBarsPadding()
        ) {

            Text(" Cerrar sesión")

        }

    }

}

@Composable
fun LoginScreen(onLoginClick: () -> Unit) {

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

    var errorMessage by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            "Login",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = email,

            onValueChange = {

                email = it

                errorMessage = ""

            },

            label = {
                Text("Correo")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(

            value = password,

            onValueChange = {

                password = it

                errorMessage = ""

            },

            label = {
                Text("Contraseña")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage.isNotEmpty()) {

            Text(
                errorMessage,
                color = MaterialTheme.colorScheme.error
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                if (email == "admin@gmail.com"
                    && password == "1234"
                ) {

                    onLoginClick()

                } else {

                    errorMessage =
                        "Credenciales incorrectas"

                }

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Entrar")

        }

    }

}