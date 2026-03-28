package mungarro.carlos.login.ui.theme.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import mungarro.carlos.login.Data.Producto


@Composable
fun CarritoScreen(
    lista: MutableList<Producto>,
    onEliminarClick: (Producto) -> Unit,
    onVolverClick: () -> Unit
) {

    val total = lista.sumOf { it.precio }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(8.dp)
    ) {

        Text(
            text = " Carrito de compras",
            style = MaterialTheme.typography.headlineMedium
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(lista) { producto ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Image(
                            painter = painterResource(producto.imagen),
                            contentDescription = producto.nombre,
                            modifier = Modifier.size(70.dp)
                        )

                        Spacer(
                            modifier = Modifier.width(12.dp)
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(producto.nombre)

                            Text("$${producto.precio}")

                        }

                        Button(
                            onClick = {

                                onEliminarClick(producto)

                            }
                        ) {

                            Text("❌")

                        }

                    }

                }

            }

        }

        Divider()

        Text("Productos: ${lista.size}")

        Text("Total: $${total}")

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onVolverClick,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Volver")

        }

    }

}