package org.example;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        UniqueCharsWordFinder finder = new UniqueCharsWordFinder();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        while (true) {
            System.out.print("\nВведіть рядок зі словами (порожній рядок - вихід): ");
            String text = scanner.nextLine();
            if (text.isBlank()) {
                System.out.println("До побачення!");
                break;
            }

            String[] result = finder.find(text);
            System.out.println("Слова з різних символів: " + Arrays.toString(result));
            System.out.println("Кількість: " + result.length);
        }
    }
}