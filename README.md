# Hangman

[![License](https://img.shields.io/github/license/RaedAddala/Hangman_Game)](LICENSE)
![Java 25](https://img.shields.io/badge/Java-25-blue)

Hangman for the terminal, written in Java, for one or two players.

```text
  +---+
  |   |
  O   |
 /|   |
      |
      |
=========

  p u _ _ l e

Lives left: 3   Wrong letters: a i o
Your guess:
```

## Play

You need [Java 25](https://adoptium.net/temurin/releases/?version=25) or newer. There is nothing to
build or install:

```sh
git clone https://github.com/RaedAddala/Hangman_Game.git
cd Hangman_Game
java src/Main.java
```

- **1 player**: choose a difficulty, then find the word that the game picked.
- **2 players**: take turns choosing a secret word for the other player. The word stays hidden while you
  type it, so play in a real terminal: the run window of an IDE may show it.

You lose the round at the sixth wrong letter. Trying the same letter twice, or typing something that is
not a letter, costs nothing.

## Difficulty

Long words are often the easy ones, because they give you more letters to hit. So the game does not
look at the length. It counts the mistakes of a player who tries the letters from the most to the least
common:

| Level | Mistakes | Words | Examples |
| --- | --- | --- | --- |
| Easy | 0 to 7 | 3,211 | stone, concert, alert |
| Medium | 8 to 12 | 4,144 | rescue, sports, belongs |
| Hard | 13 or more | 3,204 | vinyl, puzzling, hairy |

## Code

| File | Work |
| --- | --- |
| `src/Main.java` | The two game modes |
| `src/hangman/console/` | The questions to the player, and the drawing |
| `src/hangman/game/` | The rules, the word list and the difficulty |

## History

I wrote the first version in January 2023, in a single file. In December 2026 I came back to it: I fixed
its bugs, split the code, moved it to Java 25 and replaced the word list. The original is still in the
[history](https://github.com/RaedAddala/Hangman_Game/commits/master).

## License

The game is under the [MIT License](LICENSE).

The words come from [SCOWL](http://wordlist.aspell.net/), by Kevin Atkinson, under
[its own licence](src/hangman/game/words-license.txt).
