package com.pelicula.play.web.contoller;

import com.pelicula.play.dominio.service.PeliculaPlayAISever;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController  {

     private final PeliculaPlayAISever aiSever;

     public HelloController(PeliculaPlayAISever aiSever) {
         this.aiSever = aiSever;
     }

    @GetMapping("/")
    public String hello(){
        return this.aiSever.generateGreetion();
    }
}
