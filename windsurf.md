# Hangman Game Project Context

## Project Overview

Building a Java Hangman game in `c:\Users\HP\Desktop\SAP\Java\hangman`

## Files Created

- **Main.java** - Hangman game implementation
- **fruits.txt** - List of 10 fruits used as words to guess
- **windsurf.md** - This context file

## Game Features

### Core Functionality

- Random fruit selection from fruits.txt (apple, banana, orange, mango, strawberry, watermelon, pineapple, blueberry, peach, grapes)
- 6 attempts to guess the fruit
- Displays word as underscores: `_ _ _ _ _`
- User guesses one letter at a time via Scanner
- Tracks already guessed letters

### Input Validation

- Only accepts single characters
- Rejects duplicate guesses with message "You already guessed that letter!"
- Converts input to lowercase automatically

### Game States

- **Win**: "YOU WON!" when all letters guessed
- **Lose**: "YOU LOST! Word was: [fruit]" after 6 wrong guesses

### Resource Management

- Scanner properly closed on both win and lose paths
- File reading with exception handling for fruits.txt

## Imports Used

```java
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
```

## Key Implementation Details

- Uses `HashSet<Character>` to track guessed letters
- Uses `char[]` array for hidden word display
- Reads fruits.txt using `Files.readAllLines()`
- Random selection with `Random.nextInt(fruits.size())`
- Try-catch for IOException when reading file

## Testing

- Game compiles without errors
- Scanner properly closed to avoid resource leaks
- Random fruit selection working
- Win condition tested
- Lose condition tested

## Next Steps (if needed)

- Add difficulty levels
- Add more word categories
- Add scoring system
- Add replay functionality
