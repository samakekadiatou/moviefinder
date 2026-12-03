package ml.univ.moviefinder.data;

import androidx.annotation.NonNull;

import java.util.List;

import ml.univ.moviefinder.BuildConfig;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.model.SearchResponse;
import ml.univ.moviefinder.network.ApiClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MoviesRepository {

    public interface ResultCallback<T> {
        void onSuccess(T data);
        void onError(String message);
    }

    public void search(String query, ResultCallback<List<Movie>> cb) {
        ApiClient.get().searchMovies(BuildConfig.OMDB_API_KEY, query)
                .enqueue(new Callback<SearchResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<SearchResponse> call,
                                           @NonNull Response<SearchResponse> response) {
                        if (response.code() == 401) {
                            cb.onError("Clé API invalide ou non activée");
                            return;
                        }
                        SearchResponse body = response.body();
                        if (!response.isSuccessful() || body == null) {
                            cb.onError("Erreur serveur (" + response.code() + ")");
                        } else if ("True".equals(body.response) && body.results != null) {
                            cb.onSuccess(body.results);
                        } else {
                            cb.onError(body.error != null ? body.error : "Réponse inattendue");
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<SearchResponse> call, @NonNull Throwable t) {
                        cb.onError("Connexion impossible. Vérifiez votre réseau.");
                    }
                });
    }
}