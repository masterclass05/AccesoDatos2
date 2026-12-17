package Controlador;

import com.mongodb.client.MongoDatabase;

import Config.MongoDBConexion;

public class GestionaSorayaDB {
	public static void main(String[] args) {
		MongoDBConexion conexion = new MongoDBConexion();
		MongoDatabase db= conexion.getDb();	
//TODO Aquí creamos los diferentes servicios a partir del objeto db	
	}
}
