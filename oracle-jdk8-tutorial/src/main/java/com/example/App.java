/*el alcanse o ambito (SCOPE)DE LOS ELEMENTO DE UNA CLASE,QUE TAMBIEN SE LE LLAMA
 * LOS MIEMBRO DE UNA CLASE,QUE PUEDEN TANTO LOS CAMPO,VARIABLE MIEMBRO,PROPIEDADES
 * O ATRIBUTODE LA CLASE,COMO LO METODO O FUNCIONES MIEMBRO DE LA CLASE, solamente pueden existir enel plano de la clase o en el plano de la instancia
 * ¿que quiere decirque un elemento vive en el plano de una instancia
 * quiere decir para el elemento exista tiene que ser a travez de un objetoo  una instancia de la clase que lo contiene
 * ¿que quiere decir,que un elemento vive en el plano de la clase?
 * quiere decir que no hace falta crear un objeto,o instancia de la clase que lo contienepara que el elemento tenga vida
 * ¿como distinguir un elemento (variable o metodo)para saber cula es el que existe
 * rta.por el modificador static que llevaria adelante si se trata de de un elemento que vive en el plano de la clase,y de lo contrario, es decir si viviera en el plano de la instancia no llebaria delante del modificador statac*/


package com.example;

public class App {
//la variable siguiente es una variable de la instancia
	int variable1 = 5;
	// la siguiente variable es de clase porque lleva delanteel modificador static
	static double salario =3500.;
			
	public static void main(String[] args) {
// imprimir el valor de la variable,ocampo de la clase,variable1
	//	Etudiante estudiante1 = new Estudiante();
	App app =new App();
	
	
	System.out.println(app.variable1);
	//el codigo anterior esta bien pero es exesivo,porque declara una variable
		
//para solamente utilisarla una sola vez es una mala practica de programacion
	
	System.out.println();
	
	/* A la variable salario puedo acceder sin hacer nada en absoluto, porque 
	* es static y desde un metodo static, como es el metodo main puede acceder a
	* la misma sin ningun codigo adicional */
	/* ¿Como acceder a una variable static que esta declarada en otra clase, como
	* podria ser la clase Persona? 
	* 
	* Utilizando el nombre de la clase como prefijo
	* 
	* Y para ejemplificar sopongamos que tenemos una variable, que es una constante,
	* en la clase parsona, para que todas las personas creadas sean del mismo pais */
	Persona persona1 = new Persona();
	System.out.println(persona1.getPrimerApellido());
	
	// Cambiar el valor de la variable primerApellido, que es privada

	persona1.setPrimerApellido("Machado");

	// Comprobando que el valor de la variable primerApellido ha sido cambiado
	System.out.println(persona1.getPrimerApellido());
	
	
	
	}

	
	
}
