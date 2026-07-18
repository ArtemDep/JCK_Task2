package edu.innowise.task.parser;

import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.exception.TextParserException;

public abstract class AbstractTextParser implements TextParser{

    protected final TextParser nextParser;

    protected AbstractTextParser(TextParser nextParser){
        this.nextParser = nextParser;
    }

    protected TextComponent parseNext(String text) throws TextParserException{
        return nextParser.parse(text);
    }
}
