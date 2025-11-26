package plugins.extractors;

import plugins.api.WordExtractor;

import java.io.*;
import java.util.*;

public class NormalExtractor implements WordExtractor {

    public NormalExtractor() {}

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
                for (int i = 0; i < parts.length; i++) {
                    String w = parts[i].trim();
                    if (w.length() > 0) out.add(w.toLowerCase());
                }
            }
        } finally { if (br != null) br.close(); }
        return out;
    }
}
