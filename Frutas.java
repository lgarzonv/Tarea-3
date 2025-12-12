public class Frutas {

	int peso;
	int energia;
	int contAgua;
	String fruta;
	String color;

	Frutas(int peso, int energia, int contAgua, String fruta, String color) {
        	this.peso = peso;
        	this.energia = energia;
        	this.contAgua = contAgua;
        	this.fruta = fruta;
        	this.color = color;
	}
    

	public void comer(int mordida){
		while (peso > 0) {
        		peso = peso - mordida;

        		if (peso < mordida){
				peso = 0;
				System.out.println("Se me acabó " + fruta + "Ya me llené :)");
			} 

        		System.out.println("Me estoy comiendo " + fruta + ". Me quedan " + peso + " gramos de fruta :)");	
		}
	}
}
