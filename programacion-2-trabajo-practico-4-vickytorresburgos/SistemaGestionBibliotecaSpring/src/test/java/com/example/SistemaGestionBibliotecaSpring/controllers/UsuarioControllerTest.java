package com.example.SistemaGestionBibliotecaSpring.controllers;

import com.example.SistemaGestionBibliotecaSpring.enums.EstadoUsuario;
import com.example.SistemaGestionBibliotecaSpring.models.Usuario;
import com.example.SistemaGestionBibliotecaSpring.services.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void save() throws Exception {
        Usuario nuevo = new Usuario(null, "Vicky", "vicky@mail.com", EstadoUsuario.HABILITADO);
        Usuario guardado = new Usuario(1L, "Vicky", "vicky@mail.com", EstadoUsuario.HABILITADO);

        Mockito.when(usuarioService.save(any(Usuario.class))).thenReturn(guardado);

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(nuevo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Vicky"))
                .andExpect(jsonPath("$.email").value("vicky@mail.com"))
                .andExpect(jsonPath("$.estadoUsuario").value("HABILITADO"));
    }

    @Test
    void update_whenExists() throws Exception {
        Usuario actualizado = new Usuario(1L, "Victoria", "victoria@mail.com", EstadoUsuario.DESHABILITADO);

        Mockito.when(usuarioService.update(eq(1L), any(Usuario.class))).thenReturn(actualizado);

        mockMvc.perform(put("/api/usuarios/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(actualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Victoria"))
                .andExpect(jsonPath("$.email").value("victoria@mail.com"))
                .andExpect(jsonPath("$.estadoUsuario").value("DESHABILITADO"));
    }

    @Test
    void update_whenNotExists() throws Exception {
        Usuario usuario = new Usuario(1L, "Desconocido", "no@mail.com", EstadoUsuario.HABILITADO);

        Mockito.when(usuarioService.update(eq(1L), any(Usuario.class)))
                .thenThrow(new RuntimeException("Usuario no encontrado"));

        mockMvc.perform(put("/api/usuarios/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isNotFound());
    }

    @Test
    void findById() throws Exception {
        Usuario usuario = new Usuario(1L, "Mario", "mario@mail.com", EstadoUsuario.HABILITADO);
        Mockito.when(usuarioService.findById(1L)).thenReturn(usuario);

        mockMvc.perform(get("/api/usuarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Mario"))
                .andExpect(jsonPath("$.email").value("mario@mail.com"))
                .andExpect(jsonPath("$.estadoUsuario").value("HABILITADO"));
    }

    @Test
    void findByNombre_whenExists() throws Exception {
        Usuario usuario = new Usuario(2L, "Ana", "ana@mail.com", EstadoUsuario.HABILITADO);
        Mockito.when(usuarioService.findByNombre("Ana")).thenReturn(usuario);

        mockMvc.perform(get("/api/usuarios/nombre/Ana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana"))
                .andExpect(jsonPath("$.estadoUsuario").value("HABILITADO"));
    }

    @Test
    void findByNombre_whenNotExists() throws Exception {
        Mockito.when(usuarioService.findByNombre("Desconocido"))
                .thenThrow(new RuntimeException("No encontrado"));

        mockMvc.perform(get("/api/usuarios/nombre/Desconocido"))
                .andExpect(status().isNotFound());
    }

    @Test
    void findAll() throws Exception {
        List<Usuario> usuarios = Arrays.asList(
                new Usuario(1L, "Carlos", "carlos@mail.com", EstadoUsuario.DESHABILITADO),
                new Usuario(2L, "Lucía", "lucia@mail.com", EstadoUsuario.HABILITADO)
        );
        Mockito.when(usuarioService.findAll()).thenReturn(usuarios);

        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void delete_whenExists() throws Exception {
        Mockito.doNothing().when(usuarioService).delete(1L);

        mockMvc.perform(delete("/api/usuarios/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_whenNotExists() throws Exception {
        Mockito.doThrow(new RuntimeException("Usuario no encontrado")).when(usuarioService).delete(99L);

        mockMvc.perform(delete("/api/usuarios/99"))
                .andExpect(status().isNotFound());
    }
}
