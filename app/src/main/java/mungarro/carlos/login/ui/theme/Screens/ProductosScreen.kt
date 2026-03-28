package mungarro.carlos.login.ui.theme.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import mungarro.carlos.login.Control.ProductList
import mungarro.carlos.login.Data.Producto

@Composable
fun ProductosScreen(
    onCarritoClick: () -> Unit,
    onProductoClick: (Producto) -> Unit,
    onAgregarClick: (Producto) -> Unit
) {

    var textoBusqueda by remember {
        mutableStateOf("")
    }

    val productosFiltrados =
        ProductList.filtrarProductos(textoBusqueda)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 8.dp)
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {

            OutlinedTextField(

                value = textoBusqueda,

                onValueChange = {

                    textoBusqueda = it

                },

                label = {
                    Text("Buscar")
                },

                modifier = Modifier.weight(1f)

            )

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Button(
                onClick = {
                    onCarritoClick()
                }
            ) {

                Text("Carrito")

            }

        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )


        LazyColumn {

            items(productosFiltrados) {

                ProductoItem(

                    producto = it,

                    onProductoClick = {
                        onProductoClick(it)
                    },

                    onAgregarClick = {
                        onAgregarClick(it)
                    }

                )

            }

        }

    }

}

@Composable
fun ProductoItem(
    producto: Producto,
    onProductoClick: () -> Unit,
    onAgregarClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(8.dp)
        ) {

            Image(
                painter = painterResource(producto.imagen),
                contentDescription = producto.nombre,
                modifier = Modifier.height(100.dp)
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(producto.nombre)

            Text("$${producto.precio}")

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Row {

                Button(
                    onClick = onProductoClick
                ) {

                    Text("Ver")

                }

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Button(
                    onClick = onAgregarClick
                ) {

                    Text("Agregar")

                }

            }

        }

    }

}





