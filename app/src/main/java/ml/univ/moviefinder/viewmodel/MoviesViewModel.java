package ml.univ.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;

public class MoviesViewModel extends ViewModel {

    private final MutableLiveData<List<Movie>> moviesLiveData = new MutableLiveData<>();

    public MoviesViewModel() {
        moviesLiveData.setValue(FakeData.movies());
    }

    public LiveData<List<Movie>> getMovies() {
        return moviesLiveData;
    }

    public void searchMovies(String query) {
        List<Movie> allMovies = FakeData.movies();
        if (query == null || query.trim().isEmpty()) {
            moviesLiveData.setValue(allMovies);
            return;
        }

        String lowerQuery = query.trim().toLowerCase(Locale.ROOT);
        List<Movie> filtered = new ArrayList<>();
        for (Movie movie : allMovies) {
            if (movie.getTitle() != null
                    && movie.getTitle().toLowerCase(Locale.ROOT).contains(lowerQuery)) {
                filtered.add(movie);
            }
        }
        moviesLiveData.setValue(filtered);
    }
}
