package org.example;

// Simple custom exception
public class CensusAnalyzerException extends Exception {

    public CensusAnalyzerException(String message) {
        super(message);
    }
}
