package org.example.holamundo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private List<Libro> misLibros = new ArrayList<>();

    public LibroController() {
        misLibros.add(new Libro(1L, "El Quijote", "Cervantes"));
        misLibros.add(new Libro(2L, "1984", "George Orwell"));
    }

    @GetMapping
    public ResponseEntity<List<Libro>> listarTodo(){
        return ResponseEntity.ok(misLibros);
    }

    @PostMapping
    public ResponseEntity<Libro> guardar(@RequestBody Libro nuevoLibro) {
        misLibros.add(nuevoLibro);
        return new ResponseEntity<>(nuevoLibro, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro libroActualizado) {
        for (Libro l : misLibros) {
            if (l.getId().equals(id)) {
                l.setTitulo(libroActualizado.getTitulo());
                l.setAutor(libroActualizado.getAutor());
                return ResponseEntity.ok(l);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = misLibros.removeIf(l -> l.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

}
