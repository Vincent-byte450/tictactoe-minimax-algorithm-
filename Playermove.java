import java.util.Scanner;

public class Playermove {
	private int move;
	private final Scanner in;

	Playermove(Scanner scanner) {
		in = scanner;
		if (Tictactoe.isrunning) {
			System.out.println("Input your move? (1-9)");
			setMove(readMove());
			while (true) {
				if (!(Placepiece.playerpos.size() + Placepiece.cpupos.size() == 9)
						&& (Placepiece.playerpos.contains(getMove()) || Placepiece.cpupos.contains(getMove()))) {
					System.out.println("Position already taken, try again:");
					setMove(readMove());
				} else {
					break;
				}
			}
			if (getMove() > 0 && getMove() < 10) {
				new Placepiece(getMove(), "user");
			} else {
				System.out.println("Invalid move, chance lost");
			}
		}
	}

	private int readMove() {
		while (!in.hasNextInt()) {
			System.out.println("Please enter a number from 1 to 9:");
			in.next();
		}
		return in.nextInt();
	}

	public int getMove() {
		return move;
	}

	public void setMove(int move) {
		this.move = move;
	}
}
