package controller

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.walletapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun goToRegistration(view: View) {
        startActivity(Intent(this, RegistrationActivity::class.java))
    }

    fun goToStatement(view: View) {
        startActivity(Intent(this, StatementActivity::class.java))
    }

    fun exitApp(view: View) {
        finish()
    }
}