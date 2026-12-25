package com.example.tasks.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar

data class UserPreferences(
    val selectedDateMillis: Long,
    val sortOrder: SortOrder
)

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {
    private object Keys {
        val SELECTED_DATE_MILLIS = longPreferencesKey("selected_date_millis")
        val SORT_ORDER = stringPreferencesKey("sort_order")
    }

    val userPreferencesFlow: Flow<UserPreferences> = dataStore.data.map { prefs ->
        val date = prefs[Keys.SELECTED_DATE_MILLIS] ?: todayStartMillis()
        val sortName = prefs[Keys.SORT_ORDER] ?: SortOrder.DATE_ASC.name
        val sortOrder = runCatching { SortOrder.valueOf(sortName) }.getOrDefault(SortOrder.DATE_ASC)
        UserPreferences(selectedDateMillis = date, sortOrder = sortOrder)
    }

    suspend fun saveSelectedDate(dateMillis: Long) {
        dataStore.edit { prefs ->
            prefs[Keys.SELECTED_DATE_MILLIS] = dateMillis
        }
    }

    suspend fun saveSortOrder(sortOrder: SortOrder) {
        dataStore.edit { prefs ->
            prefs[Keys.SORT_ORDER] = sortOrder.name
        }
    }
}

fun todayStartMillis(): Long {
    val cal = Calendar.getInstance()
    cal.set(Calendar.HOUR_OF_DAY, 0)
    cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}
