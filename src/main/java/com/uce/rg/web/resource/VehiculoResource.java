package com.uce.rg.web.resource;

import java.util.List;

import com.uce.rg.application.service.VehiculoService;
import com.uce.rg.domain.model.Vehiculo;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("vehiculo")
public class VehiculoResource {

    @Inject 
    private VehiculoService vService;

@Path("/guardar")
@POST

public void guardar(Vehiculo vehiculo){

    this.vService.guardar(vehiculo);
}

@Path("/actualizar")
@PUT
public void actualizar(Vehiculo vehiculo){
    this.vService.actualizar(vehiculo);
}

@Path("/porId/{id}")
@GET
public Vehiculo buscarPorId(@PathParam("id")Integer id){
    return  this.vService.seleccionarPorId(id);
}

@Path("/porPlaca/{placa}")
@GET
public List<Vehiculo> buscarPorPlaca(@PathParam("placa")String placa){

    return  this.vService.buscarPorPlaca(placa);
}

@Path("/borrar/{id}")
@DELETE

public void borrar(@PathParam("id")Integer id){
    this.vService.borrar(id);
}
}
