package edu.innowise.task.service.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;
import edu.innowise.task.service.TextService;

import java.util.*;

public class TextServiceImpl implements TextService {

    @Override
    public int findMaxSentencesWithDuplicateWords(TextComponent root) {
        List<TextComponent> sentences = collectSentences(root);
        int maxCount = 0;

        Set<String> allWords = new HashSet<>();
        for (TextComponent sentence : sentences) {
            allWords.addAll(extractWords(sentence));
        }

        for (String word : allWords) {
            int currentWordSentenceCount = 0;
            for (TextComponent sentence : sentences) {
                List<String> sentenceWords = extractWords(sentence);
                if (sentenceWords.contains(word)) {
                    currentWordSentenceCount++;
                }
            }
            if (currentWordSentenceCount > maxCount) {
                maxCount = currentWordSentenceCount;
            }
        }

        return maxCount;
    }

    @Override
    public List<TextComponent> sortSentencesByCharCount(TextComponent root, char targetChar) {
        List<TextComponent> sentences = new ArrayList<>(collectSentences(root));
        char lowerTarget = Character.toLowerCase(targetChar);

        sentences.sort((s1, s2) -> {
            long count1 = countCharInComponent(s1, lowerTarget);
            long count2 = countCharInComponent(s2, lowerTarget);
            return Long.compare(count1, count2);
        });

        return sentences;
    }

    @Override
    public void swapFirstAndLastLexemes(TextComponent root) {
        List<TextComponent> sentences = collectSentences(root);

        for (TextComponent sentence : sentences) {
            List<TextComponent> children = sentence.getChildren();

            if (children.size() < 2) {
                continue;
            }

            TextComponent first = children.get(0);
            TextComponent last = children.get(children.size() - 1);

            List<TextComponent> modifiableList = new ArrayList<>(children);
            modifiableList.set(0, last);
            modifiableList.set(modifiableList.size() - 1, first);

            List<TextComponent> tempCopy = new ArrayList<>(children);
            for (TextComponent child : tempCopy) {
                sentence.remove(child);
            }
            for (TextComponent child : modifiableList) {
                sentence.add(child);
            }
        }
    }

    private List<TextComponent> collectSentences(TextComponent component) {
        List<TextComponent> sentences = new ArrayList<>();
        if (component.getType() == ComponentType.SENTENCE) {
            sentences.add(component);
        } else {
            for (TextComponent child : component.getChildren()) {
                sentences.addAll(collectSentences(child));
            }
        }
        return sentences;
    }

    private List<String> extractWords(TextComponent sentence) {
        List<String> words = new ArrayList<>();
        for (TextComponent lexeme : sentence.getChildren()) {
            String cleanWord = lexeme.toString()
                    .replaceAll("[^a-zA-Zа-яА-Я0-9]", "")
                    .toLowerCase();
            if (!cleanWord.isBlank()) {
                words.add(cleanWord);
            }
        }
        return words;
    }

    private long countCharInComponent(TextComponent component, char targetChar) {
        String text = component.toString().toLowerCase();
        return text.chars().filter(ch -> ch == targetChar).count();
    }

    @Override
    public int countTotalCharacters(TextComponent root) {
        if (root == null) {
            return 0;
        }
        return root.toString().length();
    }

    @Override
    public int countTotalLetters(TextComponent root) {
        if (root == null) {
            return 0;
        }

        String text = root.toString();
        int letterCount = 0;

        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                letterCount++;
            }
        }

        return letterCount;
    }
}