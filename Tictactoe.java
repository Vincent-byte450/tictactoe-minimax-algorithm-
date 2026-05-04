import java.util.Scanner;

public class Tictactoe {

	static boolean isrunning = true;
	private static final Scanner IN = new Scanner(System.in);
	private static int searchDepth = 9;

	public static void main(String[] args) {
		configureGame();
		while (true) {
			if (isrunning) {
				System.out.println("-------------------");
				System.out.println("----Tic Tac Toe----");
				System.out.println("-------------------");
				System.out.printf("Score\tPlayer: %d\tCPU: %d\n", Score.playerscore, Score.cpuscore);
				new Drawboard(Gameboard.gameboard);
				new Playermove(IN);
				new Checkwinner();
				if (!isrunning)
					continue;
				new Cpumove(searchDepth);
				new Checkwinner();
			} else {
				new Drawboard(Gameboard.gameboard);
				System.out.println("Restart ? (y/n)");
				String input = IN.next();
				if (input.equalsIgnoreCase("y")) {
					isrunning = true;
					doRestart();
					configureGame();
				} else if (input.equalsIgnoreCase("n")) {
					System.out.println("Thank you for playing!");
					System.exit(0);
				} else {
					System.out.println("Wrong input, try again.");
				}
			}
		}
	}

	private static void configureGame() {
		System.out.println("Choose CPU difficulty: 1) Easy 2) Medium 3) Impossible");
		int mode = 3;
		if (IN.hasNextInt()) {
			mode = IN.nextInt();
		} else {
			IN.next();
		}
		switch (mode) {
		case 1:
			searchDepth = 1;
			break;
		case 2:
			searchDepth = 4;
			break;
		default:
			searchDepth = 9;
			break;
		}
	}

	private static void doRestart() {
		Placepiece.cpupos.clear();
		Placepiece.playerpos.clear();
		Gameboard.clearBoard();
	}
}
