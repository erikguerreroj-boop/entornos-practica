
public class HolaMundo {

	public static void main(String[] args) {
		System.out.println("Hola mundo, aplicación básica en Java funcionando.");
		int numero = (int) Math.random()*8;
		if ((numero / 2) == 0) {
			System.out.println("El número aleatorio es par");
		} else {
			System.out.println("El número aleatorio es impar");
		}

	}

}
