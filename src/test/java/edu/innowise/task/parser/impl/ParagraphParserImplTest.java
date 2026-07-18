package edu.innowise.task.parser.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.TextParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ParagraphParserImplTest {

    private ParagraphParserImpl paragraphParser;
    private TextParser mockNextParser;

    @BeforeEach
    void setUp() {
        mockNextParser = mock(TextParser.class);
        paragraphParser = new ParagraphParserImpl(mockNextParser);
    }

    @Test
    void parse_ShouldSplitIntoCorrectNumberOfSentences() throws TextParserException {
        String paragraphText = "First sentence. Second sentence! Third sentence?";
        TextComponent mockComponent = mock(TextComponent.class);

        when(mockNextParser.parse(anyString())).thenReturn(mockComponent);

        TextComponent result = paragraphParser.parse(paragraphText);

        assertNotNull(result);
        assertEquals(ComponentType.PARAGRAPH, result.getType());
        verify(mockNextParser, times(3)).parse(anyString());
    }

    @Test
    void parse_ShouldIgnoreEmptySentences_WhenMultipleSpacesExist() throws TextParserException {
        String paragraphText = "Sentence one.    Sentence two.";
        TextComponent mockComponent = mock(TextComponent.class);

        when(mockNextParser.parse(anyString())).thenReturn(mockComponent);

        TextComponent result = paragraphParser.parse(paragraphText);
        assertNotNull(result);

        verify(mockNextParser, times(2)).parse(anyString());
    }
}