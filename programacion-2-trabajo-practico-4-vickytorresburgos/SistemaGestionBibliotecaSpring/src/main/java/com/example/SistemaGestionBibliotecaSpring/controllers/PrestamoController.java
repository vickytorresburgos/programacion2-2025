package com.example.SistemaGestionBibliotecaSpring.controllers;

import com.example.SistemaGestionBibliotecaSpring.exceptions.PrestamoNoEncontradoException;
import com.example.SistemaGestionBibliotecaSpring.models.Libro;
import com.example.SistemaGestionBibliotecaSpring.models.Prestamo;
import com.example.SistemaGestionBibliotecaSpring.models.Usuario;
import com.example.SistemaGestionBibliotecaSpring.services.PrestamoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoservice) {
        this.prestamoService = prestamoservice;
    }

    /**
     * Endpoint para registrar un nuevo préstamo.
     *
     * @param prestamo El objeto Prestamo que se desea guardar. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Prestamo guardado y un estado 201 Created, indicando que el recurso se creó exitosamente.
     */
    @PostMapping
    public ResponseEntity<Prestamo> save(@RequestBody Prestamo prestamo) {
        Prestamo nuevoPrestamo = prestamoService.save(prestamo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPrestamo);
    }

    /**
     * Endpoint para actualizar la información de un préstamo existente.
     *
     * @param prestamo El objeto Prestamo con la información actualizada. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Prestamo actualizado y un estado 200 OK.
     */
    @PutMapping
    public ResponseEntity<Prestamo> update(@RequestBody Prestamo prestamo) {
        Prestamo prestamoActualizado = prestamoService.update(prestamo);
        return ResponseEntity.ok(prestamoActualizado);
    }

    /**
     * Endpoint para obtener un préstamo por su ID.
     *
     * @param id El ID del préstamo que se desea buscar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity que contiene el objeto Prestamo si se encuentra, o lanza una excepción PrestamoNoEncontradoException si no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> findById(@PathVariable Long id) {
        return prestamoService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new PrestamoNoEncontradoException(id));
    }

    /**
     * Endpoint para obtener todos los préstamos.
     *
     * @return Un ResponseEntity que contiene una lista de todos los objetos Prestamo almacenados. Siempre retorna un estado 200 OK.
     */
    @GetMapping
    public ResponseEntity<List<Prestamo>> findAll() {
        return ResponseEntity.ok(prestamoService.findAll());
    }

    /**
     * Endpoint para buscar préstamos asociados a un libro específico.
     *
     * @param libro El objeto Libro por el cual se desean buscar préstamos. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Prestamo si se encuentra un préstamo para el libro, o un estado 404 Not Found si no existe.
     */
    @PostMapping("/por-libro")
    public ResponseEntity<Prestamo> findByLibro(@RequestBody Libro libro) {
        return prestamoService.findByLibro(libro)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para buscar préstamos asociados a un usuario específico.
     *
     * @param usuario El objeto Usuario por el cual se desean buscar préstamos. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Prestamo si se encuentra un préstamo para el usuario, o un estado 404 Not Found si no existe.
     */
    @PostMapping("/por-usuario")
    public ResponseEntity<Prestamo> findByUsuario(@RequestBody Usuario usuario) {
        return prestamoService.findByUsuario(usuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para eliminar un préstamo por su ID.
     *
     * @param id El ID del préstamo que se desea eliminar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity con un estado 204 No Content si la eliminación fue exitosa.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        prestamoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
