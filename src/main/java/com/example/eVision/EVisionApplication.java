package com.example.eVision;

import com.example.eVision.service.FileSimilarityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EVisionApplication implements CommandLineRunner {
    @Autowired
    private FileSimilarityService fileSimilarityService;
	public static void main(String[] args) {
		SpringApplication.run(EVisionApplication.class, args);
	}

    @Override
    public void run(String... args) {
        fileSimilarityService.compareFiles();
    }
}
