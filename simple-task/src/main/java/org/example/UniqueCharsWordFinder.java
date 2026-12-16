package org.example;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;

public class UniqueCharsWordFinder {

    // Слово складається тільки з різних символів, якщо кількість унікальних символів дорівнює його довжині
    private final Predicate<String> hasOnlyUniqueChars =
            word -> word.chars().distinct().count() == word.length();

    // Розбиває рядок на слова по пробільних символах і залишає тільки потрібні слова
    private final Function<String, String[]> finder =
            text -> Arrays.stream(text.trim().split("\\s+"))
                    .filter(word -> !word.isEmpty())
                    .filter(hasOnlyUniqueChars)
                    .toArray(String[]::new);

    public String[] find(String text) {
        if (text == null) {
            return new String[0];
        }
        return finder.apply(text);
    }
}