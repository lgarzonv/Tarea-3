public class CombinPermut{
	public static int factorial(int n){
		int resultado=1;
		for (int i=1; i<=n; i++){
			resultado=resultado*i;	
		}
		return resultado;
	}
	public static void main(String args[]){
		int n=5;
		int k=2;
		int permut=(factorial(n)/factorial(n-k));
		int combi=(factorial(n))/(factorial(k)*factorial(n-k));
		System.out.println("Combinación C(n,k) = "+ combi);
		System.out.println("Permutación P(n,k) = "+ permut);
	}
}