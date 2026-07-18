package edu.innowise.task.reader.impl;

import edu.innowise.task.reader.TextFileReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TextFileReaderImpl implements TextFileReader {
    public String readFile(String filePath) throws IOException {
        return Files.readString(Paths.get(filePath));
    }
}
