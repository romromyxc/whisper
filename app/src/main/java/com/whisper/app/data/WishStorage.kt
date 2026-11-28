package com.whisper.app.data

import android.content.Context
import com.whisper.app.model.SavedWish
import org.json.JSONArray
import org.json.JSONObject

class WishStorage(context: Context) {
    private val prefs = context.getSharedPreferences("whisper_prefs", Context.MODE_PRIVATE)

    fun hasSeenIntro(): Boolean = prefs.getBoolean("seen_intro", false)

    fun setIntroSeen() {
        prefs.edit().putBoolean("seen_intro", true).apply()
    }

    fun saveWish(wish: SavedWish) {
        val current = getSavedWishes().toMutableList()
        current.add(0, wish)
        val array = JSONArray()
        current.forEach { item ->
            val obj = JSONObject().apply {
                put("id", item.id)
                put("wishStatement", item.wishStatement)
                put("senderName", item.senderName)
                put("senderPhone", item.senderPhone)
                put("city", item.city)
                put("workMode", item.workMode)
                put("timestamp", item.timestamp)
            }
            array.put(obj)
        }
        prefs.edit().putString("saved_wishes", array.toString()).apply()
    }

    fun getSavedWishes(): List<SavedWish> {
        val raw = prefs.getString("saved_wishes", null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                SavedWish(
                    id = obj.optString("id"),
                    wishStatement = obj.optString("wishStatement"),
                    senderName = obj.optString("senderName"),
                    senderPhone = obj.optString("senderPhone"),
                    city = obj.optString("city"),
                    workMode = obj.optString("workMode"),
                    timestamp = obj.optString("timestamp")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
