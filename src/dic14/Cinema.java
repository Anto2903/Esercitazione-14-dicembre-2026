package dic14;

import java.util.Scanner;

public class Cinema {

    Scanner input = new Scanner(System.in);
    
    public final int CAPIENZA_SX  = 100;
    public final int CAPIENZA_CX = 100;
    public final int CAPIENZA_DX = 100;

    private int sinistra;
    private int centrale;
    private int destra;

    private int spettatori;
    private int biglietti;

    // Setter degli spettatori
    public void setSpettatori(int spettatori) {
    	
    	boolean ancora = true;
    	
    	do {
    		
    		if (spettatori >= 0 && spettatori <= CAPIENZA_SX + CAPIENZA_CX + CAPIENZA_DX) {
    			this.spettatori = spettatori;
    			ancora = false;
    		} else {
    			System.out.println("Il numero di spettatori ha superato la capienza massima");
    			spettatori = input.nextInt();
    		}
    		
    	} while(ancora);
       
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
    public void setSinistra(int sinistra) {
        this.sinistra= sinistra;
    }

    // Getter della zona sinistra
    public int getSinistra() {
        return sinistra;
    }

    // Setter della zona centrale
    public void setCentrale(int centrale) {
        this.centrale = centrale;
    }

    // Getter della zona centrale
    public int getCentrale() {
        return centrale;
    }

    // Setter della zona destra
    public void setDestra(int destra) {
        this.destra = destra;
    }

    // Getter della zona destra
    public int getDestra() {
        return destra;
    }
    
    // Metodo per distribuire i biglietti
    public void distribuisciBiglietti() {
    	
        for (int i = 1; i <= getSpettatori(); i++) {

            if (i % 3 == 2) {

            	if (getSinistra() < CAPIENZA_SX) {
            		sinistra++;
            	} else {
            		System.out.println("Posti a sedere non sufficienti!");
            	}
              
            } else if (i % 3 == 1) {

              if (getCentrale() < CAPIENZA_CX) {
            	  centrale++;
              } else {
            	  System.out.println("Posti a sedere non sufficienti!");
              }
              
            } else {

              if (getDestra() < CAPIENZA_DX) {
            	  destra++;
              } else {
            	  System.out.println("Posti a sedere non sufficienti!");
              }
              
            }
        }
    }

   
    // Metodo per stampare il riepilogo
    public void stampaRiepilogo() {
    	
    	System.out.print("Zona sinistra: ");

        for (int i = 1; i <= getSpettatori(); i++) {
            if (i % 3 == 2) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.print("Zona centrale: ");

        for (int i = 1; i <= getSpettatori(); i++) {
            if (i % 3 == 1) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.print("Zona destra: ");

        for (int i = 1; i <= getSpettatori(); i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.println("Assegnati "
                + getSinistra() + " posti a sinistra, "
                + getCentrale() + " posti al centro, "
                + getDestra() + " posti a destra;");

        System.out.println("totale "
                + getSpettatori() + " spettatori.");
    }
}