#include <algorithm>
#include <array>
#include <climits>
#include <fstream>
#include <iostream>
#include <stdexcept>
#include <string>
#include <vector>

// Cells: -1 = empty, 0 = Black, 1 = White. A move is encoded as row * 8 + col.
class Othello {
public:
    using Board = std::array<std::array<int, 8>, 8>;

    explicit Othello(const std::string& filename) {
        std::ifstream file(filename);
        if (!file) throw std::runtime_error("Cannot open " + filename);
        if (!(file >> turn) || (turn != 0 && turn != 1))
            throw std::runtime_error("Turn must be 0 or 1");
        for (auto& row : board)
            for (int& cell : row)
                if (!(file >> cell) || cell < -1 || cell > 1)
                    throw std::runtime_error("Board needs 64 values from -1, 0, 1");
    }

    // Disc difference from the current player's point of view.
    int boardScore() const { return score(board, turn); }

    // Best move for the current player at depth k, or -1 if there is none.
    // Ties go to the lowest position index.
    int bestMove(int k) const {
        int best = -1, bestValue = -INT_MAX;
        for (int move : validMoves(board, turn)) {
            Board child = board;
            apply(child, move, turn);
            int value = -negamax(child, 1 - turn, k - 1, -INT_MAX, INT_MAX);
            if (value > bestValue) {
                bestValue = value;
                best = move;
            }
        }
        return best;
    }

    // Plays the game to the end, searching to depth k at every turn.
    std::vector<int> fullGame(int k) {
        std::vector<int> moves;
        while (!isGameOver(board)) {
            int move = bestMove(k);
            if (move != -1) {
                apply(board, move, turn);
                moves.push_back(move);
            }
            turn = 1 - turn;  // also handles a pass
        }
        int diff = score(board, 0);
        winner = diff > 0 ? 0 : diff < 0 ? 1 : -1;
        return moves;
    }

    Board getBoardCopy() const { return board; }
    int getWinner() const { return winner; }
    int getTurn() const { return turn; }

    void printBoard() const {
        std::cout << "  0 1 2 3 4 5 6 7\n";
        for (int i = 0; i < 8; ++i) {
            std::cout << i << ' ';
            for (int cell : board[i])
                std::cout << (cell == 0 ? "B " : cell == 1 ? "W " : "- ");
            std::cout << '\n';
        }
    }

private:
    Board board{};
    int turn = 0;
    int winner = -1;

    static bool inside(int x, int y) { return x >= 0 && x < 8 && y >= 0 && y < 8; }

    // Number of discs captured in direction (dx, dy) by playing at (row, col).
    static int captures(const Board& b, int row, int col, int dx, int dy, int player) {
        int x = row + dx, y = col + dy, count = 0;
        while (inside(x, y) && b[x][y] == 1 - player) {
            x += dx;
            y += dy;
            ++count;
        }
        return inside(x, y) && b[x][y] == player ? count : 0;
    }

    static bool isValid(const Board& b, int row, int col, int player) {
        if (b[row][col] != -1) return false;
        for (int dx = -1; dx <= 1; ++dx)
            for (int dy = -1; dy <= 1; ++dy)
                if ((dx || dy) && captures(b, row, col, dx, dy, player) > 0) return true;
        return false;
    }

    static std::vector<int> validMoves(const Board& b, int player) {
        std::vector<int> moves;
        for (int i = 0; i < 64; ++i)
            if (isValid(b, i / 8, i % 8, player)) moves.push_back(i);
        return moves;
    }

    // Only call with a valid move.
    static void apply(Board& b, int move, int player) {
        int row = move / 8, col = move % 8;
        for (int dx = -1; dx <= 1; ++dx)
            for (int dy = -1; dy <= 1; ++dy) {
                if (!dx && !dy) continue;
                int n = captures(b, row, col, dx, dy, player);
                for (int s = 1; s <= n; ++s) b[row + s * dx][col + s * dy] = player;
            }
        b[row][col] = player;
    }

    static bool isGameOver(const Board& b) {
        return validMoves(b, 0).empty() && validMoves(b, 1).empty();
    }

    static int score(const Board& b, int player) {
        int diff = 0;
        for (const auto& row : b)
            for (int cell : row)
                if (cell != -1) diff += cell == player ? 1 : -1;
        return diff;
    }

    // Minimax with alpha-beta pruning in negamax form.
    static int negamax(const Board& b, int player, int depth, int alpha, int beta) {
        if (depth <= 0 || isGameOver(b)) return score(b, player);

        std::vector<int> moves = validMoves(b, player);
        if (moves.empty()) return -negamax(b, 1 - player, depth - 1, -beta, -alpha);

        int best = -INT_MAX;
        for (int move : moves) {
            Board child = b;
            apply(child, move, player);
            best = std::max(best, -negamax(child, 1 - player, depth - 1, -beta, -alpha));
            alpha = std::max(alpha, best);
            if (alpha >= beta) break;
        }
        return best;
    }
};

int main(int argc, char* argv[]) {
    try {
        Othello game(argc > 1 ? argv[1] : "input.txt");
        int k = argc > 2 ? std::stoi(argv[2]) : 4;

        game.printBoard();
        std::cout << "Best move at depth " << k << ": " << game.bestMove(k) << '\n';

        std::cout << "Full game:";
        for (int move : game.fullGame(k)) std::cout << ' ' << move;
        std::cout << '\n';
        game.printBoard();
        std::cout << "Winner (0 Black, 1 White, -1 draw): " << game.getWinner() << '\n';
    } catch (const std::exception& e) {
        std::cerr << "Error: " << e.what() << '\n';
        return 1;
    }
}
