package com.example.thuvien.repository;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.database.LibraryDatabase;
import com.example.thuvien.database.LibraryDatabaseProvider;

public abstract class BaseRepositoryTemplate {

    protected final Context appContext;
    protected final LibraryDatabase dbHelper;

    protected BaseRepositoryTemplate(Context context) {
        this.appContext = context.getApplicationContext();
        this.dbHelper = LibraryDatabaseProvider.getInstance(this.appContext);
    }

    @FunctionalInterface
    protected interface DatabaseTask<T> {
        T run(SQLiteDatabase db);
    }

    // DESIGN PATTERN: Template Method
    // Purpose: Standardize DB open/close and transaction lifecycle for all repositories.
    // Used in: AccountQueryDB, MyQueryDB, MuonTraQueryDB, XuPhatQueryDB
    // Benefit: Removes duplicated resource-handling boilerplate and keeps persistence code safer.
    protected final <T> T executeRead(DatabaseTask<T> task) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try {
            return task.run(db);
        } finally {
            if (db.isOpen()) {
                db.close();
            }
        }
    }

    protected final <T> T executeWrite(DatabaseTask<T> task) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            return task.run(db);
        } finally {
            if (db.isOpen()) {
                db.close();
            }
        }
    }

    protected final boolean executeTransaction(DatabaseTask<Boolean> task) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            db.beginTransaction();
            boolean result = task.run(db);
            if (result) {
                db.setTransactionSuccessful();
            }
            return result;
        } finally {
            if (db.inTransaction()) {
                db.endTransaction();
            }
            if (db.isOpen()) {
                db.close();
            }
        }
    }
}
