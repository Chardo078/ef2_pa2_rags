package com.uce.rg.application.service;



import java.util.List;

import com.uce.rg.domain.model.Ciudadano;
import com.uce.rg.infraestructure.repository.CiudadanoRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Transactional
public class CiudadanoService {


@Inject
private CiudadanoRepositoryImpl cImpl;

public void guardar(Ciudadano ciudadano){
    this.cImpl.persist(ciudadano);


}

public void guardarParalelo(List<Ciudadano> lista){

    lista.parallelStream().forEach(ciudadanos-> {

        this.cImpl.persist(ciudadanos);
    }


    );



}}
