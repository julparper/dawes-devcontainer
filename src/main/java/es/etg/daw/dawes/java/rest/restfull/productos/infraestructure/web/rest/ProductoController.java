package es.etg.daw.dawes.java.rest.restfull.productos.infraestructure.web.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/") 
public class ProductoController {
    
    @GetMapping 
    public List<String> allProductos(){

        List<String> lista = new ArrayList<>();
        lista.add("producto1");
        lista.add("producto2");
        lista.add("producto3");
        return lista;
    }
    
}
