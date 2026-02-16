package com.example.SistemaGestionBibliotecaSpring.controllers;

import com.example.SistemaGestionBibliotecaSpring.models.Usuario;
import com.example.SistemaGestionBibliotecaSpring.services.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Endpoint para registrar un nuevo usuario.
     *
     * @param usuario El objeto Usuario que se desea guardar. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Usuario guardado y un estado 201 Created, indicando que el recurso se creó exitosamente.
     */
    @PostMapping
    public ResponseEntity<Usuario> save(@RequestBody Usuario usuario) {
        return ResponseEntity.status(201).body(usuarioService.save(usuario));
    }

    /**
     * Endpoint para actualizar la información de un usuario existente.
     *
     * @param id      El ID del usuario que se desea actualizar. Este parámetro se extrae de la URL.
     * @param usuario El objeto Usuario con la información actualizada. Este objeto se recibe en el cuerpo de la petición (formato JSON).
     * @return Un ResponseEntity que contiene el objeto Usuario actualizado y un estado 200 OK si la actualización fue exitosa,
     * o un estado 404 Not Found si el usuario con ese ID no existe.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> update(@PathVariable Long id, @RequestBody Usuario usuario) {
        try {
            return ResponseEntity.ok(usuarioService.update(id, usuario));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    /**
     * Endpoint para obtener un usuario por su ID.
     *
     * @param id El ID del usuario que se desea buscar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity que contiene el objeto Usuario si se encuentra y un estado 200 OK.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> findById(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.findById(id));
    }

    /**
     * Endpoint para obtener un usuario por su nombre.
     *
     * @param nombre El nombre del usuario que se desea buscar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity que contiene el objeto Usuario si se encuentra y un estado 200 OK,
     * o un estado 404 Not Found si no se encuentra ningún usuario con ese nombre.
     */
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Usuario> findByNombre(@PathVariable String nombre) {
        try {
            return ResponseEntity.ok(usuarioService.findByNombre(nombre));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    /**
     * Endpoint para obtener todos los usuarios.
     *
     * @return Un ResponseEntity que contiene una lista de todos los objetos Usuario almacenados y un estado 200 OK.
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> findAll() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    /**
     * Endpoint para eliminar un usuario por su ID.
     *
     * @param id El ID del usuario que se desea eliminar. Este parámetro se extrae de la URL.
     * @return Un ResponseEntity con un estado 204 No Content si la eliminación fue exitosa,
     * o un estado 404 Not Found si el usuario con ese ID no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            usuarioService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
