package edu.innowise.task.reader;

import java.io.IOException;

public interface TextFileReader {

    String readFile(String filePath) throws IOException;
}
