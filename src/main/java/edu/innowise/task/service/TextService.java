package edu.innowise.task.service;

import edu.innowise.task.composite.TextComponent;

import java.util.List;

public interface TextService {

    public int findMaxSentencesWithDuplicateWords(TextComponent root);
    public List<TextComponent> sortSentencesByCharCount(TextComponent root, char targetChar);
    public void swapFirstAndLastLexemes(TextComponent root);
    int countTotalCharacters(TextComponent root);
    int countTotalLetters(TextComponent root);
}
