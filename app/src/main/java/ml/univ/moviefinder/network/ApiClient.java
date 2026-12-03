package ml.univ.moviefinder.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static final String BASE_URL = "https://www.omdbapi.com/";
    private static Retrofit retrofit;
    private static OmdbApiService service;

    public static OmdbApiService get() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        if (service == null) {
            service = retrofit.create(OmdbApiService.class);
        }
        return service;
    }
}