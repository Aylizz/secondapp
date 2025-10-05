package com.example.secondapp

import android.R
import android.os.Bundle
import android.provider.ContactsContract
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Email = findViewById(R.id.emailLabel)
        Password = findViewById(R.id.passwordLabel)
        Button = findViewById(R.id.Button)

class MainActivity : AppCompatActivity() {

    private emailLabel: EditText
    private passwordLabel: EditText

        B.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email == "admin" && password == "admin") {
                Snackbar.makeText(this, "you registered succesfully!", Snackbar.LENGTH_SHORT).show()
            } else {
                Snackbar.makeText(this, "incorrect email or password", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}

passwordLabel passwordLabel = findViewbyId(passwordLabel);
emailLabel emailLabel = findViewbyId(emailLabel);
findViewbyId(R.id.Button).SetOnClickListener(new.view.OnClickListener() {

    @Override
    public void onClick(View v) {
        if (emailLabel.getAlpha() && passworlLabel.getAlpha() == 1) {
            emailLabel.animate().alpha && passwordLabel.animate().alpha(0); {
                else (emailLabel.animate().alpha && passwordLabel.animate().alpha(1);
    }

    }
    }
}
