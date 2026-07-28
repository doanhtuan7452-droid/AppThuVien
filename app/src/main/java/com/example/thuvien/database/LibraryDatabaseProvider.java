package com.example.thuvien.database;

import android.content.Context;

public final class LibraryDatabaseProvider {

    // DESIGN PATTERN: Singleton
    // Purpose: Guarantee a single shared SQLiteOpenHelper instance across repositories.
    // Used in: BaseRepositoryTemplate
    // Benefit: Reduces duplicated helper creation and centralizes DB helper lifecycle.
    //
    // DESIGN PATTERN: Lazy Initialization
    // Purpose: Create the database helper only when first needed.
    // Used in: getInstance(Context)
    // Benefit: Avoids eager resource allocation during app startup.
    private static volatile LibraryDatabase instance;

    private LibraryDatabaseProvider() {
    }

    public static LibraryDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (LibraryDatabaseProvider.class) {
                if (instance == null) {
                    instance = new LibraryDatabase(context.getApplicationContext());
                }
            }
        }
        return instance;
    }
}
