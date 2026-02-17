package org.example.holamundo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    // Ruta: http://localhost:8080/saludar?nombre=Juan
    @GetMapping("/saludar")
    public Saludo saludarPersonalizado(@RequestParam(defaultValue = "Invitado") String nombre)
    {
        return new Saludo("Bienvenido a la API", nombre);
    }


}
