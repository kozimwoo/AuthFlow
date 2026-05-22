package com.hades.authflow.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.hades.authflow.model.User


class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun register(email: String, password: String, onSuccess: () -> Unit) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    onSuccess()
                }
            }
    }

    fun saveUser(user: User) {

        val uid = auth.currentUser?.uid!!

        db.collection("users")
            .document(uid)
            .set(user)
    }
}