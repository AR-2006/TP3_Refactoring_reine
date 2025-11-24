package tp3;

public class OrderApp {

	public static void main(String[] args) {
		
		
		// calcul le prix total avec taxe pour le deuxieme client 
		   String n1 = "Alice"; 
	        double p1 = 10; 
	        int q1 = 2; 
	        double t1 = p1 * q1 + p1 * q1 * 0.2; 
	        
	    // calcul le prix total avec taxe pour le deuxieme client 
	        String n2 = "Bob"; 
	        double p2 = 15; 
	        int q2 = 1; 
	        double t2 = p2 * q2 + p2 * q2 * 0.2; 
	        
	        
	   // affichage  
	        
	        System.out.println("Client : " + n1); 
	        System.out.println("Prix HT : " + p1); 
	        System.out.println("Quantité : " + q1); 
	        System.out.println("Total TTC : " + t1); 
	 
	        System.out.println("------------------------"); 
	 
	        System.out.println("Client : " + n2); 
	        System.out.println("Prix HT : " + p2); 
	        System.out.println("Quantité : " + q2); 
	        System.out.println("Total TTC : " + t2); 
	 
	        System.out.println("------------------------"); 
	        
	     // Vérifie le total des achats (t1 + t2) et affiche le type de réduction applicable :
	     // - Si le total > 30, affichage "Réduction !"
	     // - Si le total est > 20 mais ≤ 30, affichage "Petite réduction !"
	     // - Sinon, affichage "Pas de réduction."
	        
	        if (t1 + t2 > 30) { 
	            System.out.println("Réduction !"); 
	        } else { 
	            if (t1 + t2 > 20) { 
	                System.out.println("Petite réduction !"); 
	            } else { 
	                System.out.println("Pas de réduction."); 
	            } 
	        } 
	    } 
	}


