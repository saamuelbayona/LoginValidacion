package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?){

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameInput = findViewById<EditText>(R.id.editTextUsername)
        val passwordInput = findViewById<EditText>(R.id.editTextPassword)
        val loginButton = findViewById<Button>(R.id.buttonLogin)

        loginButton.setOnClickListener {

            val username = usernameInput.text.toString()
            val password = passwordInput.text.toString()

            if (validateCredentials(username, password)){
                //loggeo completado
                val intent = Intent(this, SuccessActivity::class.java)
                startActivity(intent)
            }else{
                //mensaje error
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show() }

        }

    }

    private fun validateCredentials(username: String, password: String): Boolean{
        //Validacion con datos definidos
        return username == "samuel" && password == "1214"
    }

}