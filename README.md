# Two-Player Rush Hour

Java command-line game: a human plays against a random machine opponent on an
N x M board (default 6 x 12). The board can be edited, saved to a local SQLite
database, and loaded from a text file.

## How to run

```
mvn test          # run all tests
mvn package       # build the jar
```

Run `Main` from IntelliJ (it loads `level1.txt`, or the default board if the
file is missing or invalid).

## Rules

- The human moves first.
- A player may slide any vehicle along its fixed axis by any number of empty
  cells. Vehicles cannot jump, overlap, rotate or leave the grid.
- Hero Car A (human) exits through the right edge, Hero Car B (machine)
  through the left edge.
- A player wins by taking their own Hero Car out of the board with `exit`.
- The machine picks uniformly at random among all its legal moves.

## Commands

| Command | Description |
|---|---|
| `show` | print the board |
| `move <id> <steps>` | slide a vehicle (positive = right/down, negative = left/up) |
| `exit <id>` | take your Hero Car out of the board |
| `new <rows> <cols>` | start an empty board |
| `add <id> <row> <col> <len> <H/V> [owner]` | add a vehicle (owner: HUMAN, MACHINE or none) |
| `remove <id>` | remove a vehicle |
| `save <name>` / `loadDB <name>` / `list` | save, load and list boards in SQLite |
| `quit` | leave the game |

## Level file format (`level1.txt`)

```
6 12
A 2 0 2 H HUMAN
B 4 10 2 H MACHINE
C 0 5 3 V NONE
```

First line: `rows cols`. Then one vehicle per line: `id row col length H|V owner`.

## Project structure

| Package | Responsibility |
|---|---|
| `model` | Board, Vehicle, Move, Orientation, Player |
| `logic` | GameEngine (rules), MoveGenerator, Game (turns and winner) |
| `ai` | Opponent interface, RandomOpponent |
| `io` | LevelLoader, BoardPrinter |
| `db` | BoardRepository (SQLite via JDBC) |
| `cli` | CommandInterface |
| `util` | GameLogger (writes `game.log`) |

## Design patterns

- **Strategy**: `Opponent` is the strategy interface and `RandomOpponent` is
  one implementation. `CommandInterface` depends only on `Opponent`, so the
  machine's behaviour can be replaced without touching the CLI.
- **Repository**: `BoardRepository` hides all SQL behind `save`, `load` and
  `list`; the rest of the program never sees JDBC.
- **Static Factory**: `LevelLoader` builds a `Board` from a file
  (`load`), from the hardcoded layout (`defaultBoard`), or falls back
  automatically (`loadOrDefault`).

## Testing

JUnit 5 tests cover movement rules, exits and winning, turn order, move
generation, the random opponent, board validation, level loading (valid,
missing, corrupt and empty files) and the SQLite repository.

## Logging

Moves, winner, saves, loads and rejected commands are written to `game.log`.