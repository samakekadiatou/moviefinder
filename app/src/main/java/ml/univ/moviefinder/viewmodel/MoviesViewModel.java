package ml.univ.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.data.MoviesRepository;
import ml.univ.moviefinder.model.Movie;

public class MoviesViewModel extends ViewModel {

    private final MutableLiveData<List<Movie>> moviesLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MoviesRepository repository = new MoviesRepository();

    public MoviesViewModel() {
        moviesLiveData.setValue(new ArrayList<>());
    }

    public LiveData<List<Movie>> getMovies() {
        return moviesLiveData;
    }

    public void searchMovies(String query) {
        if (query == null || query.trim().isEmpty()) {
            moviesLiveData.setValue(new ArrayList<>());
            return;
        }

        moviesLiveData.setValue(new ArrayList<>());

        repository.search(query.trim(), new MoviesRepository.ResultCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> movies) {
                if (movies == null) {
                    moviesLiveData.setValue(new ArrayList<>());
                } else {
                    moviesLiveData.setValue(movies);
                }
            }

            @Override
            public void onError(String message) {
                moviesLiveData.setValue(new ArrayList<>());
            }
        });
    }
}
