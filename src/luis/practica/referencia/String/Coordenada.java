package luis.practica.referencia.String;

public class Coordenada {
	private int hilera;
	private int columna;
	
	public Coordenada(int hilera, int columna) {
		this.hilera = hilera;
		this.columna = columna;
	}
	
	public int hilera() {
		
		return this.hilera;
	}
	
	public int columna() {
		return this.columna;
	}
	
	public Coordenada desplazar(int desplazamientoHilera, int desplazamientoColumna) {
		
		return new Coordenada((this.hilera + desplazamientoHilera), (this.columna + desplazamientoColumna));
	}
	
	public boolean equals(Object obj) {
		if(obj == this)	return true;
		
		return obj instanceof Coordenada o && o.hilera == this.hilera && o.columna == this.columna;
	
		
		
	}
	
	public String toString() {
		return String.format("(%d, %d)" ,this.hilera, this.columna);
	}

}
