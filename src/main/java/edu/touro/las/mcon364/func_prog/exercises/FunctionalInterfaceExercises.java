package edu.touro.las.mcon364.func_prog.exercises;

import java.sql.Array;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Functional Interface Practice
 *
 * In this assignment you will:
 *  - Create and return different functional interfaces
 *  - Apply them
 *  - Practice chaining where appropriate
 *
 * IMPORTANT:
 *  - Use lambdas
 *  - Do NOT use anonymous classes
 */
public class FunctionalInterfaceExercises {

    // =========================================================
    // PART 1 — SUPPLIERS
    // =========================================================

    /**
     * 1) Create a Supplier that returns the current year.
     *
     * Hint:
     * You can get the current date using:
     *     LocalDate.now()
     *
     * Then extract the year using:
     *     getYear()
     *
     * Example (not the solution):
     *
     */
    public static Supplier<Integer> currentYearSupplier() {
        LocalDate currentDate = LocalDate.now();
        Supplier<Integer> currentYear = () -> currentDate.getYear();
        return currentYear;
    }

    /**
     * 2) Create a Supplier that generates a random number
     * between 1 and 100.
     */
    public static Supplier<Integer> randomScoreSupplier() {
        Random random = new Random();
        Supplier<Integer> randomInt = () -> random.nextInt(1, 100);
        return randomInt;
    }

    // =========================================================
    // PART 2 — PREDICATES
    // =========================================================

    /**
     * 3) Create a Predicate that checks whether
     * a string is all uppercase.
     */
    public static Predicate<String> isAllUpperCase() {
       Predicate<String> predicateUpper = s -> s.equals(s.toUpperCase());
       return predicateUpper;

    }

    /**
     * 4) Create a Predicate that checks whether
     * a number is positive AND divisible by 5.
     *
     * Hint: consider chaining.
     */
    public static Predicate<Integer> positiveAndDivisibleByFive() {
        Predicate<Integer> posAndDivisible = i -> i % 5 == 0 && i > 0;
        return posAndDivisible;
    }

    // =========================================================
    // PART 3 — FUNCTIONS
    // =========================================================

    /**
     * 5) Create a Function that converts
     * a temperature in Celsius to Fahrenheit.
     *
     * Formula: F = C * 9/5 + 32
     */
    public static Function<Double, Double> celsiusToFahrenheit() {
        Function<Double, Double> cfconverter = c -> c * 9/5 + 32;
        return cfconverter;
    }

    /**
     * 6) Create a Function that takes a String
     * and returns the number of vowels in it.
     *
     * Bonus: Make it case-insensitive.
     */
    public static Function<String, Integer> countVowels() {
//        Function<String, Integer> count = s -> {
//            int num = 0;
//            String lower = s.toLowerCase();
//            for (int i = 0; i < lower.length(); i++) {
//                char letter = lower.charAt(i);
//                if (letter == 'a') {
//                    num++;
//                }
//                if (letter == 'e') {
//                    num++;
//                }
//                if (letter == 'i') {
//                    num++;
//                }
//                if (letter == 'o') {
//                    num++;
//                }
//                if (letter == 'u') {
//                    num++;
//                }
//            }
//            return num;
//        };
//        return count;
        Function<String, Integer> count = s -> {
            int num = 0;
            String lower = s.toLowerCase();
            for(int i = 0; i < s.length(); i++) {
                char letter = lower.charAt(i);
                if ("aeiou".indexOf(letter) >= 0) num++;
            }
            return num;
        }; return count;
    }

    // =========================================================
    // PART 4 — CONSUMERS
    // =========================================================

    /**
     * 7) Create a Consumer that prints a value
     * surrounded by "***"
     *
     * Example output:
     * *** Hello ***
     */
    public static Consumer<String> starPrinter() {
        return t -> System.out.printf(" *** " + t + " ***");

    }

    /**
     * 8) Create a Consumer that prints the square
     * of an integer.
     */
    public static Consumer<Integer> printSquare() {
        return s -> System.out.print( s * s);
    }

    // =========================================================
    // PART 5 — APPLYING FUNCTIONAL INTERFACES
    // =========================================================

    /**
     * 9) Apply:
     *  - A Predicate
     *  - A Function
     *  - A Consumer
     *
     * Process the list as follows:
     *  - Keep only strings longer than 3 characters
     *  - Convert them to lowercase
     *  - Print them
     */
    public static void processStrings(List<String> values) {
//        for (String value : values) {
//            if (value.length() > 3){
//                String lower = value.toLowerCase();
//                System.out.println(lower);
//            }
//        }
        Predicate<String> filter = s -> s.length() > 3;
        Function<String, String> lower = s -> s.toLowerCase();
        Consumer<String> printer = s -> System.out.println(s);

        for (String value : values) {
            if (filter.test(value)) {
                printer.accept(lower.apply(value));
            }
        }
    }

    /**
     * 10) Apply:
     *  - A Supplier
     *  - A Predicate
     *  - A Consumer
     *
     * Generate 5 random scores.
     * Print only those above 70.
     */
    public static void generateAndFilterScores() {
        Random random = new Random();
        Supplier<Integer> generate5 = () -> random.nextInt(90) + 10;
        Predicate<Integer> filter70 = i -> i > 70;
        Consumer<Integer> printer = s -> System.out.println(s);
        int score = generate5.get();

        for (int i = 1; i <= 5; i++) {
            if (filter70.test(score)) {
                printer.accept(score);
            }
        }
    }
}
