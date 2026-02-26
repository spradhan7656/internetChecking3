package com.example.internetchecking2.dataStore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class DataStoreManager(private val context: Context) {

    suspend fun <T> saveData(key: String, value: T) {
        context.dataStore.edit { prefs ->
            when (value) {
                is String -> prefs[stringPreferencesKey(key)] = value
                is Int -> prefs[intPreferencesKey(key)] = value
                is Boolean -> prefs[booleanPreferencesKey(key)] = value
                is Float -> prefs[floatPreferencesKey(key)] = value
                is Long -> prefs[longPreferencesKey(key)] = value
                is Double -> prefs[doublePreferencesKey(key)] = value
                else -> throw IllegalArgumentException("Unsupported type")
            }
        }
    }

    fun <T> getData(key: String, default: T): Flow<T> {
        return context.dataStore.data.map { prefs ->
            val result: Any? = when (default) {
                is String -> prefs[stringPreferencesKey(key)]
                is Int -> prefs[intPreferencesKey(key)]
                is Boolean -> prefs[booleanPreferencesKey(key)]
                is Float -> prefs[floatPreferencesKey(key)]
                is Long -> prefs[longPreferencesKey(key)]
                is Double -> prefs[doublePreferencesKey(key)]
                else -> null
            }
            (result ?: default) as T
        }
    }
}
