package edu.innowise.task.parser.impl;

import edu.innowise.task.composite.CharacterLeaf;
import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.composite.impl.TextComposite;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.TextParser;

public class LexemeParserImpl implements TextParser {

    @Override
    public TextComponent parse(String lexemeText) throws TextParserException {

        TextComponent lexemeComposite = new TextComposite(ComponentType.LEXEME);
        char[] chars = lexemeText.toCharArray();

        for (char c : chars) {
            lexemeComposite.add(new CharacterLeaf(c));
        }
        return lexemeComposite;
    }
}
