package hangman.game;

import module java.base;

/** The rules: one secret word and the letters guessed so far, all in lower case. */
public final class Round {
    public static final int LIVES = 6;

    public enum Result { HIT, MISS, REPEATED }

    private final String word;
    private final Set<String> hits = new HashSet<>();
    private final Set<String> misses = new TreeSet<>();

    public Round(String word) {
        this.word = word;
    }

    public Result guess(String letter) {
        boolean hit = word.contains(letter);
        if (!(hit ? hits : misses).add(letter)) return Result.REPEATED;
        return hit ? Result.HIT : Result.MISS;
    }

    public boolean isWon() {
        return !maskedWord().contains("_");
    }

    public boolean isLost() {
        return misses.size() == LIVES;
    }

    public String word() {
        return word;
    }

    /** The word with an underscore for each letter still to find, for example "c _ t". */
    public String maskedWord() {
        return word.chars()
                .mapToObj(Character::toString)
                .map(letter -> hits.contains(letter) ? letter : "_")
                .collect(Collectors.joining(" "));
    }

    /** The wrong letters, in alphabetical order. */
    public Set<String> misses() {
        return Collections.unmodifiableSet(misses);
    }
}
