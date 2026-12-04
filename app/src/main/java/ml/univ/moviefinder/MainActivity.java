package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.databinding.ActivityMainBinding;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.viewmodel.MoviesViewModel;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MovieFinder";
    private static final String OMDB_API_KEY = BuildConfig.OMDB_API_KEY;

    private ActivityMainBinding binding;
    private MovieAdapter adapter;
    private MoviesViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        Log.d(TAG, "onCreate");

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        adapter = new MovieAdapter(movie -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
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

        // Exemple d'appel direct par identifiant IMDb si nécessaire
        chargerFilmOmdb("tt3896198");
    }

    private void chargerFilmOmdb(String imdbId) {
        new Thread(() -> {
            HttpURLConnection connection = null;
            BufferedReader reader = null;
            try {
                String encodedId = URLEncoder.encode(imdbId, StandardCharsets.UTF_8.name());
                String urlString = "https://www.omdbapi.com/?i=" + encodedId + "&apikey=" + OMDB_API_KEY;
                URL url = new URL(urlString);

                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);

                int statusCode = connection.getResponseCode();
                InputStream stream = (statusCode >= 200 && statusCode < 300)
                        ? connection.getInputStream()
                        : connection.getErrorStream();

                if (stream == null) {
                    throw new IOException("Flux de réponse vide (HTTP " + statusCode + ")");
                }

                reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
                StringBuilder responseBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    responseBuilder.append(line);
                }

                JSONObject jsonObject = new JSONObject(responseBuilder.toString());
                if ("True".equals(jsonObject.optString("Response", "False"))) {
                    String titre = jsonObject.optString("Title", "");
                    String annee = jsonObject.optString("Year", "");
                    Log.d(TAG, "OMDb : " + titre + " (" + annee + ")");

                    runOnUiThread(() -> Toast.makeText(
                            MainActivity.this,
                            titre + " (" + annee + ")",
                            Toast.LENGTH_SHORT
                    ).show());
                } else {
                    String erreur = jsonObject.optString("Error", "Erreur inconnue");
                    Log.e(TAG, "OMDb erreur : " + erreur);
                    runOnUiThread(() -> Toast.makeText(
                            MainActivity.this,
                            "OMDb : " + erreur,
                            Toast.LENGTH_SHORT
                    ).show());
                }
            } catch (Exception e) {
                Log.e(TAG, "Erreur appel OMDb", e);
                runOnUiThread(() -> Toast.makeText(
                        MainActivity.this,
                        "Erreur réseau OMDb",
                        Toast.LENGTH_SHORT
                ).show());
            } finally {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException ignored) {
                    }
                }
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }).start();
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();
        if (query.isEmpty()) {
            adapter.setMovies(new java.util.ArrayList<>());
            binding.tvMessage.setText("Saisissez un titre puis appuyez sur Rechercher");
            binding.tvMessage.setVisibility(View.VISIBLE);
            return;
        }
        viewModel.searchMovies(query);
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

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_favorites) {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}