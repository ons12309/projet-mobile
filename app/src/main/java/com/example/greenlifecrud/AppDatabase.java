package com.example.greenlifecrud;

import android.content.Context;
import android.os.AsyncTask;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Centre.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract CentreDao centreDao();

    // Singleton pattern to prevent multiple instances
    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "greenlife_database")
                            .addCallback(roomDatabaseCallback)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    // Callback to populate database with sample data on creation
    private static final RoomDatabase.Callback roomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            new PopulateDbAsync(INSTANCE).execute();
        }
    };

    // AsyncTask to insert sample data
    private static class PopulateDbAsync extends AsyncTask<Void, Void, Void> {
        private final CentreDao dao;

        PopulateDbAsync(AppDatabase db) {
            dao = db.centreDao();
        }

        @Override
        protected Void doInBackground(final Void... params) {
            // Clear existing data
            dao.deleteAll();

            // Add sample centres
            Centre centre1 = new Centre("Centre Ville",
                    "123 Rue Principale, Ville",
                    45.5017, -73.5673, "Plastique, Verre");

            Centre centre2 = new Centre("ÉcoPoint Nord",
                    "456 Avenue du Nord, Quartier Nord",
                    45.5117, -73.5773, "Papier, Carton");

            Centre centre3 = new Centre("Recyclage Sud",
                    "789 Boulevard du Sud, Sud-Ville",
                    45.4917, -73.5573, "Métal, Électronique");

            dao.insert(centre1);
            dao.insert(centre2);
            dao.insert(centre3);

            return null;
        }
    }
}