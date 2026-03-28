package mungarro.carlos.login.Control

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import mungarro.carlos.login.Data.Producto

class Carrito(context: Context) {

    private val prefs =
        context.getSharedPreferences("carrito_prefs", Context.MODE_PRIVATE)

    private val gson = Gson()

    fun guardarCarrito(lista: List<Producto>) {

        val json = gson.toJson(lista)

        prefs.edit()
            .putString("carrito", json)
            .apply()

    }

    fun obtenerCarrito(): MutableList<Producto> {

        val json = prefs.getString("carrito", null)

        if (json != null) {

            val type =
                object : TypeToken<MutableList<Producto>>() {}.type

            val listaGuardada: MutableList<Producto> =
                gson.fromJson(json, type)


            val listaReal = mutableListOf<Producto>()

            listaGuardada.forEach {

                val productoReal =
                    ProductList.obtenerProductoPorId(it.id)

                if (productoReal != null) {

                    listaReal.add(productoReal)

                }

            }

            return listaReal

        }

        return mutableListOf()

    }

}

