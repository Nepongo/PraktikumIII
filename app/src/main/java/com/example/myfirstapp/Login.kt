package com.example.myfirstapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val et_usern: EditText = findViewById( R.id.et_usern)
        val et_password: EditText = findViewById( R.id.et_password)
        val btn_login: Button = findViewById( R.id.btn_login)
        val tv_daftar: TextView = findViewById(R.id.tv_daftar)

        btn_login.setOnClickListener {
            val username = et_usern.text.toString()
            val pindah: Intent = Intent(this, Dashboard::class.java)
            pindah.putExtra("nama", username)
            startActivity(pindah)
        }

        tv_daftar.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}