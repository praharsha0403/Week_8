package plugins.counters;

import plugins.api.FrequencyCounter;

import java.util.*;
import java.util.Map.Entry;

public class LetterCounter implements FrequencyCounter {

    public LetterCounter() {}

    @Override
    public List<Entry<String, Integer>> top25(List<String> words) {
        Map<String, Integer> buckets = new Hashtable<String, Integer>();
        for (String w : words) {
            if (w == null || w.length()==0) continue;
            char c = w.charAt(0);
            String key;
            if (c>='a'&&c<='z') key = ""+c;
            else if (c>='A'&&c<='Z') key = ""+Character.toLowerCase(c);
            else key = "#";
            buckets.put(key, buckets.getOrDefault(key,0)+1);
        }
        List<Entry<String,Integer>> list = new ArrayList<Entry<String,Integer>>(buckets.entrySet());
        Collections.sort(list, (a,b)->{
            int ca=a.getValue(), cb=b.getValue();
            if(ca!=cb)return cb-ca;
            return a.getKey().compareTo(b.getKey());
        });
        return list.subList(0, Math.min(25, list.size()));
    }
}
