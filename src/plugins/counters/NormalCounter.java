package plugins.counters;

import plugins.api.FrequencyCounter;

import java.util.*;
import java.util.Map.Entry;

public class NormalCounter implements FrequencyCounter {

    public NormalCounter() {}

    @Override
    public List<Entry<String, Integer>> top25(List<String> words) {
        Hashtable<String, Integer> table = new Hashtable<String, Integer>();
        for (String w : words) {
            if (w == null) continue;
            Integer v = table.get(w);
            if (v == null) table.put(w, 1);
            else table.put(w, v + 1);
        }
        List<Entry<String, Integer>> list = new ArrayList<Entry<String, Integer>>(table.entrySet());
        Collections.sort(list, (a, b) -> {
            int ca = a.getValue(); int cb = b.getValue();
            if (ca != cb) return cb - ca;
            return a.getKey().compareTo(b.getKey());
        });
        return list.subList(0, Math.min(25, list.size()));
    }
}
