package edu.innowise.task.parser;

import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.exception.TextParserException;

public interface TextParser {
    TextComponent parse(String text) throws TextParserException;
}
