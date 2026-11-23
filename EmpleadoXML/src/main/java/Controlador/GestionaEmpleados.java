package Controlador;

import java.util.ArrayList;

import Modelo.Empleado;
import Modelo.Puesto;

import Utiles.XmlDomEmpleados;

public class GestionaEmpleados {
	
	public static String rutaResources = "src//main//resources";

	public static void main(String[] args) {
			
		XmlDomEmpleados ut = new XmlDomEmpleados();

		ArrayList<Empleado> empleados = new ArrayList<Empleado>();
		Puesto p = new Puesto("Comercial", "Departamento de coches", 30000);

		Empleado empleado1 = new Empleado("Antonio Lobato", "Coches.com", p);
		Empleado empleado2 = new Empleado("Carlos Sainz", "Coches.com", p);
		Empleado empleado3 = new Empleado("Fernando Alonso", "Coches.com", p);
		Empleado empleado4 = new Empleado("Pedro de la Rosa", "Coches.com", p);
		Empleado empleado5 = new Empleado("Nira Juanco", "Coches.com", p);

		empleados.add(empleado1);
		empleados.add(empleado2);
		empleados.add(empleado3);
		empleados.add(empleado4);
		empleados.add(empleado5);
		
		ut.escribeEmpleadoEnXML("empleado", empleado5);
		ut.escribeEmpleadosEnXML("Empleados", empleados);
		
		
	}
	
	
}
