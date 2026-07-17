package com.test.sentuhtestapp2.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.test.sentuhtestapp2.R;
import com.test.sentuhtestapp2.adapter.JokeAdapter;
import com.test.sentuhtestapp2.viewmodel.JokeViewModel;

public class MainActivity extends AppCompatActivity {

        private SearchView searchView;
        private MaterialButton btnSearch;
        private RecyclerView recyclerView;
        private ProgressBar progressBar;
        private ChipGroup chipGroup;
        private JokeAdapter adapter;
        private JokeViewModel viewModel;

        private final String[] suggestions = {

                "animal",
                "career",
                "celebrity",
                "dev",
                "explicit",
                "fashion",
                "food",
                "history",
                "money",
                "movie",
                "music",
                "political",
                "religion",
                "science",
                "sport",
                "travel"

        };

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            Toolbar toolbar=findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);

            searchView=findViewById(R.id.searchView);
            btnSearch=findViewById(R.id.btnSearch);
            recyclerView=findViewById(R.id.recyclerView);
            progressBar=findViewById(R.id.progressBar);
            chipGroup=findViewById(R.id.chipGroup);

            recyclerView.setLayoutManager(
                    new LinearLayoutManager(this));

            adapter=new JokeAdapter(this);

            recyclerView.setAdapter(adapter);

            viewModel=new ViewModelProvider(this)
                    .get(JokeViewModel.class);

            createSuggestion();

            btnSearch.setOnClickListener(v -> {

                String query=searchView.getQuery().toString();

                if(query.isEmpty())
                    return;

                searchData(query);

            });

        }

        private void searchData(String query){

            progressBar.setVisibility(View.VISIBLE);

            viewModel.search(query)
                    .observe(this,jokes -> {

                        progressBar.setVisibility(View.GONE);

                        adapter.setData(jokes);

                    });

        }

        private void createSuggestion(){

            for(String item:suggestions){

                Chip chip=new Chip(this);

                chip.setText(item);

                chip.setClickable(true);

                chip.setCheckable(false);

                chip.setOnClickListener(v -> {

                    searchView.setQuery(item,false);

                    searchData(item);

                });

                chipGroup.addView(chip);

            }

        }

    }