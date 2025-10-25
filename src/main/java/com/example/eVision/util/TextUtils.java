package com.example.eVision.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextUtils {
    private static final Pattern WORD_PATTERN  =Pattern.compile("[a-zA-Z]+");
    public static Set<String> extractwords(Path filePath) throws IOException {
        Set<String> words = new HashSet<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath)){
            String line;
            while ((line = reader.readLine()) != null){
                Matcher matcher = WORD_PATTERN.matcher(line);
                while (matcher.find()){
                    words.add(matcher.group().toLowerCase());
                }
            }
        }
        return words;
    }
}
