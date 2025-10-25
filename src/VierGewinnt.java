import java.util.Scanner;

public class VierGewinnt {

	public static void main(String[] args) {

		boolean nochmal = false;
		Scanner sc = new Scanner(System.in);
		do {

			Spielfeld spielfeld = new Spielfeld();
			System.out.print("Name Spieler 1: ");
			String nameSpielerA = sc.next();
			System.out.print("Name Spieler 2: ");
			String nameSpielerB = sc.next();

			Spieler spielerA = new Spieler(nameSpielerA);
			Spieler spielerB = new Spieler(nameSpielerB);

			System.out.println();
			System.out.println("VIER-GEWINNT");
			System.out.println("------------");

			Spieler aktuellerSpieler = spielerA;
			boolean ende = false;

			do {

				spielfeld.druckeSpielfeld();
				System.out.printf("\nSpieler %d: %s\n", aktuellerSpieler.getSpielerNr(), aktuellerSpieler.getName());
				System.out.print("Spalte: ");
				int spalte = sc.nextInt() - 1;
				if (spielfeld.setzeSpielstein(aktuellerSpieler, spalte)) {

					if (spielfeld.testeSieg(aktuellerSpieler)) {
						System.out.printf("%s hat gewonnen\n", aktuellerSpieler.getName());
						System.out.print("Nochmal spielen (j/n): ");
						nochmal = (sc.next().charAt(0) == 'j') ? true : false;
						ende = true;

					} else if (spielfeld.testeUnentschieden()) {
						System.out.println("Unentschieden");
						System.out.print("Nochmal spielen (j/n): ");
						nochmal = (sc.next().charAt(0) == 'j') ? true : false;
						ende = true;
					}
					aktuellerSpieler = (aktuellerSpieler == spielerA) ? spielerB : spielerA;

				}

			} while (!ende);

		} while (nochmal);

		sc.close();

	}

}
