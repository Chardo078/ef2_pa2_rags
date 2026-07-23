package com.uce.rg.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="ciudadano")
public class Ciudadano extends  PanacheEntityBase {

    @Id
    @SequenceGenerator(name="ciu_seq_gen",sequenceName="ciu_seq",allocationSize=1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE,generator="ciu_seq_gen")

@Column(name="ciu_id")
    private Integer id;

@Column(name="ciu_nombre")
    private String nombre;

@Column(name="ciu_apellido")
    private String apellido;

@Column(name="ciu_genero")
    private String genero;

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

public String getApellido() {
    return apellido;
}

public void setApellido(String apellido) {
    this.apellido = apellido;
}

public String getGenero() {
    return genero;
}

public void setGenero(String genero) {
    this.genero = genero;
}

@Override
public String toString() {
    return "Ciudadano [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", genero=" + genero + "]";
}

    

}
