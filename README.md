# Othello AI — Minimax Game Engine

A fully functional **Othello/Reversi game engine** built in C++17, featuring an AI opponent powered by the **Minimax algorithm with Alpha-Beta pruning** for optimal move computation.

## 🎮 About the Game
Othello (also known as Reversi) is a two-player strategy board game played on an 8×8 grid. Players take turns placing discs — Black (0) and White (1) — flipping the opponent's pieces when sandwiched. The player with the most discs at the end wins.

## 🤖 AI Strategy
- **Minimax Algorithm** — explores the game tree to find the optimal move for the current player
- **Alpha-Beta Pruning** — cuts off branches that won't affect the final decision, significantly reducing the search space
- **Configurable Search Depth** — tune AI difficulty by adjusting the depth parameter `k`
- **Board Evaluation Heuristic** — scores board states based on disc count difference between players

## 🛠️ Features
- Complete **game state management** for 8×8 Othello board
- Valid move generation for both **Black and White** players
- **Piece flipping logic** in all 8 directions after each move
- **Game-over detection** when neither player has valid moves
- `bestMove(k)` — returns the best single move at depth `k`
- `fullGame(k)` — simulates a complete game sequence at depth `k`
- Board pretty-printer for debugging and visualization

## 📁 Project Structure
```
othello-ai/
└── Othello.cpp      # Core game engine with AI logic
```

## 🚀 How to Run

### Compile
```bash
g++ -std=c++17 -O2 Othello.cpp -o othello
./othello input.txt 4
```

### Input Format
Create an `input.txt` file:
```
<turn>        # 0 for Black, 1 for White
<8x8 board>   # -1 = empty, 0 = Black, 1 = White
```

### Use in Code
```cpp
Othello game("input.txt");

// Get best move at depth 4
int move = game.bestMove(4);
int row = move / 8;
int col = move % 8;

// Simulate full game at depth 4
std::vector<int> moves = game.fullGame(4);
```

## 🧠 Key Classes & Methods

| Method | Description |
|--------|-------------|
| `bestMove(k)` | Returns best move position (row*8 + col) at depth k |
| `fullGame(k)` | Returns full move sequence for a complete game |
| `boardScore()` | Evaluates current board from active player's perspective |
| `negamax(...)` | Core Minimax + Alpha-Beta pruning recursive function |
| `getBoardCopy()` | Returns a copy of the current board |
| `getWinner()` | Returns winner: 0 (Black), 1 (White), -1 (draw/ongoing) |

## 💻 Tech Stack
- **Language:** C++17
- **Algorithm:** Minimax with Alpha-Beta Pruning
- **Domain:** Game AI / Competitive Programming

## Development

Updated from my MacBook Neo.
