package com.evaluacion.Model;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "profesional")
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String especialidad;

    @Column(name = "horario_disponible")
    private LocalDateTime horarioDisponible;

    // Relaciones
    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "profesional")
    private List<Cita> citas;

	public Profesional() {
		
	}

	public Profesional(Integer id, String especialidad, LocalDateTime horarioDisponible, Usuario usuario,
			List<Cita> citas) {
		super();
		this.id = id;
		this.especialidad = especialidad;
		this.horarioDisponible = horarioDisponible;
		this.usuario = usuario;
		this.citas = citas;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public LocalDateTime getHorarioDisponible() {
		return horarioDisponible;
	}

	public void setHorarioDisponible(LocalDateTime horarioDisponible) {
		this.horarioDisponible = horarioDisponible;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<Cita> getCitas() {
		return citas;
	}

	public void setCitas(List<Cita> citas) {
		this.citas = citas;
	}

	@Override
	public String toString() {
		return "Profesional [id=" + id + ", especialidad=" + especialidad + ", horarioDisponible=" + horarioDisponible
				+ ", usuario=" + usuario + ", citas=" + citas + "]";
	}

	
   
}
