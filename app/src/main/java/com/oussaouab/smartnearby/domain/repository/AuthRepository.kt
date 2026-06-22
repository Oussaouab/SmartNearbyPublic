package com.oussaouab.smartnearby.domain.repository

import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    fun getCurrentUser(): FirebaseUser?
    fun isUserLoggedIn(): Boolean
    suspend fun signInWithGoogleToken(idToken: String): Result<FirebaseUser?>
    fun signOut()
}
