package com.example.tasteexplorer

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

@SuppressLint("ParcelCreator")
class DBHelper(context: Context) : SQLiteOpenHelper(context, DBNAME, null, DB_VERSION) {
    data class Usuario(val id: Long, val username: String, val email: String, val password: String)

    companion object {
        private const val DBNAME = "TE.db"
        private const val DB_VERSION = 1
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val query = ("CREATE TABLE USERS(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "email TEXT, " +
                "password TEXT)")
        db?.execSQL(query)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val query = "DROP TABLE IF EXISTS USERS"
        db?.execSQL(query)
    }

    fun insertarUsuario(name: String, email: String, pass: String): Long {
        val values = ContentValues().apply {
            put("username", name)
            put("email", email)
            put("password", pass)
        }
        return writableDatabase.insert("USERS", null, values)
    }

    fun leerUsuario(email: String, pass: String): Boolean {
        val args = arrayOf(email, pass)
        val consulta = readableDatabase.query("USERS", null, "email = ? AND password = ?", args, null, null, null)
        val usuario = consulta.count > 0
        consulta.close()
        return usuario
    }


    fun obtenerUsuarioPorNombre(email: String): Usuario? {
        val db = readableDatabase
        val args = arrayOf(email)
        val consulta = db.query("USERS", null, "email = ?", args, null, null, null)

        if (consulta.moveToFirst()) {
            val id = consulta.getLong(consulta.getColumnIndex("id"))
            val email = consulta.getString(consulta.getColumnIndex("email"))
            val password = consulta.getString(consulta.getColumnIndex("password"))
            val nombre = consulta.getString(consulta.getColumnIndex("username"))

            return Usuario(id, email, password, nombre)
        }
        consulta.close()
        return null
    }
    fun leerusuario(email: String, password: String): Boolean {
        val db = readableDatabase
        val args = arrayOf(email, password)
        val consulta = db.query("USERS", null, "email = ? AND password = ?", args, null, null, null)
        val usuario = consulta.count > 0
        consulta.close()
        return usuario
    }

    fun actualizarUsuario(id: Long, nuevoUsername: String, nuevoEmail: String, nuevaPassword: String): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("username", nuevoUsername)
            put("email", nuevoEmail)
            put("password", nuevaPassword)
        }
        val args = arrayOf(id.toString())
        return db.update("USERS", values, "id = ?", args)
    }
}