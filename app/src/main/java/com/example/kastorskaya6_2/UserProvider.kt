package com.example.kastorskaya6_2

import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri

class UserProvider : ContentProvider() {

    companion object {

        const val AUTHORITY =
            "com.example.kastorskaya6_2.provider"

        const val USERS = 1

        val CONTENT_URI: Uri =
            Uri.parse("content://$AUTHORITY/users")

        val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "users", USERS)
        }
    }

    override fun onCreate(): Boolean {
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {

        when (uriMatcher.match(uri)) {

            USERS -> {

                val cursor = MatrixCursor(
                    arrayOf(
                        "_id",
                        "name",
                        "age",
                        "email"
                    )
                )

                cursor.addRow(
                    arrayOf(
                        1,
                        "Ksenia",
                        20,
                        "Ksenia@mail.com"
                    )
                )

                return cursor
            }
        }

        return null
    }

    override fun getType(uri: Uri): String? {
        return null
    }

    override fun insert(
        uri: Uri,
        values: ContentValues?
    ): Uri? {
        return null
    }

    override fun delete(
        uri: Uri,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        return 0
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        return 0
    }
}