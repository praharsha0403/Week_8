import plugins.api.WordExtractor;
import plugins.api.FrequencyCounter;

import java.io.*;
import java.util.*;
import java.util.Map.Entry;

public class Twenty {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Twenty <input-file>");
            System.exit(1);
        }
        String infile = args[0];

        Properties p = new Properties();
        try {
            FileInputStream fis = new FileInputStream("config.properties");
            p.load(fis);
            fis.close();
        } catch (Exception e) {
            System.err.println("Can't load config.properties: " + e.getMessage());
            System.exit(2);
        }

        String extractorClass = p.getProperty("extractor");
        String counterClass = p.getProperty("counter");

        if (extractorClass == null || counterClass == null) {
            System.err.println("config.properties must contain 'extractor' and 'counter'");
            System.exit(3);
        }

        WordExtractor extractor = null;
        FrequencyCounter counter = null;
        try {
            Class extC = Class.forName(extractorClass);
            Object extObj = extC.getDeclaredConstructor().newInstance();
            extractor = (WordExtractor) extObj;

            Class cntC = Class.forName(counterClass);
            Object cntObj = cntC.getDeclaredConstructor().newInstance();
            counter = (FrequencyCounter) cntObj;
        } catch (ClassCastException cc) {
            System.err.println("Plugin does not implement correct interface: " + cc.getMessage());
            System.exit(4);
        } catch (Exception e) {
            System.err.println("Error loading plugins: " + e.getMessage());
            e.printStackTrace();
            System.exit(5);
        }

        try {
            List<String> words = extractor.extractWords(infile);
            List<Entry<String, Integer>> res = counter.top25(words);
            for (Entry<String, Integer> e : res) {
                System.out.println(e.getKey() + " - " + e.getValue());
            }
        } catch (Exception e) {
            System.err.println("Runtime error: " + e.getMessage());
            e.printStackTrace();
            System.exit(6);
        }
    }
}
