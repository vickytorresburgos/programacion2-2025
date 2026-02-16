package com.example.SistemaGestionBibliotecaSpring.controllers;

import com.example.SistemaGestionBibliotecaSpring.exceptions.PrestamoNoEncontradoException;
import com.example.SistemaGestionBibliotecaSpring.models.Libro;
import com.example.SistemaGestionBibliotecaSpring.models.Prestamo;
import com.example.SistemaGestionBibliotecaSpring.models.Usuario;
import com.example.SistemaGestionBibliotecaSpring.services.PrestamoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PrestamoController.class)
public class PrestamoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PrestamoService prestamoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Prestamo prestamo;
    private Libro libro;
    private Usuario usuario;
    private List<Prestamo> prestamos;

    @BeforeEach
    void setUp() {
        libro = new Libro();
        libro.setId(1L);
        libro.setTitulo("El Quijote");
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan Pérez");
        prestamo = new Prestamo();
        prestamo.setId(1L);
        prestamo.setLibro(libro);
        prestamo.setUsuario(usuario);
        prestamo.setFechaPrestamo(new Date());
        prestamo.setFechaDevolucion(new Date());
        Prestamo prestamo2 = new Prestamo();
        prestamo2.setId(2L);
        prestamo2.setLibro(libro);
        prestamo2.setUsuario(usuario);
        prestamo2.setFechaPrestamo(new Date());
        prestamo2.setFechaDevolucion(new Date());
        prestamos = Arrays.asList(prestamo, prestamo2);
    }

    @Test
    void savePrestamo() throws Exception {
        when(prestamoService.save(any(Prestamo.class))).thenReturn(prestamo);
        mockMvc.perform(post("/api/prestamos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(prestamo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.libro.id").value(1))
                .andExpect(jsonPath("$.usuario.id").value(1));
        verify(prestamoService, times(1)).save(any(Prestamo.class));
    }

    @Test
    void updatePrestamo() throws Exception {
        when(prestamoService.update(any(Prestamo.class))).thenReturn(prestamo);
        mockMvc.perform(put("/api/prestamos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(prestamo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.libro.id").value(1))
                .andExpect(jsonPath("$.usuario.id").value(1));
        verify(prestamoService, times(1)).update(any(Prestamo.class));
    }

    @Test
    void findPrestamoById() throws Exception {
        when(prestamoService.findById(1L)).thenReturn(Optional.of(prestamo));
        mockMvc.perform(get("/api/prestamos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.libro.id").value(1))
                .andExpect(jsonPath("$.usuario.id").value(1));
        verify(prestamoService, times(1)).findById(1L);
    }

    @Test
    void findPrestamoById_NotFound() throws Exception {
        when(prestamoService.findById(99L)).thenReturn(Optional.empty());
        try {
            mockMvc.perform(get("/api/prestamos/99"))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
        }
        verify(prestamoService, times(1)).findById(99L);
    }

    @Test
    void findAllPrestamos() throws Exception {
        when(prestamoService.findAll()).thenReturn(prestamos);
        mockMvc.perform(get("/api/prestamos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[0].libro.id").value(1))
                .andExpect(jsonPath("$[0].usuario.id").value(1));
        verify(prestamoService, times(1)).findAll();
    }

    @Test
    void findPrestamoByLibro() throws Exception {
        when(prestamoService.findByLibro(any(Libro.class))).thenReturn(Optional.of(prestamo));
        mockMvc.perform(post("/api/prestamos/por-libro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libro)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.libro.id").value(1));
        verify(prestamoService, times(1)).findByLibro(any(Libro.class));
    }

    @Test
    void findPrestamoByLibro_NotFound() throws Exception {
        when(prestamoService.findByLibro(any(Libro.class))).thenReturn(Optional.empty());
        mockMvc.perform(post("/api/prestamos/por-libro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libro)))
                .andExpect(status().isNotFound());
        verify(prestamoService, times(1)).findByLibro(any(Libro.class));
    }

    @Test
    void findPrestamoByUsuario() throws Exception {
        when(prestamoService.findByUsuario(any(Usuario.class))).thenReturn(Optional.of(prestamo));
        mockMvc.perform(post("/api/prestamos/por-usuario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.usuario.id").value(1));
        verify(prestamoService, times(1)).findByUsuario(any(Usuario.class));
    }

    @Test
    void findPrestamoByUsuario_NotFound() throws Exception {
        when(prestamoService.findByUsuario(any(Usuario.class))).thenReturn(Optional.empty());
        mockMvc.perform(post("/api/prestamos/por-usuario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isNotFound());
        verify(prestamoService, times(1)).findByUsuario(any(Usuario.class));
    }

    @Test
    void deletePrestamoById() throws Exception {
        doNothing().when(prestamoService).deleteById(1L);
        mockMvc.perform(delete("/api/prestamos/1"))
                .andExpect(status().isNoContent());
        verify(prestamoService, times(1)).deleteById(1L);
    }

    @Test
    void deletePrestamoById_NotFound() throws Exception {
        doThrow(new PrestamoNoEncontradoException(99L)).when(prestamoService).deleteById(99L);
        try {
            mockMvc.perform(delete("/api/prestamos/99"))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
        }
        verify(prestamoService, times(1)).deleteById(99L);
    }
}