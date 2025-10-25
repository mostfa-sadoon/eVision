package com.example.eVision.service;

import com.example.eVision.model.FileScore;
import com.example.eVision.util.TextUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FileSimilarityService {

   @Value("${file.a.path}")
   private  String filePath;

   @Value("${file.pool.dir}")
   private String poolDirPath;

   public  void compareFiles(){
       try {
           Set<String> fileAWords = TextUtils.extractwords(Paths.get(filePath));
           List<Path> poolfiles = Files.list(Paths.get(poolDirPath))
                   .filter(Files::isRegularFile)
                   .collect(Collectors.toList());
           List<FileScore> results  = new ArrayList<>();
           for (Path path : poolfiles){
               Set<String> poolwords = TextUtils.extractwords(path);
               double score = calculateSimilarity(fileAWords,poolwords);
               results.add(new FileScore(path.getFileName().toString(), score));

               results.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));

               System.out.println("=== Similarity Scores ===");
               results.forEach(r ->
                       System.out.printf("%-30s -> %.2f%%%n", r.getFileName(), r.getScore())
               );

               System.out.println("\nMost similar file: " + results.get(0).getFileName());
           }
       }catch (IOException e){
           System.err.println("error reading file :" + e.getMessage());
       }
   }

    private double calculateSimilarity(Set<String> a, Set<String> b) {
        Set<String> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        Set<String> union = new HashSet<>(a);
        union.addAll(b);

        if (union.isEmpty()) return 0.0;
        return (double) intersection.size() / union.size() * 100.0;
    }
}
