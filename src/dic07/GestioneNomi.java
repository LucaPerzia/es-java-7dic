package dic07;

import java.util.Scanner;

import java.util.ArrayList;

public class GestioneNomi {
	   ArrayList<String> nomi = new ArrayList<String>(); 
	   //popolo l'arrayList
	 public void popolaLista() {
		 nomi.add("Cillian Murphy");
		 nomi.add("Paul Anderson");
		 nomi.add("Joe Cole");
		 nomi.add("Sophie Rundle");
		 nomi.add("Helen McCroy");
		  
		 Scanner input = new Scanner(System.in);

		    System.out.print("Inserisci un attore (oppure stop): ");
		    String attore = input.nextLine();

		    while (!attore.equals("stop")) {

		        nomi.add(attore);

		        System.out.print("Inserisci un nuovo attore (oppure stop): ");
		        attore = input.nextLine();

		    }
		    input.close();
			
	 }
	 public void stampaNomi() {

		    for (String nome : nomi) {

		        System.out.println(nome);

		    }

		}
}
