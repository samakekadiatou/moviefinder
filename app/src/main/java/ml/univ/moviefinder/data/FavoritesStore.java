package ml.univ.moviefinder.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoritesStore {

    private static final String PREFS = "moviefinder_prefs";
    private static final String KEY = "favorites";
    private final SharedPreferences prefs;

    public FavoritesStore(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public Set<String> getFavorites() {
        Set<String> saved = prefs.getStringSet(KEY, null);
        return saved == null ? new HashSet<>() : new HashSet<>(saved);
    }

    public boolean isFavorite(String imdbId) {
        return getFavorites().contains(imdbId);
    }

    public void addFavorite(String imdbId) {
        Set<String> updated = getFavorites();
        updated.add(imdbId);
        prefs.edit().putStringSet(KEY, updated).apply();
    }

    public void removeFavorite(String imdbId) {
        Set<String> updated = getFavorites();
        updated.remove(imdbId);
        prefs.edit().putStringSet(KEY, updated).apply();
    }
}