# Connect 4

A two-player Connect 4 game written in Java that runs in the terminal. Players take turns dropping discs into a 6 x 7 board. The first player to connect four discs in a row wins.

## How to run

You need Java installed (JDK 8 or newer).

```
javac Connect4.java
java Connect4
```

## How to play

1. Player 1 uses `X` and Player 2 uses `O`.
2. On your turn, type a column number from 1 to 7 and press Enter.
3. Your disc falls to the lowest empty spot in that column.
4. Connect four discs in a row (horizontal, vertical, or diagonal) to win.
5. If the board fills up and nobody has four in a row, the game is a draw.

## Features

- 6 x 7 board printed in the terminal, with column numbers on top
- Turn switching between Player 1 and Player 2
- Win detection in all four directions: horizontal, vertical, and both diagonals
- Draw detection when the board is full and there is no winner
- Invalid move check: if the column is full or out of range, the same player tries again

## Example

```
 1  2  3  4  5  6  7
 .  .  .  .  .  .  .
 .  .  .  .  .  .  .
 .  .  .  .  .  .  .
 .  .  .  .  .  .  .
 .  .  .  .  .  .  .
 .  .  .  .  .  .  .
Player 1, choose a column (1-7):
```

## How the code is organized

| Method | What it does |
|---|---|
| `main` | Builds the board and runs the game loop (turns, win and draw checks) |
| `printBoard` | Prints the column numbers and the board |
| `dropPiece` | Drops a disc into a column and returns `false` if the move is not allowed |
| `checkWin` | Checks every spot in four directions for four matching discs |
| `isFull` | Checks the top row to see if the board is full |

The board is a 2D array (`char[][]`). Row 0 is the top of the board and `.` marks an empty spot.

## Team

| Name | Student ID | Contribution |
|---|---|---|
| KEO Doranuk | 2026592 | Implemented `checkWin()` and testing the model|
| RY Sovannareach | 2025318 | Implemented `dropPiece()` and `isFull()` |
| HENG Chinhmeng | 2026562 | Implemented `printBoard()` and `main(String[] args)` |
