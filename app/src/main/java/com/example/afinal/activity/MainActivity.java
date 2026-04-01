package com.example.afinal.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.afinal.DatabaseManager;
import com.example.afinal.adapter.MovieAdapter;
import com.example.afinal.R;
import com.example.afinal.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    DatabaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbManager = new DatabaseManager(this);
        dbManager.getWritableDatabase();


        setupSection(R.id.section_popular, "Funny", dbManager.getMoviesByGenre(1));
        setupSection(R.id.section_trending, "Horror", dbManager.getMoviesByGenre(2));
        setupSection(R.id.section_watch_again, "Love", dbManager.getMoviesByGenre(3));
    }

    private void setupSection(int sectionId, String title, List<Movie> movies) {

        View sectionView = findViewById(sectionId);

        TextView tvTitle = sectionView.findViewById(R.id.tv_section_title);
        RecyclerView recyclerView = sectionView.findViewById(R.id.rv_movies);

        tvTitle.setText(title);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        recyclerView.setAdapter(new MovieAdapter(this, movies));
    }
}