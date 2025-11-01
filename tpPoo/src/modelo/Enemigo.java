package modelo;

public class Enemigo {
	private int x, y;
	private int ancho, alto;
	private int velocidadX;
	
	public Enemigo(int x, int y) {
		this.x = x;
		this.y = y;
		this.ancho = 40;
		this.alto = 20;
		this.velocidadX = 4; //velocidad horizontal
	}
	
	public void mover(int anchoPantalla) {
		x+= velocidadX;
		//cuando toca los bordes, cambia de direccion
		if(x <= 0 || x+ ancho >= anchoPantalla) {
			velocidadX = -velocidadX;
		}
	}
	
	public int getX() { return x; }
	public int getY() { return y; }
	public int getAncho() {return ancho; }
	public int getAlto() {return alto; }
	
}
