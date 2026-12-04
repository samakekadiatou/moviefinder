package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import ml.univ.moviefinder.util.MovieFormatter;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    private static final String OMDB_API_KEY = "983e3176";

    private TextView tvDetailTitle;
    private TextView tvDetailYear;
    private TextView tvDetailDescription;
    private ImageView ivDetailPoster;
    private Button btnFavorite;
    private Button btnShare;

    private String currentImdbId;
    private String currentTitle = "N/A";
    private String currentYear = "N/A";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailYear = findViewById(R.id.tvDetailYear);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        ivDetailPoster = findViewById(R.id.ivDetailPoster);
        btnFavorite = findViewById(R.id.btnFavorite);
        btnShare = findViewById(R.id.btnShare);

        currentImdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        String extraTitle = getIntent().getStringExtra(EXTRA_TITLE);
        String extraYear = getIntent().getStringExtra(EXTRA_YEAR);

        currentTitle = MovieFormatter.valueOrDefault(extraTitle);
        currentYear = MovieFormatter.valueOrDefault(extraYear);

        if (tvDetailTitle != null) {
            tvDetailTitle.setText(currentTitle);
        }
        if (tvDetailYear != null) {
            tvDetailYear.setText(currentYear);
        }
        if (tvDetailDescription != null && !"N/A".equals(currentTitle)) {
            tvDetailDescription.setText("Chargement des détails pour " + currentTitle + "...");
        }

        if (btnFavorite != null) {
            btnFavorite.setOnClickListener(v -> Toast.makeText(
                    DetailActivity.this,
                    "Favoris : " + currentTitle,
                    Toast.LENGTH_SHORT
            ).show());
        }

        if (btnShare != null) {
            btnShare.setOnClickListener(v -> {
                String shareText = currentTitle + " (" + currentYear + ")";
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
                startActivity(Intent.createChooser(shareIntent, "Partager via"));
            });
        }

        if (currentImdbId != null && !currentImdbId.trim().isEmpty()) {
            chargerDetails("i=" + URLEncoderSafe(currentImdbId.trim()));
        } else if (extraTitle != null && !extraTitle.trim().isEmpty()) {
            String query = "t=" + URLEncoderSafe(extraTitle.trim());
            if (extraYear != null && !extraYear.trim().isEmpty() && !"N/A".equalsIgnoreCase(extraYear.trim())) {
                query += "&y=" + URLEncoderSafe(extraYear.trim());
            }
            chargerDetails(query);
        } else if (tvDetailDescription != null) {
            tvDetailDescription.setText(MovieFormatter.valueOrDefault(null));
        }
    }

    private String URLEncoderSafe(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (Exception e) {
            return value;
        }
    }

    private void chargerDetails(String queryParam) {
        new Thread(() -> {
            HttpURLConnection connection = null;
            try {
                String urlString = "https://www.omdbapi.com/?apikey=" + OMDB_API_KEY
                        + "&" + queryParam + "&plot=full";
                URL url = new URL(urlString);
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );
                StringBuilder responseBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    responseBuilder.append(line);
                }
                reader.close();

                JSONObject json = new JSONObject(responseBuilder.toString());
                if (!"True".equalsIgnoreCase(json.optString("Response", "False"))) {
                    afficherMessageFallback(json.optString("Error", null));
                    return;
                }

                String apiTitle = json.optString("Title", null);
                String apiYear = json.optString("Year", null);
                String plot = json.optString("Plot", null);
                String genre = json.optString("Genre", null);
                String runtime = json.optString("Runtime", null);
                String rating = json.optString("imdbRating", null);

                StringBuilder detailsText = new StringBuilder();
                detailsText.append(MovieFormatter.valueOrDefault(plot));

                String safeGenre = MovieFormatter.valueOrDefault(genre);
                if (!"N/A".equals(safeGenre)) {
                    detailsText.append("\n\nGenre : ").append(safeGenre);
                }

                String safeRuntime = MovieFormatter.valueOrDefault(runtime);
                if (!"N/A".equals(safeRuntime)) {
                    detailsText.append("\nDurée : ").append(safeRuntime);
                }

                String safeRating = MovieFormatter.valueOrDefault(rating);
                if (!"N/A".equals(safeRating)) {
                    detailsText.append("\nNote IMDb : ").append(safeRating);
                }

                final String finalDescription = detailsText.toString();
                final String safeTitle = MovieFormatter.valueOrDefault(apiTitle);
                final String safeYear = MovieFormatter.valueOrDefault(apiYear);

                runOnUiThread(() -> {
                    currentTitle = safeTitle;
                    currentYear = safeYear;

                    if (tvDetailTitle != null) {
                        tvDetailTitle.setText(safeTitle);
                    }
                    if (tvDetailYear != null) {
                        tvDetailYear.setText(safeYear);
                    }
                    if (tvDetailDescription != null) {
                        tvDetailDescription.setText(finalDescription);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                afficherMessageFallback(null);
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }).start();
    }

    private void afficherMessageFallback(String apiError) {
        runOnUiThread(() -> {
            if (tvDetailDescription != null) {
                String fallback = MovieFormatter.valueOrDefault(apiError);
                tvDetailDescription.setText("N/A".equals(fallback) ? MovieFormatter.valueOrDefault(null) : fallback);
            }
        });
    }
}