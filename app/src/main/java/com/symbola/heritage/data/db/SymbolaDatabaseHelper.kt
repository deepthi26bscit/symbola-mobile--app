package com.symbola.heritage.data.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.symbola.heritage.data.model.HeritageItem

/**
 * Local SQLite database storing user accounts, administrator accounts,
 * and cultural heritage entries using parameterized queries.
 */
class SymbolaDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.enableWriteAheadLogging()
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_USERS (
                email TEXT PRIMARY KEY,
                display_name TEXT NOT NULL,
                mobile_number TEXT NOT NULL,
                password_salt TEXT NOT NULL,
                password_hash TEXT NOT NULL,
                updated_at_ms INTEGER NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_ADMINS (
                email TEXT PRIMARY KEY,
                display_name TEXT NOT NULL,
                phone TEXT NOT NULL,
                role_title TEXT NOT NULL,
                bio TEXT NOT NULL,
                password_salt TEXT NOT NULL,
                password_hash TEXT NOT NULL,
                failed_attempts INTEGER NOT NULL DEFAULT 0,
                locked_until_ms INTEGER NOT NULL DEFAULT 0,
                updated_at_ms INTEGER NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_CULTURAL_ITEMS (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                native_name TEXT NOT NULL,
                category TEXT NOT NULL,
                region TEXT NOT NULL,
                origin TEXT NOT NULL,
                era_label TEXT NOT NULL,
                sort_year INTEGER NOT NULL,
                short_tagline TEXT NOT NULL,
                core_meaning TEXT NOT NULL,
                historical_context TEXT NOT NULL,
                traditions_and_usage TEXT NOT NULL,
                is_unesco INTEGER NOT NULL DEFAULT 0,
                updated_at_ms INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onCreate(db)
    }

    fun upsertUser(
        email: String,
        displayName: String,
        mobileNumber: String,
        passwordSalt: String,
        passwordHash: String
    ) {
        val values = ContentValues().apply {
            put("email", email.trim().lowercase())
            put("display_name", displayName.trim())
            put("mobile_number", mobileNumber.trim())
            put("password_salt", passwordSalt)
            put("password_hash", passwordHash)
            put("updated_at_ms", System.currentTimeMillis())
        }
        writableDatabase.insertWithOnConflict(
            TABLE_USERS,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun upsertAdmin(
        email: String,
        displayName: String,
        phone: String,
        roleTitle: String,
        bio: String,
        passwordSalt: String,
        passwordHash: String,
        failedAttempts: Int,
        lockedUntilMs: Long
    ) {
        val values = ContentValues().apply {
            put("email", email.trim().lowercase())
            put("display_name", displayName.trim())
            put("phone", phone.trim())
            put("role_title", roleTitle.trim())
            put("bio", bio.trim())
            put("password_salt", passwordSalt)
            put("password_hash", passwordHash)
            put("failed_attempts", failedAttempts)
            put("locked_until_ms", lockedUntilMs)
            put("updated_at_ms", System.currentTimeMillis())
        }
        writableDatabase.insertWithOnConflict(
            TABLE_ADMINS,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun seedCulturalItemsIfEmpty(items: List<HeritageItem>) {
        if (getCulturalItemsCount() > 0) return
        val db = writableDatabase
        val now = System.currentTimeMillis()
        db.beginTransaction()
        try {
            items.forEach { item ->
                val values = ContentValues().apply {
                    put("id", item.id)
                    put("title", item.title)
                    put("native_name", item.nativeOrAltName)
                    put("category", item.category.name)
                    put("region", item.region.name)
                    put("origin", item.origin)
                    put("era_label", item.eraLabel)
                    put("sort_year", item.sortYear)
                    put("short_tagline", item.shortTagline)
                    put("core_meaning", item.coreMeaning)
                    put("historical_context", item.historicalContext)
                    put("traditions_and_usage", item.traditionsAndUsage)
                    put("is_unesco", if (item.historicalContext.contains("UNESCO", ignoreCase = true)) 1 else 0)
                    put("updated_at_ms", now)
                }
                db.insertWithOnConflict(
                    TABLE_CULTURAL_ITEMS,
                    null,
                    values,
                    SQLiteDatabase.CONFLICT_REPLACE
                )
            }
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun getCulturalItemsCount(): Int {
        readableDatabase.rawQuery("SELECT COUNT(*) FROM $TABLE_CULTURAL_ITEMS", null).use { cursor ->
            return if (cursor.moveToFirst()) cursor.getInt(0) else 0
        }
    }

    companion object {
        private const val DATABASE_NAME = "symbola_heritage.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USERS = "users"
        private const val TABLE_ADMINS = "admins"
        private const val TABLE_CULTURAL_ITEMS = "cultural_items"
    }
}
