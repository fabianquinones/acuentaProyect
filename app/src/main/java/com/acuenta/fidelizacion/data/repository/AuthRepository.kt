package com.acuenta.fidelizacion.data.repository

import com.acuenta.fidelizacion.data.datastore.DataStoreManager
import com.acuenta.fidelizacion.data.model.User
import com.acuenta.fidelizacion.data.model.AppPreferences

class AuthRepository(private val dataStore: DataStoreManager) {

    val usersFlow = dataStore.usersFlow

    suspend fun registerUser(user: User): Result<Unit> {
        val current = dataStore.getUsersOnce()
        if (current.any { it.email == user.email }) {
            return Result.failure(Exception("El correo ya está registrado"))
        }
        dataStore.saveUsers(current + user)
        return Result.success(Unit)
    }

    suspend fun login(emailOrPhone: String, password: String): Result<User> {
        val users = dataStore.getUsersOnce()
        val user = users.find {
            (it.email == emailOrPhone || it.phone == emailOrPhone) && it.password == password
        } ?: return Result.failure(Exception("Usuario o contraseña incorrectos"))
        val prefs = dataStore.getPrefsOnce()
        dataStore.saveAppPreferences(prefs.copy(loggedUserId = user.id))
        return Result.success(user)
    }

    suspend fun getCurrentUser(): User? {
        val prefs = dataStore.getPrefsOnce()
        val users = dataStore.getUsersOnce()
        return users.find { it.id == prefs.loggedUserId }
    }
}
