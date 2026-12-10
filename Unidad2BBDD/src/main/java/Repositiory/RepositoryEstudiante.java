package Repositiory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Ejercicio1.Estudiante;
import config.ConexionBD;

public class RepositoryEstudiante implements IRepositoryEstudiante{
	
	public void findAll() {
		
	}
	
	  public void save(Estudiante e) throws Exception {
		    String sql = "INSERT INTO estudiantes (nombre, edad)"
		               + " VALUES (?, ?)";
		    Connection con = null;
		    PreparedStatement ps = null;
		    try {
		      con = ConexionBD.getConnection();
		      ps = con.prepareStatement(sql);
		      ps.setString(1, e.getNombre());
		      ps.setInt(2, e.getEdad());
		      ps.executeUpdate();
		    } catch (SQLException exce) {
		      throw new Exception("Error al guardar", exce);
		    } finally {

		    }
		  }

}