package ml.univ.moviefinder.util;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MovieFormatterTest {

    @Test
    public void valueOrDefault_returnsNA_whenNull() {
        assertEquals("N/A", MovieFormatter.valueOrDefault(null));
    }

    @Test
    public void valueOrDefault_returnsNA_whenEmptyOrBlank() {
        assertEquals("N/A", MovieFormatter.valueOrDefault(""));
        assertEquals("N/A", MovieFormatter.valueOrDefault("   "));
    }

    @Test
    public void valueOrDefault_returnsTrimmedValue_whenValid() {
        assertEquals("Action", MovieFormatter.valueOrDefault("Action"));
        assertEquals("148 min", MovieFormatter.valueOrDefault("  148 min  "));
    }
}
