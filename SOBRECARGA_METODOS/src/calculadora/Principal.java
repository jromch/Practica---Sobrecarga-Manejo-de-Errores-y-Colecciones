package calculadora;

public class Principal {

	public static void main(String[] args)
	{
		//Creamos un objeto de la clase Calculadora
		
		Calculadora calc = new Calculadora();
		
		//Llamamos al metodo sumar con dos enteros
		
		int resultado1 = calc.sumar(5,3);
		System.out.println("Suma de dos enteros (5+3): " + resultado1);
		
		//Llamamos al metodo sumar con tres enteros
		
		int resultado2 = calc.sumar(2, 4, 6);
		System.out.println("Suma de tres enteros (2 + 4 + 6): " + resultado2);
		
		//Llamamos al metodo sumar con dos doubles
		
		double resultado3 = calc.sumar (2.5 , 3.7);
		System.out.println("Suma de dos doubles (2.5 + 3.7): " + resultado3);
	}
}