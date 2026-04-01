package com.example.afinal;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.afinal.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class DatabaseManager extends SQLiteOpenHelper {

    private static final String DB_NAME = "movie_app.db";
    private static final int DB_VERSION = 1;
    private Context context;

    public DatabaseManager(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USER
        db.execSQL("CREATE TABLE USER (" +
                "id_user INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_name TEXT," +
                "password TEXT," +
                "email TEXT," +
                "avatar TEXT," +
                "gender TEXT," +
                "status TEXT," +
                "phone TEXT," +
                "create_at TEXT," +
                "update_at TEXT)");

        // GENRE
        db.execSQL("CREATE TABLE GENRE (" +
                "id_genre INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title_genre TEXT," +
                "description TEXT," +
                "create_at TEXT," +
                "update_at TEXT)");

        // VIDEO
        db.execSQL("CREATE TABLE VIDEO_MOVIE (" +
                "id_video INTEGER PRIMARY KEY AUTOINCREMENT," +
                "video_path TEXT," +
                "create_at TEXT," +
                "update_at TEXT)");

        // MOVIE
        db.execSQL("CREATE TABLE MOVIE (" +
                "id_movie INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_genre INTEGER," +
                "id_video INTEGER," +
                "image_path TEXT," +
                "title TEXT," +
                "duration INTEGER," +
                "description TEXT," +
                "create_at TEXT," +
                "update_at TEXT," +
                "FOREIGN KEY(id_genre) REFERENCES GENRE(id_genre) ON DELETE CASCADE," +
                "FOREIGN KEY(id_video) REFERENCES VIDEO_MOVIE(id_video) ON DELETE CASCADE)");

        // CINEMA
        db.execSQL("CREATE TABLE CINEMA (" +
                "id_cinema INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_genre INTEGER," +
                "in_theaters INTEGER," +
                "name_cinema TEXT," +
                "img_cinema_path TEXT," +
                "location TEXT," +
                "phone TEXT," +
                "create_at TEXT," +
                "update_at TEXT," +
                "FOREIGN KEY(id_genre) REFERENCES GENRE(id_genre) ON DELETE CASCADE)");

        // BOOKING
        db.execSQL("CREATE TABLE CINEMA_USER (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_cinema INTEGER," +
                "id_user INTEGER," +
                "create_at TEXT," +
                "update_at TEXT," +
                "FOREIGN KEY(id_cinema) REFERENCES CINEMA(id_cinema) ON DELETE CASCADE," +
                "FOREIGN KEY(id_user) REFERENCES USER(id_user) ON DELETE CASCADE)");

        // IMPORT RECORDS INTO DB
        // GENRE
        db.execSQL("INSERT INTO GENRE(title_genre) VALUES('Funny')");
        db.execSQL("INSERT INTO GENRE(title_genre) VALUES('Horror')");
        db.execSQL("INSERT INTO GENRE(title_genre) VALUES('Love')");

        // MOVIE
        db.execSQL("INSERT INTO MOVIE(title,image_path,id_genre) VALUES('Narcos test db','narcos',1)");
        db.execSQL("INSERT INTO MOVIE(title,image_path,id_genre) VALUES('Tiger King test db','tiger_king',2)");
        db.execSQL("INSERT INTO MOVIE(title,image_path,id_genre) VALUES('Ozark test db','ozark',3)");
        db.execSQL("INSERT INTO MOVIE(title,image_path,id_genre) VALUES('The Watcher test db','the_watcher',1)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS CINEMA_USER");
        db.execSQL("DROP TABLE IF EXISTS CINEMA");
        db.execSQL("DROP TABLE IF EXISTS MOVIE");
        db.execSQL("DROP TABLE IF EXISTS VIDEO_MOVIE");
        db.execSQL("DROP TABLE IF EXISTS GENRE");
        db.execSQL("DROP TABLE IF EXISTS USER");

        onCreate(db);
    }

    public List<Movie> getMoviesByGenre(int genreId) {

        List<Movie> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT title, image_path FROM MOVIE WHERE id_genre=?",
                new String[]{String.valueOf(genreId)}
        );

        if (cursor.moveToFirst()) {
            do {

                String title = cursor.getString(0);
                String imagePath = cursor.getString(1);

                int imageRes = context.getResources()
                        .getIdentifier(imagePath, "drawable", context.getPackageName());

                list.add(new Movie(title, imageRes));

            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    // REGISTER
    public boolean registerUser(String username, String password, String email, String gender) {

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM USER WHERE user_name=?",
                new String[]{username}
        );

        if (cursor.getCount() > 0) {
            cursor.close();
            return false;
        }

        cursor.close();

        db.execSQL(
                "INSERT INTO USER(user_name,password,email,gender) VALUES(?,?,?,?)",
                new Object[]{username, password, email, gender}
        );

        return true;
    }

    // LOGIN
    public boolean loginUser(String username, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM USER WHERE user_name=? AND password=?",
                new String[]{username, password}
        );

        boolean result = cursor.getCount() > 0;

        cursor.close();

        return result;
    }
}