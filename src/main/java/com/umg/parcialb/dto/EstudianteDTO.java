package com.umg.parcialb.dto;

public class EstudianteDTO {
    private Integer idEstudiante;
    private Boolean estado;
    private String nombre;
    private String apellido;
    private String email;
    private String carrera;

    public EstudianteDTO() {
    }

    public EstudianteDTO(Integer idEstudiante, Boolean estado, String nombre, String apellido, String email, String carrera) {
        this.idEstudiante = idEstudiante;
        this.estado = estado;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.carrera = carrera;
    }

    public Integer getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Integer idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}
