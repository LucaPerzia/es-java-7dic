package dic07;

public class Fibonacci {
	public void mostraSequenza() {
		
	int attuale=1;
	int precedente=0;
	int prossimo;
	
	while(precedente<100) {
			System.out.print(precedente+" ");
			prossimo=precedente+attuale;
			precedente=attuale;
			attuale=prossimo;
			
		}
	}
}
