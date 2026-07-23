package com.uce.rg.infraestructure.repository;

import com.uce.rg.domain.model.Ciudadano;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;


@Transactional
@ApplicationScoped
public class CiudadanoRepositoryImpl implements  PanacheRepositoryBase<Ciudadano, Integer>{

}
