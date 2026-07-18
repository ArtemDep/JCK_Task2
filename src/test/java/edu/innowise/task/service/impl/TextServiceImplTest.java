package edu.innowise.task.service.impl;

import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.parser.TextParser;
import edu.innowise.task.parser.impl.LexemeParserImpl;
import edu.innowise.task.parser.impl.ParagraphParserImpl;
import edu.innowise.task.parser.impl.SentenceParserImpl;
import edu.innowise.task.parser.impl.TextParserImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextServiceImplTest {

    private TextServiceImpl textService;
    private TextParser concreteTextParser;

    @BeforeEach
    void setUp() {
        textService = new TextServiceImpl();

        TextParser lexemeParser = new LexemeParserImpl();
        TextParser sentenceParser = new SentenceParserImpl(lexemeParser);
        TextParser paragraphParser = new ParagraphParserImpl(sentenceParser);
        concreteTextParser = new TextParserImpl(paragraphParser);
    }

    @Test
    void findMaxSentencesWithDuplicateWords_ShouldReturnCorrectCount() throws Exception {
        String testText = "Home sweet home. Java is sweet. Java is language.";
        TextComponent root = concreteTextParser.parse(testText);

        int result = textService.findMaxSentencesWithDuplicateWords(root);

        assertEquals(2, result);
    }

    @Test
    void sortSentencesByCharCount_ShouldSortAscending() throws Exception {
        String testText = "Apple banana. Bye. Classic act.";
        TextComponent root = concreteTextParser.parse(testText);

        List<TextComponent> sorted = textService.sortSentencesByCharCount(root, 'a');

        assertEquals(3, sorted.size());
        assertTrue(sorted.get(0).toString().contains("Bye"));
        assertTrue(sorted.get(1).toString().contains("Classic"));
        assertTrue(sorted.get(2).toString().contains("Apple"));
    }

    @Test
    void swapFirstAndLastLexemes_ShouldSwapCorrectly() throws Exception {
        String testText = "First middle last.";
        TextComponent root = concreteTextParser.parse(testText);

        textService.swapFirstAndLastLexemes(root);

        String resultText = root.toString().trim();
        assertTrue(resultText.startsWith("last."));
        assertTrue(resultText.endsWith("First"));
    }

    @Test
    void swapFirstAndLastLexemes_ShouldNotSwap_WhenSingleLexeme() throws Exception {
        String testText = "Single.";
        TextComponent root = concreteTextParser.parse(testText);

        textService.swapFirstAndLastLexemes(root);

        assertEquals("Single.", root.toString().trim());
    }
}