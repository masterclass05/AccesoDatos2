package Ejercicio1;

import java.util.List;

public class Estudiante {
	private int id;
	private String nombre;
	private int edad;
	private String email;
	private float nota_media;
	private Direccion direccion;
	private List<Score> scores;
	
	
	public Estudiante(String nombre, int edad, String email, float nota_media) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
		this.email = email;
		this.nota_media = nota_media;
	}


	public Estudiante(String nombre, int edad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
	}


	public Estudiante() {
		super();
		// TODO Auto-generated constructor stub
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public float getNota_media() {
		return nota_media;
	}


	public void setNota_media(float nota_media) {
		this.nota_media = nota_media;
	}


	@Override
	public String toString() {
		return "Estudiantes [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", email=" + email + ", nota_media="
				+ nota_media + "]";
	}
	
	
}
