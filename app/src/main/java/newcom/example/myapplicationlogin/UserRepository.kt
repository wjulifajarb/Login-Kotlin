package newcom.example.myapplicationlogin

import android.content.Context
import org.json.JSONObject

class UserRepository(private val context: Context) {

    private fun cargarUsuarios(): List<User> {
        val listaUsuarios = mutableListOf<User>()

        val jsonString = context.assets.open("usuarios.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonObject = JSONObject(jsonString)
        val jsonArray  = jsonObject.getJSONArray("usuarios")

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            listaUsuarios.add(
                User(
                    id       = obj.getInt("id"),
                    usuario  = obj.getString("usuario"),
                    password = obj.getString("password"),
                    nombre   = obj.getString("nombre"),
                    rol      = obj.getString("rol")
                )
            )
        }
        return listaUsuarios
    }

    fun validarLogin(usuario: String, password: String): User? {
        return cargarUsuarios().find { user ->
            user.usuario == usuario && user.password == password
        }
    }
}