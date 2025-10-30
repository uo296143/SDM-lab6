package com.example.firebaseapp

import android.os.Bundle
import android.view.Menu
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.navigation.NavigationView
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class AuthActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    //private lateinit var binding: ActivityMainBinding

    private lateinit var emailEditText: EditText
    private lateinit var passwordEdtText: EditText
    private lateinit var singupButton: Button
    private lateinit var loginButton: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setUp()
    }

    private fun setUp(){
        val firebase = FirebaseAuth.getInstance()
        emailEditText = findViewById(R.id.emailEditText)
        passwordEdtText = findViewById(R.id.passwordEditText)
        singupButton = findViewById(R.id.signUpButton)
        loginButton = findViewById(R.id.loginButton)

        singupButton.setOnClickListener(){
            if(emailEditText.text.length > 0 && passwordEdtText.text.length > 0){
                firebase.createUserWithEmailAndPassword(
                    emailEditText.text.toString(),
                    passwordEdtText.text.toString())
                    .addOnCompleteListener()

            }


        }


    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}