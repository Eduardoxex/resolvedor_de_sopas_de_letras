package luis.practica.referencia.String;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestInt {

	@Test
	@DisplayName("")

	void coordenadaTest() {

		var unoTres = new Coordenada(1, 3);
		assertEquals(1, unoTres.hilera());
		assertEquals(3, unoTres.columna());

		var unoTress = new Coordenada(1, 3);
		assertEquals("(1, 3)", unoTress.toString());

		var unoTresss = new Coordenada(1, 3);
		var dosCuatro = unoTresss.desplazar(1, 1);
		assertEquals(2, dosCuatro.hilera());
		assertEquals(4, dosCuatro.columna());

	}

	@Test
	@DisplayName("")

	void rangoTest() {
		var ceroCeroUnoUno = new Rango(new Coordenada(0, 0), new Coordenada(1, 1));
		assertEquals("(0, 0) - (1, 1)", ceroCeroUnoUno.toString());
	}
	
	@Test
	@DisplayName("")
	void SopaDeLetrasTes() {
		final String[] sopa = {
			    "VBREEFISHRACHP",
			    "ANACROCODILEEB",
			    "AOSTRICHTEGRDA",
			    "IADDHCHEETAHGD",
			    "BHRODRAVENENEG",
			    "EYWDLSAMOLELHE",
			    "ARTPVPRCBOLROR",
			    "RHTOAAHCROWAGH",
			    "CCANNORIAZEBRA",
			    "HANYTAEKNINAWA"
			};
		
		var juego = new SopaDeLetras(10, 14, sopa);
		 assertEquals(new Rango(new Coordenada(0, 5), new Coordenada(0, 8)), juego.buscar("FISH"));
	
		 var juegos = new SopaDeLetras(10, 14, sopa);
		 var hedgehog = juegos.buscar("HEDGEHOG");
		 assertEquals(new Rango(new Coordenada(0, 12), new Coordenada(7, 12)), hedgehog);
	
		 var juegoss = new SopaDeLetras(10, 14, sopa);
		 var bat = juegoss.buscar("BAT");
		 assertEquals(new Rango(new Coordenada(0, 1), new Coordenada(2, 3)), bat);
	}
	

}
