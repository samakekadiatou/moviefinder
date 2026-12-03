package ml.univ.moviefinder.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

@Entity(tableName = "favorites")
public class Movie {

    @PrimaryKey
    @NonNull
    @SerializedName("imdbID")
    private String imdbId = "";

    @SerializedName("Title")
    private String title;

    @SerializedName("Year")
    private String year;

    @SerializedName("Poster")
    private String poster;

    @SerializedName("Plot")
    private String plot;

    @SerializedName("Genre")
    private String genre;

    @SerializedName("Runtime")
    private String runtime;

    @SerializedName("imdbRating")
    private String imdbRating;

    // Constructeur vide requis par Room et Gson
    public Movie() {
    }

    @Ignore
    public Movie(@NonNull String imdbId, String title, String year, String poster,
                 String plot, String genre, String runtime, String imdbRating) {
        this.imdbId = imdbId;
        this.title = title;
        this.year = year;
        this.poster = poster;
        this.plot = plot;
        this.genre = genre;
        this.runtime = runtime;
        this.imdbRating = imdbRating;
    }

    @NonNull
    public String getImdbId() {
        return imdbId;
    }

    public void setImdbId(@NonNull String imdbId) {
        this.imdbId = imdbId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getPlot() {
        return plot;
    }

    public void setPlot(String plot) {
        this.plot = plot;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getRuntime() {
        return runtime;
    }

    public void setRuntime(String runtime) {
        this.runtime = runtime;
    }

    public String getImdbRating() {
        return imdbRating;
    }

    public void setImdbRating(String imdbRating) {
        this.imdbRating = imdbRating;
    }
}