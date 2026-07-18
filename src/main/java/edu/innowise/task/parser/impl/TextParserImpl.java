package edu.innowise.task.parser.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.composite.impl.TextComposite;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.AbstractTextParser;
import edu.innowise.task.parser.TextParser;

public class TextParserImpl extends AbstractTextParser {

    private static final String PARAGRAPH_SPLIT_REGEX = "(?m)(^\\s*$\\r?\\n)+|\\n{2,}";

    public TextParserImpl(TextParser nextParser){
        super(nextParser);
    }

    @Override
    public TextComponent parse(String text) throws TextParserException{
        TextComponent textComposite = new TextComposite(ComponentType.TEXT);
        String[] paragraphs = text.split(PARAGRAPH_SPLIT_REGEX);
        for(String paragraph : paragraphs){
            textComposite.add(parseNext(paragraph));
        }
        return textComposite;
    }
}
