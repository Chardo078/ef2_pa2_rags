package com.uce.rg.web.resource;

import com.uce.rg.application.service.CiudadanoService;
import com.uce.rg.domain.model.Ciudadano;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/ciudadano")
public class CiudadanoResource {


    @Inject
    private CiudadanoService cs;



    @Path("/guardar")
@POST
public void guardar (Ciudadano ciudadano)
{
    this.cs.guardar(ciudadano);
}


}
