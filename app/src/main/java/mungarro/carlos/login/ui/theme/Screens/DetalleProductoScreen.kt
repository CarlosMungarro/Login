package mungarro.carlos.login.ui.theme.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import mungarro.carlos.login.Data.Producto

@Composable
fun DetalleProductoScreen(
    producto: Producto,
    onAgregarClick: () -> Unit,
    onVolverClick: () -> Unit
) {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Image(
            painterResource(producto.imagen),
            contentDescription = producto.nombre,
            modifier = Modifier.height(200.dp)
        )

        Text(producto.nombre)

        Text("$${producto.precio}")

        Text(producto.descripcion)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onAgregarClick
        ) {

            Text("Agregar al carrito")

        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onVolverClick
        ) {

            Text("Volver")

        }

    }

}