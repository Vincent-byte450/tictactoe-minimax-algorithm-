public class Cpumove {
	private int move;

	Cpumove(int depth) {
		if (Tictactoe.isrunning) {
			int[] bestMove = MiniMax.minimax(depth, 'O', Integer.MIN_VALUE, Integer.MAX_VALUE);
			setMove(determinePos(bestMove[1], bestMove[2]));
			if (getMove() > 0 && getMove() < 10 && !Placepiece.playerpos.contains(getMove()) && !Placepiece.cpupos.contains(getMove())) {
				System.out.println("CPU move: " + getMove());
				new Placepiece(getMove(), "cpu");
			} else {
				System.out.println("CPU skipped this turn");
			}
		}
	}

	public int getMove() {
		return move;
	}

	public void setMove(int move) {
		this.move = move;
	}

	private int determinePos(int row, int col) {
		int pos = 0;
		switch (row) {
		case 1:
			if (col == 3) pos = 1;
			if (col == 7) pos = 2;
			if (col == 11) pos = 3;
			break;
		case 3:
			if (col == 3) pos = 4;
			if (col == 7) pos = 5;
			if (col == 11) pos = 6;
			break;
		case 5:
			if (col == 3) pos = 7;
			if (col == 7) pos = 8;
			if (col == 11) pos = 9;
			break;
		default:
			break;
		}
		return pos;
	}
}
