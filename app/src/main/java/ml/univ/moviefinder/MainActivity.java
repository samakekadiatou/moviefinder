package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.databinding.ActivityMainBinding;
import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.viewmodel.MoviesViewModel;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MovieFinder";

    private ActivityMainBinding binding;
    private MovieAdapter adapter;
    private MoviesViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(findViewById(R.id.toolbar));
        Log.d(TAG,"onCreate");

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        adapter = new MovieAdapter(movie ->{
                Intent intent = new Intent(this, DetailActivity.class);
                intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
                intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
                intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());
                startActivity(intent);
            });

        int spanCount = getResources().getInteger(R.integer.span_count);
        binding.rvMovies.setLayoutManager(new GridLayoutManager(this, spanCount));
        binding.rvMovies.setAdapter(adapter);
        viewModel = new ViewModelProvider(this).get(MoviesViewModel.class);
        viewModel.getMovies().observe(this, movies -> {
            adapter.setMovies(movies);
            if (movies == null || movies.isEmpty()) {
                binding.tvMessage.setText("Aucun film trouvé");
            } else {
                binding.tvMessage.setText("");
            }
        });

        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    private void onSearchClicked(){
        String query = binding.etQuery.getText().toString().trim();
        if (query.isEmpty()) {
            binding.tvMessage.setText("Saisissez un titre puis appuyez sur Rechercher");
        }
        viewModel.searchMovies(query);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_favorites) {
            Intent intent = new Intent(this, FavoritesActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}