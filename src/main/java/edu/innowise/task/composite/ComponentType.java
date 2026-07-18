package edu.innowise.task.composite;

public enum ComponentType {

    TEXT("\n"),
    PARAGRAPH(" "),
    SENTENCE(" "),
    LEXEME(""),
    SYMBOL("");

    private final String delimiter;

    ComponentType(String s) {
        this.delimiter = s;
    }

    public String getDelimiter(){
        return delimiter;
    }
}
