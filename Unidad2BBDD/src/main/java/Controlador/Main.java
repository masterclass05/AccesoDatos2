package Controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import Ejercicio1.Estudiante;
import Repositiory.RepositoryEstudiante;
import config.ConexionBD;

public class Main {
	public static void main(String[] args) {
		Estudiante e = new Estudiante("Manuel",21);
		RepositoryEstudiante r = new RepositoryEstudiante();
		try {
			r.save(e);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}
