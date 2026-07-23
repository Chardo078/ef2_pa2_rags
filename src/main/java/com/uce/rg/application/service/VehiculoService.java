package com.uce.rg.application.service;

import java.util.List;

import com.uce.rg.application.interceptors.Auditoria;
import com.uce.rg.domain.model.Vehiculo;
import com.uce.rg.infraestructure.repository.VehiculoRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepositoryImpl;
@Auditoria
    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepositoryImpl.persist(vehiculo);
    }
@Auditoria
    public void actualizar (Vehiculo vehiculo){
        this.vehiculoRepositoryImpl.getEntityManager().merge(vehiculo);
    }
@Auditoria
    public Vehiculo seleccionarPorId (Integer id){

       return  this.vehiculoRepositoryImpl.findById(id);
    }
@Auditoria
    public List<Vehiculo> buscarPorPlaca(String placa)
    {
        return this.vehiculoRepositoryImpl.find("placa", placa).list();
    }
@Auditoria
    public void borrar(Integer id){
        this.vehiculoRepositoryImpl.delete(this.seleccionarPorId(id));
    }

}
