package com.acuenta.fidelizacion.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.acuenta.fidelizacion.data.model.AppPreferences
import com.acuenta.fidelizacion.data.model.RouteProgress
import com.acuenta.fidelizacion.data.model.User
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString

private val Context.dataStore by preferencesDataStore("acuentaprefs")

class DataStoreManager(private val context: Context) {

    companion object {
        private val KEY_USERS = stringPreferencesKey("users_json")
        private val KEY_PREFS = stringPreferencesKey("app_prefs_json")
        private val KEY_ROUTE = stringPreferencesKey("route_progress_json")
    }

    private val json = Json { ignoreUnknownKeys = true }

    val appPreferencesFlow = context.dataStore.data.map { prefs ->
        prefs[KEY_PREFS]?.let { json.decodeFromString<AppPreferences>(it) }
            ?: AppPreferences()
    }

    suspend fun saveAppPreferences(appPreferences: AppPreferences) {
        context.dataStore.edit { prefs ->
            prefs[KEY_PREFS] = json.encodeToString(appPreferences)
        }
    }

    val usersFlow = context.dataStore.data.map { prefs ->
        prefs[KEY_USERS]?.let { json.decodeFromString<List<User>>(it) }
            ?: emptyList()
    }

    suspend fun saveUsers(users: List<User>) {
        context.dataStore.edit { prefs ->
            prefs[KEY_USERS] = json.encodeToString(users)
        }
    }

    val routeProgressFlow = context.dataStore.data.map { prefs ->
        prefs[KEY_ROUTE]?.let { json.decodeFromString<RouteProgress>(it) }
            ?: RouteProgress()
    }

    suspend fun saveRouteProgress(progress: RouteProgress) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ROUTE] = json.encodeToString(progress)
        }
    }

    // helpers for convenience in repositories
    suspend fun getUsersOnce(): List<User> = usersFlow.first()
    suspend fun getPrefsOnce(): AppPreferences = appPreferencesFlow.first()
    suspend fun getRouteOnce(): RouteProgress = routeProgressFlow.first()
}
