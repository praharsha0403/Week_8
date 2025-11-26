# Week8 — Full Detailed README

## Project Overview

This project demonstrates a plugin-based architecture (Style #20) in Java.  
The goal is to build a program (`Twenty.java`) that loads code dynamically at runtime using configuration files, without recompiling the main program.

The main program performs:
1. Reads plugins from `config.properties`
2. Dynamically loads:
   - WordExtractor plugin  
   - FrequencyCounter plugin
3. Extracts words
4. Counts frequencies
5. Prints top 25

Two extractors and two counters are included.

## Folder Structure
Week8/
 ├── README
 ├── config.properties
 ├── Twenty.java
 ├── stop_words.txt
 ├── pride-and-prejudice.txt
 └── src/
      └── plugins/
          ├── api/
          │    ├── WordExtractor.java
          │    └── FrequencyCounter.java
          ├── extractors/
          │    ├── NormalExtractor.java
          │    └── NonStopZExtractor.java
          └── counters/
               ├── NormalCounter.java
               └── LetterCounter.java

## Compilation (macOS/Linux)
cd Week8
rm -rf out
mkdir -p out
javac -d out src/plugins/api/*.java src/plugins/extractors/*.java src/plugins/counters/*.java
javac -cp out -d out Twenty.java
## Run
java -cp out Twenty pride-and-prejudice.txt

## config.properties examples
extractor=plugins.extractors.NormalExtractor
counter=plugins.counters.NormalCounter

Or:
extractor=plugins.extractors.NonStopZExtractor
counter=plugins.counters.LetterCounter

## Troubleshooting
- "package plugins.api does not exist": compile plugins before Twenty.java
- "permission denied": you tried to run a .java file instead of using javac
- Ensure correct folder structure
