package mungarro.carlos.login

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {

    private val sharedPreferenes: SharedPreferences =
        context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveLoginStatus(isLoggedIn: Boolean){

        sharedPreferenes.edit().putBoolean("is_logged_in",isLoggedIn).apply()

    }

    fun isLoggedIn(): Boolean {
        return sharedPreferenes.getBoolean("is_logged_in", false)

    }

    fun logout(){

        sharedPreferenes.edit().clear().apply()

    }

}
