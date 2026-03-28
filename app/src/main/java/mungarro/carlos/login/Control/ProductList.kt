package mungarro.carlos.login.Control

import mungarro.carlos.login.R
import mungarro.carlos.login.Data.Producto

object ProductList {

    val productos = listOf(

        Producto(
            1,
            "PC Gamer",
            15000.0,
            R.drawable.pc_gamer,
            "Pc de gama baja para gamers que quieren comenzar con el mundo gaming"
        ),

        Producto(
            2,
            "Mouse Gamer",
            500.0,
            R.drawable.mouse_gamer,
            "Mouse gamer para ser bien pro"
        ),

        Producto(
            3,
            "Teclado Mecánico",
            1200.0,
            R.drawable.teclado_mecanico,
            "Teclado mecánico con switches perrones"
        ),

        Producto(
            4,
            "Audífonos",
            800.0,
            R.drawable.audifonos,
            "Audífonos para escuchar pasos enemigos"
        )

    )

    fun filtrarProductos(texto: String): List<Producto> {

        if (texto.isEmpty()) {

            return productos

        }

        return productos.filter {

            it.nombre.contains(texto, ignoreCase = true)

        }

    }

    fun obtenerProductoPorId(id: Int): Producto? {

        return productos.find {

            it.id == id

        }

    }

}



