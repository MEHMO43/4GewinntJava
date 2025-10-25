
public class Spieler {

	private String name;
	private int spielerNr;
	private static int anzSpieler;

	public Spieler(String name) {
		this.name = name;
		this.spielerNr = (anzSpieler++ % 2) + 1;
	}

	public String getName() {
		return name;
	}

	public int getSpielerNr() {
		return spielerNr;
	}

}
