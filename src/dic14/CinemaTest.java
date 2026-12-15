package dic14;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		Cinema mioCinema = new Cinema();
		Scanner input = new Scanner(System.in);
		
		int numero;
		
		System.out.println("Inserisci il numero di spettatori:");
		numero = input.nextInt();
		
		mioCinema.setSpettatori(numero);
		
		mioCinema.distribuisciBiglietti();
		mioCinema.stampaRiepilogo();
		
		input.close();
		System.exit(0);
	}

}
