package dic14;

import java.util.Scanner;

public class BotteghinoTest {

	public static void main(String[] args) {
		Botteghino mioBotteghino = new Botteghino();
		Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il numero di spettatori:");
        int numero = input.nextInt();

        mioBotteghino.setSpettatori(numero);

        // Distribuzione automatica dei biglietti
        mioBotteghino.distribuisciBiglietti();

        // Stampa riepilogo
        mioBotteghino.stampaRiepilogo();

        input.close();
        System.exit(0);
    }
	
}
