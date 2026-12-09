package dic07;

public class TavolaPitagorica {
	
	public void mostraTavola() {
		
		for(int riga=1; riga<=10; riga++) {
			for(int colonna=1; colonna<=10; colonna++) {
				int risultato=riga*colonna;
				if(risultato<10) {
					System.out.print("  "+risultato+" ");
				}else if(risultato<100) {
					System.out.print(" "+risultato+" ");
					}else {
						System.out.print(risultato+" ");
				}
			}System.out.println();
		}
	}

}
