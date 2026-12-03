package ml.univ.moviefinder.network;

import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.model.SearchResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface OmdbApiService {

    // Recherche de films par mot-clé (ex: ?apikey=TA_CLE&s=Inception&page=1)
    @GET(".")
    Call<SearchResponse> searchMovies(
            @Query("apikey") String apiKey,
            @Query("s") String query,
            @Query("page") int page
    );

    // Détails complets d'un film par son ID IMDb (ex: ?apikey=TA_CLE&i=tt1375666&plot=full)
    @GET(".")
    Call<Movie> getMovieDetails(
            @Query("apikey") String apiKey,
            @Query("i") String imdbId,
            @Query("plot") String plot
    );
}