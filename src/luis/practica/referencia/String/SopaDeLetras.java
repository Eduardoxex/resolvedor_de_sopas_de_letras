package luis.practica.referencia.String;

public class SopaDeLetras {

	private final String[] board;
	private final int filas;
	private final int columnas;

	public SopaDeLetras(int filas, int columnas, String[] board) {
		this.filas = filas;
		this.columnas = columnas;
		this.board = board;
	}

	public Rango buscar(String palabra) {
		int[][] direcciones = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { 1, 1 }, { 1, -1 }, { -1, 1 }, { -1, -1 } };

		for (int f = 0; f < filas; f++) {
			for (int c = 0; c < columnas; c++) {

				for (int[] d : direcciones) {

					int df = d[0];
					int dc = d[1];

					int ff = f;
					int cc = c;

					int index;

					for (index = 0; index < palabra.length(); index++) {

						if (ff < 0 || ff >= filas || cc < 0 || cc >= columnas)
							break;

						if (board[ff].charAt(cc) != palabra.charAt(index))
							break;

						ff += df;
						cc += dc;
					}

					if (index == palabra.length()) {
						ff -= df;
						cc -= dc;

						return new Rango(new Coordenada(f, c), new Coordenada(ff, cc));
					}
				}
			}
		}
		return null;

	}
}
