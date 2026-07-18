package edu.innowise.task.parser.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.composite.impl.TextComposite;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.AbstractTextParser;
import edu.innowise.task.parser.TextParser;

public class SentenceParserImpl extends AbstractTextParser {

    private static final String LEXEME_SPLIT_REGEX = "\\s+";

    public SentenceParserImpl(TextParser nextParser) {
        super(nextParser);
    }

    @Override
    public TextComponent parse(String sentenceText) throws TextParserException {
        TextComponent sentenceComposite = new TextComposite(ComponentType.SENTENCE);
        String[] lexemes = sentenceText.split(LEXEME_SPLIT_REGEX);

        for (String lexeme : lexemes) {
            sentenceComposite.add(parseNext(lexeme));
        }
        return sentenceComposite;
    }
}
