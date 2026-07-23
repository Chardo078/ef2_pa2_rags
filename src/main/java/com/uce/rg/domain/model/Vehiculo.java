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
@Table(name="vehiculo")
public class Vehiculo extends  PanacheEntityBase{

    @Id
@SequenceGenerator(name="veh_seq_gen",sequenceName="veh_seq",allocationSize=1)
@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="veh_seq_gen")
    
@Column(name="veh_id")
private Integer id;


@Column(name="veh_placa")
    private  String placa;


public Integer getId() {
    return id;
}


public void setId(Integer id) {
    this.id = id;
}


public String getPlaca() {
    return placa;
}


public void setPlaca(String placa) {
    this.placa = placa;
}


@Override
public String toString() {
    return "Vehiculo [id=" + id + ", placa=" + placa + "]";
}


}


