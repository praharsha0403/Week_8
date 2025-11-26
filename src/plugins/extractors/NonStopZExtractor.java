package plugins.extractors;

import plugins.api.WordExtractor;

import java.io.*;
import java.util.*;

public class NonStopZExtractor implements WordExtractor {

    private Set<String> stop = new HashSet<String>();

    public NonStopZExtractor() {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("stop_words.txt"));
            String l;
            while ((l = br.readLine()) != null) {
                l = l.trim().toLowerCase();
                if (l.length() > 0) stop.add(l);
            }
        } catch (Exception e) {
            System.err.println("NonStopZExtractor: couldn't load stop_words.txt");
        } finally { try { if (br != null) br.close(); } catch (Exception e) {} }
    }

    @Override
    public List<String> extractWords(String filepath) throws IOException {
        List<String> out = new ArrayList<String>();
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(filepath));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.replaceAll("[^A-Za-z]+", " ");
                String[] parts = line.split("\s+");
                for (String p : parts) {
                    if (p == null) continue;
                    p = p.trim().toLowerCase();
                    if (p.length() == 0) continue;
                    if (p.indexOf('z') >= 0 && !stop.contains(p)) out.add(p);
                }
            }
        } finally { if (br != null) br.close(); }
        return out;
    }
}
