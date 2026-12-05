package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.StudyLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "gyan_sankalp_prefs")

class UserPreferences(private val context: Context) {
    private object Keys {
        val LOGGED_IN_STUDENT_ID = intPreferencesKey("logged_in_student_id")
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        val STUDY_LANGUAGE = stringPreferencesKey("study_language")
    }

    val loggedInStudentId: Flow<Int?> = context.dataStore.data.map { prefs ->
        prefs[Keys.LOGGED_IN_STUDENT_ID]?.takeIf { it > 0 }
    }

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.IS_DARK_MODE] ?: false
    }

    val studyLanguage: Flow<StudyLanguage> = context.dataStore.data.map { prefs ->
        val raw = prefs[Keys.STUDY_LANGUAGE] ?: StudyLanguage.BILINGUAL.name
        StudyLanguage.entries.firstOrNull { it.name == raw } ?: StudyLanguage.BILINGUAL
    }

    suspend fun setLoggedInStudentId(id: Int?) {
        context.dataStore.edit { prefs ->
            if (id == null) prefs.remove(Keys.LOGGED_IN_STUDENT_ID)
            else prefs[Keys.LOGGED_IN_STUDENT_ID] = id
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_DARK_MODE] = enabled
        }
    }

    suspend fun setStudyLanguage(language: StudyLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.STUDY_LANGUAGE] = language.name
        }
    }
}
