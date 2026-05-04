# Tic Tac Toe + Minimax AI

Upgraded console Tic Tac Toe featuring a stronger and more customizable CPU opponent.

## What's new
- **Difficulty levels**
  - Easy: shallow search (plays quickly, makes mistakes)
  - Medium: balanced search depth
  - Impossible: full-depth minimax
- **Faster AI** using **alpha-beta pruning** inside minimax.
- **Safer input handling** for player moves and difficulty selection.
- **Bug fix** for string comparison when placing moves (`equals` instead of `==`).

## Run
```bash
javac *.java
java Tictactoe
```

## Controls
- Choose a difficulty at game start.
- Enter moves using positions **1-9**:

```text
1 | 2 | 3
4 | 5 | 6
7 | 8 | 9
```
