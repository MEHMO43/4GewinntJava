
public class Spielfeld {

	private final int reihen = 6;
	private final int spalten = 7;
	private int[][] spielfeld;

	public Spielfeld() {
		this.spielfeld = new int[reihen][spalten];
		initialisiereSpielfeld();
	}

	private void initialisiereSpielfeld() {
		for (int i = 0; i < reihen; i++) {
			for (int j = 0; j < spalten; j++) {
				spielfeld[i][j] = 0;
			}
		}
	}

	public void druckeSpielfeld() {
		System.out.println();
		for (int i = 0; i < reihen; i++) {
			System.out.print(i + 1 + "| ");
			for (int j = 0; j < spalten; j++) {
				System.out.print(spielfeld[i][j] + " | ");

			}
			System.out.println();
		}
		System.out.print("  ");
		for (int i = 0; i < spalten; i++) {
			System.out.print("----");
		}
		System.out.println();
		System.out.print("   ");
		for (int i = 0; i < spalten; i++) {
			System.out.print(i + 1 + "   ");
		}
	}

	public boolean setzeSpielstein(Spieler spieler, int spalte) {
		if (spalte < this.spalten && spalte >= 0) {
			for (int i = 0; i < this.reihen; i++) {
				if (spielfeld[this.reihen - 1 - i][spalte] == 0) {
					spielfeld[reihen - 1 - i][spalte] = spieler.getSpielerNr();
					return true;

				}
			}
		}
		return false;
	}

	public boolean horizontal(Spieler spieler, int i, int j) {
		for (int k = 0; k < 4; k++) {
			if (spielfeld[i][j + k] != spieler.getSpielerNr()) {
				return false;
			}
		}
		return true;
	}

	public boolean vertikal(Spieler spieler, int i, int j) {
		for (int k = 0; k < 4; k++) {
			if (spielfeld[i + k][j] != spieler.getSpielerNr()) {
				return false;
			}
		}
		return true;
	}

	public boolean diagoalLinks(Spieler spieler, int i, int j) {
		for (int k = 0; k < 4; k++) {
			if (spielfeld[i + k][j + k] != spieler.getSpielerNr()) {
				return false;
			}
		}
		return true;
	}

	public boolean diagonalRechts(Spieler spieler, int i, int j) {
		for (int k = 0; k < 4; k++) {
			if (spielfeld[i + k][j - k] != spieler.getSpielerNr()) {
				return false;
			}
		}
		return true;
	}

	public boolean testeSieg(Spieler spieler) {

		for (int i = 0; i < reihen; i++) {
			for (int j = 0; j < spalten - 4; j++) {
				if (horizontal(spieler, i, j)) {
					return true;
				}
			}
		}

		for (int j = 0; j < spalten; j++) {
			for (int i = 0; i < reihen - 3; i++) {
				if (vertikal(spieler, i, j)) {
					return true;
				}
			}
		}

		for (int i = 0; i < reihen - 3; i++) {
			for (int j = 0; j < spalten - 3; j++) {
				if (diagoalLinks(spieler, i, j)) {
					return true;
				}
			}
		}

		for (int i = 0; i < reihen - 3; i++) {
			for (int j = spalten - 1; j >= spalten - 4; j--) {
				if (diagonalRechts(spieler, i, j)) {
					return true;
				}
			}
		}

		return false;

	}

	public boolean testeUnentschieden() {
		for (int i = 0; i < reihen; i++) {
			for (int j = 0; j < spalten; j++) {
				if (spielfeld[i][j] == 0) {
					return false;
				}
			}
		}
		return true;
	}

}
