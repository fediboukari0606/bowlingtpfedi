package bowling;

import java.util.ArrayList;
import java.util.List;


class Tour {

	static final int NOMBRE_DE_TOURS = 10;

	static final int NOMBRE_DE_QUILLES = 10;

	protected final List<Integer> lancers = new ArrayList<>();

	private final int numero;

	private final Tour suivant;

	Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}

	boolean enregistreLancer(int quilles) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour est termine");
		}
		if (quilles < 0 || quilles > quillesDebout()) {
			throw new IllegalArgumentException("Nombre de quilles impossible : " + quilles);
		}
		lancers.add(quilles);
		return !estTermine();
	}

	boolean estTermine() {
		return estStrike() || nombreDeLancers() == 2;
	}

	boolean estStrike() {
		return !lancers.isEmpty() && lancers.get(0) == NOMBRE_DE_QUILLES;
	}

	boolean estSpare() {
		return !estStrike() && quillesAbattues() == NOMBRE_DE_QUILLES;
	}

	int quillesDebout() {
		return NOMBRE_DE_QUILLES - quillesAbattues();
	}

	/** total des quilles abattues pendant ce tour */
	int quillesAbattues() {
		return quillesDesLancers(lancers.size());
	}

	int nombreDeLancers() {
		return lancers.size();
	}

	int getNumero() {
		return numero;
	}

	Tour getSuivant() {
		return suivant;
	}

	int score() {
		if (estStrike()) {
			return quillesAbattues() + suivant.quillesDesProchainsLancers(2);
		}
		if (estSpare()) {
			return quillesAbattues() + suivant.quillesDesProchainsLancers(1);
		}
		return quillesAbattues();
	}


	int quillesDesProchainsLancers(int nombre) {
		int quilles = quillesDesLancers(nombre);
		if (suivant != null && estStrike() && nombre > 1) {
			quilles += suivant.quillesDesProchainsLancers(nombre - 1);
		}
		return quilles;
	}

	private int quillesDesLancers(int nombre) {
		return lancers.stream().limit(nombre).mapToInt(Integer::intValue).sum();
	}
}
