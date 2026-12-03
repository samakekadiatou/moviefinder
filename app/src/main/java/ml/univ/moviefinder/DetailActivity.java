package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ml.univ.moviefinder.data.FavoritesStore;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        String imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String year = getIntent().getStringExtra(EXTRA_YEAR);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvYear = findViewById(R.id.tvDetailYear);
        Button btnFavorite = findViewById(R.id.btnFavorite);

        if (tvTitle != null && title != null) {
            tvTitle.setText(title);
        }
        if (tvYear != null && year != null) {
            tvYear.setText(year);
        }

        FavoritesStore store = new FavoritesStore(this);
        if (imdbId != null && btnFavorite != null) {
            updateFavoriteButton(btnFavorite, store.isFavorite(imdbId));

            btnFavorite.setOnClickListener(v -> {
                if (store.isFavorite(imdbId)) {
                    store.removeFavorite(imdbId);
                } else {
                    store.addFavorite(imdbId);
                }
                updateFavoriteButton(btnFavorite, store.isFavorite(imdbId));
            });
        } else if (btnFavorite != null) {
            btnFavorite.setEnabled(false);
        }
        Button btnShare = findViewById(R.id.btnShare);
        if (btnShare != null) {
            btnShare.setOnClickListener(v -> {
                String movieTitle = (title != null) ? title : "";
                Intent share = new Intent(Intent.ACTION_SEND);
                share.setType("text/plain");
                share.putExtra(Intent.EXTRA_TEXT, "Je te conseille : " + movieTitle);
                startActivity(Intent.createChooser(share, getString(R.string.btn_share)));
            });
    }

    }
    private void updateFavoriteButton(Button button, boolean isFavorite) {
        button.setText(isFavorite ? "Retirer des favoris" : "Ajouter aux favoris");
    }
}
