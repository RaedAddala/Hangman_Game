package hangman.game;

import module java.base;

/** The word list, shuffled and sorted by difficulty. */
public final class Words {
    private final Map<Difficulty, Queue<String>> byDifficulty;

    public Words() {
        try (var reader = new InputStreamReader(Words.class.getResourceAsStream("words.txt"))) {
            var words = new ArrayList<>(reader.readAllLines());
            Collections.shuffle(words);
            byDifficulty = words.stream().collect(Collectors.groupingBy(
                    Difficulty::of, Collectors.toCollection(ArrayDeque::new)));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** A word only comes back once all the others of its level have been used. */
    public String next(Difficulty difficulty) {
        var words = byDifficulty.get(difficulty);
        var word = words.remove();
        words.add(word);
        return word;
    }
}
