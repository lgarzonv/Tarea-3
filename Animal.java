public class Animal {

	String tipo;
	String nombre;
	int energiaActual;
	int energiaNecesaria;

	Animal(String tipo, String nombre, int energiaActual, int energiaNecesaria){
        	this.tipo = tipo;
        	this.nombre = nombre;
       		this.energiaActual = energiaActual;
       		this.energiaNecesaria = energiaNecesaria;
    	}
	
	public void recuperarEnergia(Frutas fruta){
		System.out.println("El animal es un " + tipo + " y se llama " + nombre);
		if(energiaActual>=energiaNecesaria){
			System.out.println(nombre + " ya tiene suficiente energía.");
		}else{
			int energiaFaltante= energiaNecesaria-energiaActual;
			System.out.println(nombre + " No tiene energía :(");
			System.out.println(nombre + " Procede a comer");
			int frutasComidas=0;
			for (int i=1;energiaActual<energiaNecesaria; i++){
				energiaActual=energiaActual+fruta.energia;
				frutasComidas=i;
				System.out.println("Se comió"+ frutasComidas+ ". Energía actual: " + energiaActual);
			}
		}
		System.out.println("\n" + nombre + " ya recuperó su energía");
	}

}
