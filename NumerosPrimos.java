public class NumerosPrimos{
	public static void descomponer(int n){
		for (int i=2; i<=n; i++){
			while(n % i ==0){
				System.out.println(i);	
				n=n/i;
			}	
		}
	}
	public static void main(String args[]){
		int a=100;
		descomponer(a);
	}
}