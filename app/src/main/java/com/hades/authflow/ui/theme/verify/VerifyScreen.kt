package com.hades.authflow.ui.theme.verify

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
@Composable
fun VerifyScreen(navController: NavController, email: String) {

    val auth = FirebaseAuth.getInstance()
    val context = LocalContext.current   // ✅ OUTSIDE callback

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Email sent to: $email")

        Button(onClick = {

            val user = auth.currentUser

            user?.sendEmailVerification()?.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Email sent again", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Failed to send email", Toast.LENGTH_SHORT).show()
                }
            }

        }) {
            Text("Resend Email")
        }

        Button(onClick = {

            val user = auth.currentUser

            user?.reload()?.addOnCompleteListener { task ->
                if (task.isSuccessful) {

                    if (user.isEmailVerified) {
                        navController.navigate("profile")
                    } else {
                        Toast.makeText(context, "Email not verified", Toast.LENGTH_SHORT).show()
                    }

                } else {
                    Toast.makeText(context, "Reload failed", Toast.LENGTH_SHORT).show()
                }
            }

        }) {
            Text("I Verified")
        }
    }
}