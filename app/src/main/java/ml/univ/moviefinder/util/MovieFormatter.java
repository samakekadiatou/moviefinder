package ml.univ.moviefinder.util;

public final class MovieFormatter {

    private MovieFormatter() {
    }

    public static String valueOrDefault(String value) {
        if (value == null) {
            return "N/A";
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? "N/A" : trimmed;
    }
}