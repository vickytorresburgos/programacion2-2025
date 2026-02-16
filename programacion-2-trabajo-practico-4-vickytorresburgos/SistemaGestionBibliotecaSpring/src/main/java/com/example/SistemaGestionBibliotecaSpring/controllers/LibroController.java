package com.example.SistemaGestionBibliotecaSpring.controllers;

import com.example.SistemaGestionBibliotecaSpring.exceptions.LibroNoEncontradoException;
import com.example.SistemaGestionBibliotecaSpring.models.Libro;
import com.example.SistemaGestionBibliotecaSpring.services.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    /**
     * Endpoint para obtener un libro por su ISBN.
     *
     * @param isbn El ISBN del libro que se desea buscar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity que contiene el objeto Libro si se encuentra, o un estado 404 Not Found si no existe.
     */
    @GetMapping("/{isbn}")
    public ResponseEntity<Libro> findByISBN(@PathVariable String isbn) {
        try{
            Libro libro = libroService.findByISBN(isbn);
            return ResponseEntity.ok(libro);
        } catch (LibroNoEncontradoException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    /**
     * Endpoint para obtener todos los libros.
     *
     * @return Un ResponseEntity que contiene una lista de todos los objetos Libro almacenados. Siempre retorna un estado 200 OK.
     */
    @GetMapping
    public ResponseEntity<List<Libro>> findAll() {
        return ResponseEntity.ok(libroService.findAll());
    }

    /**
     * Endpoint para guardar un nuevo libro.
     *
     * @param libro El objeto Libro que se desea guardar. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Libro guardado y un estado 201 Created, indicando que el recurso se creó exitosamente.
     */
    @PostMapping
    public ResponseEntity<Libro> save(@RequestBody Libro libro) {
        return ResponseEntity.status(201).body(libroService.save(libro));
    }

    /**
     * Endpoint para eliminar un libro por su ID.
     *
     * @param id El ID del libro que se desea eliminar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity con un estado 204 No Content si la eliminación fue exitosa, o un estado 404 Not Found si el libro con ese ID no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            libroService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (LibroNoEncontradoException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Endpoint para actualizar la información de un libro existente.
     *
     * @param id    El ID del libro que se desea actualizar. Este parámetro se extrae de la URL.
     * @param libro El objeto Libro con la información actualizada. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Libro actualizado si la actualización fue exitosa, o un estado 404 Not Found si el libro con ese ID no existe.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Libro> update(@PathVariable Long id, @RequestBody Libro libro) {
        try {
            return ResponseEntity.ok(libroService.update(id, libro));
        } catch (LibroNoEncontradoException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

}
