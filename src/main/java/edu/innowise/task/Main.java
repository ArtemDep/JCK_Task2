package edu.innowise.task;

import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.exception.TextParserException;
import edu.innowise.task.parser.TextParser;
import edu.innowise.task.parser.impl.LexemeParserImpl;
import edu.innowise.task.parser.impl.ParagraphParserImpl;
import edu.innowise.task.parser.impl.SentenceParserImpl;
import edu.innowise.task.parser.impl.TextParserImpl;
import edu.innowise.task.reader.TextFileReader;
import edu.innowise.task.reader.impl.TextFileReaderImpl;
import edu.innowise.task.service.TextService;
import edu.innowise.task.service.impl.TextServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Application started");

        String filePath = "src/main/resources/text.txt";

        TextFileReader fileReader = new TextFileReaderImpl();

        TextParser lexemeParser = new LexemeParserImpl();
        TextParser sentenceParser = new SentenceParserImpl(lexemeParser);
        TextParser paragraphParser = new ParagraphParserImpl(sentenceParser);
        TextParser textParser = new TextParserImpl(paragraphParser);

        TextService textService = new TextServiceImpl();

        try {
            String rawText = fileReader.readFile(filePath);

            TextComponent root = textParser.parse(rawText);
            logger.info("Text successfully parsed into composite structure");

            int totalChars = textService.countTotalCharacters(root);
            int totalLetters = textService.countTotalLetters(root);
            logger.info("Total characters in text (including spaces): {}", totalChars);
            logger.info("Total letters in text: {}", totalLetters);

            int maxSentences = textService.findMaxSentencesWithDuplicateWords(root);
            logger.info("Task 1 - Max sentences with duplicate words: {}", maxSentences);

            char targetChar = 'a';
            List<TextComponent> sortedSentences = textService.sortSentencesByCharCount(root, targetChar);
            logger.info("Task 2 - Sentences sorted by char '{}' count:", targetChar);
            for (TextComponent sentence : sortedSentences) {
                System.out.println(sentence.toString());
            }

            logger.info("Task 3 - Swapping first and last lexemes...");
            textService.swapFirstAndLastLexemes(root);

            logger.info("Resulting text after modification:");
            System.out.println(root.toString());

        } catch (IOException e) {
            logger.error("Failed to read text file from path: {}", filePath, e);
        } catch (TextParserException e) {
            logger.error("Failed to parse text structure", e);
        } catch (Exception e) {
            logger.error("Unexpected error occurred", e);
        }

        logger.info("Application finished");
    }
}