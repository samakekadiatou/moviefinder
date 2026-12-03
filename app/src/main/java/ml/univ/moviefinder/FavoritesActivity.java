package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView rvFavorites;
    private TextView tvEmpty;
    private MovieAdapter adapter;
    private FavoritesStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        rvFavorites = findViewById(R.id.rvFavorites);
        tvEmpty = findViewById(R.id.tvEmpty);
        rvFavorites.setLayoutManager(new LinearLayoutManager(this));

        store = new FavoritesStore(this);
        adapter = new MovieAdapter(new MovieAdapter.OnMovieClickListener() {
            @Override
            public void onMovieClick(Movie movie) {
                Intent intent = new Intent(FavoritesActivity.this, DetailActivity.class);
                intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
                intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
                intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());
                startActivity(intent);
            }
        });

        rvFavorites.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        Set<String> favoriteIds = store.getFavorites();
        List<Movie> favoriteMovies = new ArrayList<>();

        for (Movie movie : FakeData.movies()) {
            if (favoriteIds.contains(movie.getImdbId())) {
                favoriteMovies.add(movie);
            }
        }

        adapter.setMovies(favoriteMovies);
        boolean isEmpty = favoriteMovies.isEmpty();
        tvEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvFavorites.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }
}