package plugins.api;

import java.io.IOException;
import java.util.List;

public interface WordExtractor {
    List<String> extractWords(String filepath) throws IOException;
}
