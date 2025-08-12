package somaT_naturais;

public class somatoriaNaturais {

	public static void main(String [] args) {
		
		int n = 5;
		
		System.out.println("A somatória de 1 até N é de: " + somaTfunc(n));
		
	}
	
	public static int somaTfunc(int n) {
		
		// a condição de parada é o primeiro if, quando o N for igual a 1
		if (n <= 1) {
			return n;
		} else {
			// a chamada dos passos foi feita com a recursividade da soma do n pela própria função que se subtrai
			return n + somaTfunc(n - 1);
		}
	}	
}
