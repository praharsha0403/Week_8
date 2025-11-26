package plugins.api;

import java.util.List;
import java.util.Map;

public interface FrequencyCounter {
    List<Map.Entry<String, Integer>> top25(List<String> words);
}
