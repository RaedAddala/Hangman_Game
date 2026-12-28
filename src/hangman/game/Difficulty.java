package hangman.game;

public enum Difficulty {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard");

    private static final String MOST_COMMON_FIRST = "eisnratolcdgupmhybfvwkxzqj";

    private final String label;

    Difficulty(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }

    /** Counts the mistakes of a player who tries the letters from the most to the least common. */
    static Difficulty of(String word) {
        int guesses = word.chars().map(MOST_COMMON_FIRST::indexOf).max().orElseThrow() + 1;
        long mistakes = guesses - word.chars().distinct().count();
        if (mistakes < 8) return EASY;
        if (mistakes < 13) return MEDIUM;
        return HARD;
    }
}
