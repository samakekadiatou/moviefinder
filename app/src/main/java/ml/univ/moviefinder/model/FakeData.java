package ml.univ.moviefinder.model;

import java.util.ArrayList;
import java.util.List;

public final class FakeData {

    private FakeData() {
    }

    public static List<Movie> movies() {
        List<Movie> list = new ArrayList<>();
        list.add(new Movie("tt1375666", "Inception", "2010", null,
                "A thief who steals corporate secrets through dream-sharing technology.",
                "Action, Sci-Fi", "148 min", "8.8"));
        list.add(new Movie("tt0468569", "The Dark Knight", "2008", null,
                "Batman faces the Joker in Gotham City.",
                "Action, Crime, Drama", "152 min", "9.0"));
        list.add(new Movie("tt0816692", "Interstellar", "2014", null,
                "A team of explorers travels through a wormhole in space.",
                "Adventure, Drama, Sci-Fi", "169 min", "8.7"));
        list.add(new Movie("tt0133093", "The Matrix", "1999", null,
                "A computer hacker learns the truth about his reality.",
                "Action, Sci-Fi", "136 min", "8.7"));
        list.add(new Movie("tt0110912", "Pulp Fiction", "1994", null,
                "Intertwined stories of crime in Los Angeles.",
                "Crime, Drama", "154 min", "8.9"));
        list.add(new Movie("tt0109830", "Forrest Gump", "1994", null,
                "The life journey of a kind man with a low IQ through key historical events.",
                "Drama, Romance", "142 min", "8.8"));
        list.add(new Movie("tt0137523", "Fight Club", "1999", null,
                "An insomniac office worker forms an underground fight club.",
                "Drama", "139 min", "8.8"));
        list.add(new Movie("tt0068646", "The Godfather", "1972", null,
                "The aging patriarch of an organized crime dynasty transfers control to his son.",
                "Crime, Drama", "175 min", "9.2"));
        list.add(new Movie("tt0172495", "Gladiator", "2000", null,
                "A former Roman general sets out to exact vengeance against a corrupt emperor.",
                "Action, Adventure, Drama", "155 min", "8.5"));
        list.add(new Movie("tt0120338", "Titanic", "1997", null,
                "A romance unfolds aboard the ill-fated R.M.S. Titanic.",
                "Drama, Romance", "194 min", "7.9"));
        return list;
    }
}