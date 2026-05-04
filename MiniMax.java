import java.util.ArrayList;
import java.util.List;

public class MiniMax {
	public static int[] minimax(int depth, char player, int alpha, int beta) {
		List<int[]> nextMoves = generateMoves();
		int bestScore = (player == 'O') ? Integer.MIN_VALUE : Integer.MAX_VALUE;
		int currentScore;
		int bestRow = -1;
		int bestCol = -1;

		if (nextMoves.isEmpty() || depth == 0) {
			bestScore = evaluate();
		} else {
			for (int[] move : nextMoves) {
				Gameboard.gameboard[move[0]][move[1]] = player;
				if (player == 'O') {
					currentScore = minimax(depth - 1, 'X', alpha, beta)[0];
					if (currentScore > bestScore) {
						bestScore = currentScore;
						bestRow = move[0];
						bestCol = move[1];
					}
					alpha = Math.max(alpha, bestScore);
				} else {
					currentScore = minimax(depth - 1, 'O', alpha, beta)[0];
					if (currentScore < bestScore) {
						bestScore = currentScore;
						bestRow = move[0];
						bestCol = move[1];
					}
					beta = Math.min(beta, bestScore);
				}
				Gameboard.gameboard[move[0]][move[1]] = ' ';
				if (beta <= alpha) {
					break;
				}
			}
		}
		return new int[] { bestScore, bestRow, bestCol };
	}

	private static List<int[]> generateMoves() {
		List<int[]> nextMoves = new ArrayList<>();
		if (Placepiece.playerpos.size() + Placepiece.cpupos.size() == 9) {
			return nextMoves;
		}
		for (int row = 1; row < Gameboard.gameboard.length; row++) {
			for (int col = 1; col < Gameboard.gameboard[1].length; col++) {
				if (Gameboard.gameboard[row][col] == ' ') {
					nextMoves.add(new int[] { row, col });
				}
			}
		}
		return nextMoves;
	}

	private static int evaluate() {
		int score = 0;
		score += evaluateLine(1, 3, 1, 7, 1, 11);
		score += evaluateLine(3, 3, 3, 7, 3, 11);
		score += evaluateLine(5, 3, 5, 7, 5, 11);
		score += evaluateLine(1, 3, 3, 3, 5, 3);
		score += evaluateLine(1, 7, 3, 7, 5, 7);
		score += evaluateLine(1, 11, 3, 11, 5, 11);
		score += evaluateLine(1, 3, 3, 7, 5, 11);
		score += evaluateLine(1, 11, 3, 7, 5, 3);
		return score;
	}

	private static int evaluateLine(int row1, int col1, int row2, int col2, int row3, int col3) {
		int score = 0;
		if (Gameboard.gameboard[row1][col1] == 'O') score = 1;
		else if (Gameboard.gameboard[row1][col1] == 'X') score = -1;

		if (Gameboard.gameboard[row2][col2] == 'O') {
			if (score == 1) score = 10;
			else if (score == -1) return 0;
			else score = 1;
		} else if (Gameboard.gameboard[row2][col2] == 'X') {
			if (score == -1) score = -10;
			else if (score == 1) return 0;
			else score = -1;
		}

		if (Gameboard.gameboard[row3][col3] == 'O') {
			if (score > 0) score *= 10;
			else if (score < 0) return 0;
			else score = 1;
		} else if (Gameboard.gameboard[row3][col3] == 'X') {
			if (score < 0) score *= 10;
			else if (score > 1) return 0;
			else score = -1;
		}
		return score;
	}
}
