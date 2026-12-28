package hangman.console;

import module java.base;

/** Questions to the player. */
public final class Terminal {
    // Null when there is no real terminal, as in an IDE or "gradlew run".
    private static final Console CONSOLE = System.console();

    public static String ask(String prompt) {
        return answer(CONSOLE == null ? IO.readln(prompt) : CONSOLE.readLine("%s", prompt));
    }

    /** Asks again until the answer is valid. */
    public static String ask(String prompt, Predicate<String> valid, String error) {
        while (true) {
            var answer = ask(prompt);
            if (valid.test(answer)) return answer;
            IO.println(error);
        }
    }

    /** Hides what is typed. Without a real terminal, it scrolls the answer away instead. */
    public static String askSecret(String prompt) {
        if (CONSOLE == null) {
            var secret = ask(prompt);
            IO.print("\n".repeat(50));
            return secret;
        }
        var secret = CONSOLE.readPassword("%s", prompt);
        return answer(secret == null ? null : new String(secret));
    }

    /** Returns the index of the chosen option, out of nine at most. */
    public static int choose(String question, Object... options) {
        IO.println(question);
        for (int i = 0; i < options.length; i++) {
            IO.println("  " + (i + 1) + ". " + options[i]);
        }
        var answer = ask("> ", text -> text.matches("[1-" + options.length + "]"),
                "Please enter a number from 1 to " + options.length + ".");
        return Integer.parseInt(answer) - 1;
    }

    private static String answer(String line) {
        if (line == null) {
            IO.println("\nGoodbye!");
            System.exit(0);
        }
        return line.strip();
    }
}
