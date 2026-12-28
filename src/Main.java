import hangman.console.Gallows;
import hangman.console.Terminal;
import hangman.game.Difficulty;
import hangman.game.Round;
import hangman.game.Words;

class Player {
    final String name;
    int wins;

    Player(String name) {
        this.name = name;
    }
}

void main() {
    IO.println("Welcome to Hangman!");
    if (Terminal.choose("How many players?", "1 player", "2 players") == 0) {
        onePlayer();
    } else {
        twoPlayers();
    }
}

void onePlayer() {
    var words = new Words();
    var difficulty = askDifficulty();
    int rounds = 0;
    int wins = 0;
    String next;
    do {
        rounds++;
        if (play(new Round(words.next(difficulty)))) wins++;
        next = Terminal.ask("\nEnter: next word, D: change difficulty, Q: quit ");
        if (next.equalsIgnoreCase("D")) difficulty = askDifficulty();
    } while (!next.equalsIgnoreCase("Q"));
    IO.println("You won %d of %d.".formatted(wins, rounds));
}

void twoPlayers() {
    var first = new Player(Terminal.ask("Player 1, your name: ", name -> !name.isEmpty(), "The name cannot be empty."));
    var second = new Player(Terminal.ask("Player 2, your name: ",
            name -> !name.isEmpty() && !name.equalsIgnoreCase(first.name), "The name cannot be empty or already taken."));
    int rounds = 0;
    do {
        rounds++;
        var chooser = rounds % 2 == 1 ? first : second;
        var guesser = chooser == first ? second : first;
        IO.println("\n%s, choose a word. %s, look away!".formatted(chooser.name, guesser.name));
        var round = new Round(askSecretWord());
        IO.println(guesser.name + ", good luck!");
        (play(round) ? guesser : chooser).wins++;
        IO.println("Score: %s %d, %s %d".formatted(first.name, first.wins, second.name, second.wins));
    } while (!Terminal.ask("\nEnter: next round, Q: quit ").equalsIgnoreCase("Q"));

    if (first.wins == second.wins) {
        IO.println("It's a tie!");
    } else {
        IO.println((first.wins > second.wins ? first : second).name + " wins!");
    }
}

/** Plays one round and returns whether the word was found. */
boolean play(Round round) {
    show(round);
    while (!round.isWon() && !round.isLost()) {
        var letter = Terminal.ask("Your guess: ", text -> text.matches("[a-zA-Z]"),
                "Please enter one letter from A to Z.").toLowerCase(Locale.ROOT);
        var result = round.guess(letter);
        show(round);
        IO.println(switch (result) {
            case HIT -> "Yes, '" + letter + "' is in the word.";
            case MISS -> "No '" + letter + "' in this word.";
            case REPEATED -> "You already tried '" + letter + "'. It costs nothing.";
        });
    }
    IO.println(round.isWon() ? "You found the word!" : "You lost! The word was \"" + round.word() + "\".");
    return round.isWon();
}

void show(Round round) {
    var misses = round.misses();
    IO.println("\n" + Gallows.draw(misses.size()));
    IO.println("  " + round.maskedWord() + "\n");
    IO.println("Lives left: %d   Wrong letters: %s".formatted(
            Round.LIVES - misses.size(), misses.isEmpty() ? "none" : String.join(" ", misses)));
}

String askSecretWord() {
    while (true) {
        var word = Terminal.askSecret("Secret word (hidden): ");
        if (!word.matches("[a-zA-Z]+")) {
            IO.println("Please enter one word with only the letters A to Z.");
        } else if (!word.equalsIgnoreCase(Terminal.askSecret("Type it again: "))) {
            IO.println("The two words are different. Please start again.");
        } else {
            return word.toLowerCase(Locale.ROOT);
        }
    }
}

Difficulty askDifficulty() {
    return Difficulty.values()[Terminal.choose("Which difficulty?", (Object[]) Difficulty.values())];
}
