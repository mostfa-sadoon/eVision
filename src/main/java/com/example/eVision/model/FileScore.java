package com.example.eVision.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FileScore {
    private final String fileName;
    private final double score;
}
