package bowling;

/**
 * Le dixieme tour
 */
class DernierTour extends Tour {

	DernierTour(int numero) {
		super(numero, null);
	}

	@Override
	boolean estTermine() {
		boolean sansBonus = nombreDeLancers() == 2
				&& quillesAbattues() < NOMBRE_DE_QUILLES;
		return sansBonus || nombreDeLancers() == 3;
	}

	@Override
	int quillesDebout() {
		int debout = NOMBRE_DE_QUILLES;
		for (int quilles : lancers) {
			debout -= quilles;
			if (debout == 0) { // on relève les quilles
				debout = NOMBRE_DE_QUILLES;
			}
		}
		return debout;
	}

	@Override
	int score() {
		return quillesAbattues();
	}
}
