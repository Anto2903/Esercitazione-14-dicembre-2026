package dic14;

import java.util.Scanner;

public class Botteghino {

    Scanner input = new Scanner(System.in);

    private int[] sinistra = new int[100];
    private int[] centrale = new int[100];
    private int[] destra = new int[100];

    private int spettatori;
    private int biglietti;

    // Setter degli spettatori
    public void setSpettatori(int spettatori) {

        while (spettatori <= 0 || spettatori > 300) {

            System.out.println("Numero di spettatori non valido. Riprova:");
            spettatori = input.nextInt();
        }

        this.spettatori = spettatori;
    }

    // Getter degli spettatori
    public int getSpettatori() {
        return spettatori;
    }

    // Setter dei biglietti
    public void setBiglietti(int biglietti) {
        this.biglietti = biglietti;
    }

    // Getter dei biglietti
    public int getBiglietti() {
        return biglietti;
    }

    // Setter della zona sinistra
    public void setSinistra(int sinistra, int posizione) {
        this.sinistra[posizione] = sinistra;
    }

    // Getter della zona sinistra
    public int[] getSinistra() {
        return sinistra;
    }

    // Setter della zona centrale
    public void setCentrale(int centrale, int posizione) {
        this.centrale[posizione] = centrale;
    }

    // Getter della zona centrale
    public int[] getCentrale() {
        return centrale;
    }

    // Setter della zona destra
    public void setDestra(int destra, int posizione) {
        this.destra[posizione] = destra;
    }

    // Getter della zona destra
    public int[] getDestra() {
        return destra;
    }

    // Metodo per distribuire i biglietti
    public void distribuisciBiglietti() {

        int posSinistra = 0;
        int posCentrale = 0;
        int posDestra = 0;

        for (int i = 1; i <= getSpettatori(); i++) {

            biglietti = i;

            if (i % 3 == 1) {

                setSinistra(getBiglietti(), posSinistra);
                posSinistra++;

            } else if (i % 3 == 2) {

                setCentrale(getBiglietti(), posCentrale);
                posCentrale++;

            } else {

                setDestra(getBiglietti(), posDestra);
                posDestra++;
            }
        }
    }

    // Metodo per stampare il riepilogo
    public void stampaRiepilogo() {

        System.out.print("Zona sinistra: ");

        for (int i = 0; i < getSinistra().length; i++) {
            if (sinistra[i] != 0) {
                System.out.print(sinistra[i] + " ");
            }
        }

        System.out.println();

        System.out.print("Zona centrale: ");

        for (int i = 0; i < getCentrale().length; i++) {
            if (centrale[i] != 0) {
                System.out.print(centrale[i] + " ");
            }
        }

        System.out.println();

        System.out.print("Zona destra: ");

        for (int i = 0; i < getDestra().length; i++) {
            if (destra[i] != 0) {
                System.out.print(destra[i] + " ");
            }
        }

        System.out.println();

        System.out.println("Assegnati " + ((getSpettatori() + 2) / 3)
                + " posti a sinistra, "
                + ((getSpettatori() + 1) / 3)
                + " posti al centro, "
                + (getSpettatori() / 3) + " posti a destra.");

        System.out.println("Totale " + getSpettatori() + " spettatori.");
    }
}
