package hangman.console;

/** The drawing, which gains one part with each mistake. */
public final class Gallows {
    public static String draw(int mistakes) {
        return """
                  +---+
                  |   |
                  %c   |
                 %c%c%c  |
                 %c %c  |
                      |
                =========
                """.formatted(
                part(mistakes, 1, 'O'),
                part(mistakes, 3, '/'), part(mistakes, 2, '|'), part(mistakes, 4, '\\'),
                part(mistakes, 5, '/'), part(mistakes, 6, '\\'));
    }

    private static char part(int mistakes, int needed, char symbol) {
        return mistakes >= needed ? symbol : ' ';
    }
}
