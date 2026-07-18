package edu.innowise.task.parser.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.composite.impl.TextComposite;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.AbstractTextParser;
import edu.innowise.task.parser.TextParser;

public class ParagraphParserImpl extends AbstractTextParser {

    private static final String SENTENCE_SPLIT_REGEX = "(?<=[.!?])\\s+";

    public ParagraphParserImpl(TextParser nextParser){
        super(nextParser);
    }

    @Override
    public TextComponent parse(String paragraphText) throws TextParserException {
        TextComponent paragraphComposite = new TextComposite(ComponentType.PARAGRAPH);
        String[] sentences = paragraphText.split(SENTENCE_SPLIT_REGEX);
        for(String sentence : sentences){
            paragraphComposite.add(parseNext(sentence));
        }
        return paragraphComposite;
    }
}
