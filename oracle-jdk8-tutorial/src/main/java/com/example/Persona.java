
package com.example;

/**/

public class Persona extends Object {

	/*
	 * Existen 4 modificadores de acceso, para los miembros de una clase
	 * (propiedades y los metodos)
	 * 
	 * 1- Prvado del paquete (package private) o (default)(por defecto 2- Privado
	 * (private) 3- Publico (public) 4- Protegido (protected)
	 */

	String nombre = "Susana de las Mercedez";

	/*
	 * Al elemento que es privado solamente se puedes acceder desde la misma clase,
	 * es decir no se puedes acceder a un elemento privado ni atravez de una
	 * instanciau objetode una clase bien diseñada es aquella que tienes todas su
	 * propiedades o campo privado ¿como acceder desde fuera de una clase a un
	 * elemento8propiedad o campo privado) la repuesta ala anterior interrogantees
	 * :mediante matodo publicodenominados getters (para leer el valor de la
	 * propiedad)and setters
	 */

	private String primerApellido = "Mtnez";

	/*
	 * A continuacion escribimos, manualmente,metodo gettes and setters para la
	 * propiedad primerapellido
	 */
	// metodo publico getter
	// metodo publico getter

	public String getPrimerApellido() {
		/*
		 * this es una palabra reservada que es una referencia al objeto actual, al
		 * objeto en curso
		 */
		return this.primerApellido;
	}

	/*
	 * A continuacion escribimos, manualmente, metodos getters and setters para la
	 * propiedad primerApellido
	 */

	// metodo publico getter
	/*
	 * A continuacion escribimos, manualmente, metodos getters and setters para la
	 * propiedad primerApellido
	 */

	// metodo publico getter

	// metodo publico setter, que no devuelve nada (void) y recibe como parametro
	// el valor, o el dato, que queremos asignar a la variable privada

	public void setPrimerApellido(String primerApellido) {

		
	this.primerApellido = primerApellido;
	
	
	}{
		
	
	}

	double estatura = 1.75;
	
	int totalCoches = 2;
	Genero genero;

}
