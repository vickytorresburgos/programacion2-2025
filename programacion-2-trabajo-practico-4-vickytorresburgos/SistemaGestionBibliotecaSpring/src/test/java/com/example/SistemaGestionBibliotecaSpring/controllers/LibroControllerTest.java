package com.example.SistemaGestionBibliotecaSpring.controllers;
import com.example.SistemaGestionBibliotecaSpring.enums.EstadoLibro;
import com.example.SistemaGestionBibliotecaSpring.exceptions.LibroNoEncontradoException;
import com.example.SistemaGestionBibliotecaSpring.models.Libro;
import com.example.SistemaGestionBibliotecaSpring.services.LibroService;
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

@WebMvcTest(LibroController.class)
public class LibroControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LibroService libroService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void findByISBN() throws Exception {
        Libro libro = new Libro(1L, "1234", "Libro de Prueba", "Autor", EstadoLibro.DISPONIBLE);
        Mockito.when(libroService.findByISBN("1234")).thenReturn(libro);
        mockMvc.perform(get("/api/libros/1234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isbn").value("1234"))
                .andExpect(jsonPath("$.titulo").value("Libro de Prueba"));
    }

    @Test
    void findByISBN_NotFound() throws Exception {
        Mockito.when(libroService.findByISBN("9999")).thenThrow(new LibroNoEncontradoException(999L));
        mockMvc.perform(get("/api/libros/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void findAll() throws Exception {
        List<Libro> libros = Arrays.asList(
                new Libro(1L, "1111", "Libro 1", "Autor 1", EstadoLibro.DISPONIBLE),
                new Libro(2L, "2222", "Libro 2", "Autor 2", EstadoLibro.PRESTADO)
        );
        Mockito.when(libroService.findAll()).thenReturn(libros);
        mockMvc.perform(get("/api/libros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void save() throws Exception {
        Libro libro = new Libro(null, "1234", "Nuevo Libro", "Autor Nuevo", EstadoLibro.DISPONIBLE);
        Libro saved = new Libro(1L, "1234", "Nuevo Libro", "Autor Nuevo", EstadoLibro.DISPONIBLE);
        Mockito.when(libroService.save(any(Libro.class))).thenReturn(saved);
        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libro)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.isbn").value("1234"));
    }

    @Test
    void update_whenExists() throws Exception {
        Libro updated = new Libro(1L, "1234", "Libro Actualizado", "Autor", EstadoLibro.DISPONIBLE);
        Mockito.when(libroService.update(eq(1L), any(Libro.class))).thenReturn(updated);
        mockMvc.perform(put("/api/libros/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Libro Actualizado"));
    }

    @Test
    void update_LibroNotExists() throws Exception {
        Libro libro = new Libro(1L, "1234", "No Existe", "Autor", EstadoLibro.DISPONIBLE);
        Mockito.when(libroService.update(eq(1L), any(Libro.class)))
                .thenThrow(new LibroNoEncontradoException(1L));
        mockMvc.perform(put("/api/libros/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libro)))
                .andExpect(status().isNotFound());
    }

    @Test
    void delete_whenExists() throws Exception {
        Mockito.doNothing().when(libroService).delete(1L);
        mockMvc.perform(delete("/api/libros/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_LibroNotExists() throws Exception {
        Mockito.doThrow(new LibroNoEncontradoException(1L)).when(libroService).delete(1L);
        mockMvc.perform(delete("/api/libros/1"))
                .andExpect(status().isNotFound());
    }
}
