package com.evaluacion.Model;


import java.sql.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombre;
	private String email;
	private String pasword;
	private String telefono;
	private Date fecha_registro;
	
	
	// Relaciones
    @OneToMany(mappedBy = "usuario")
    private List<Cita> citas;

    @OneToOne(mappedBy = "usuario")
    private Profesional profesional;

	// Constructor vacio
	public Usuario() {

	}

	// constructor con campos
	public Usuario(Integer id, String nombre, String email, String pasword, String telefono, Date fecha_registro) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.pasword = pasword;
		this.telefono = telefono;
		this.fecha_registro = fecha_registro;
	}

	// getters and setters
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasword() {
		return pasword;
	}

	public void setPasword(String pasword) {
		this.pasword = pasword;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public Date getFecha_registro() {
		return fecha_registro;
	}

	public void setFecha_registro(Date fecha_registro) {
		this.fecha_registro = fecha_registro;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", nombre=" + nombre + ", email=" + email + ", pasword=" + pasword + ", telefono="
				+ telefono + ", fecha_registro=" + fecha_registro + "]";
	}
	
	

}
