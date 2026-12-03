package ml.univ.moviefinder.model;


import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SearchResponse {
    @SerializedName("Search")
    public List<Movie> results;

    @SerializedName("totalResults")
    public String totalResults;

    @SerializedName("Response")
    public String response;

    @SerializedName("Error")
    public String error;
}