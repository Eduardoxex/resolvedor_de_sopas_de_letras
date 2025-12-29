package luis.practica.referencia.String;

public class Rango {
	private Coordenada inicio;
	private Coordenada fin;

	public Rango(Coordenada inicio, Coordenada fin) {
		this.inicio = inicio;
		this.fin = fin;
	}

	 public Coordenada inicio() {
		 return this.inicio;
	 }
	 
	 public Coordenada fin() {
		 return this.fin;
	 }
	 
	 public boolean equals(Object obj) {
		 if(obj == this) return true;
		 
		 return obj instanceof Rango o 
				 && o.inicio.equals(this.inicio) 
				 && o.fin.equals(this.fin);
	 }
	 
	 public String toString() {
		 return String.format("%s - %s",this.inicio, this.fin);
	 }
}
