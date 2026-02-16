package com.example.SistemaGestionBibliotecaSpring.services;
import com.example.SistemaGestionBibliotecaSpring.enums.EstadoUsuario;
import com.example.SistemaGestionBibliotecaSpring.exceptions.UsuarioNoEncontradoException;
import com.example.SistemaGestionBibliotecaSpring.models.Usuario;
import com.example.SistemaGestionBibliotecaSpring.repositories.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {
    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario(1L, "Victoria","vicky@gmail.com",EstadoUsuario.HABILITADO);
    }

    @Test
    void testSave() {
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        Usuario result = usuarioService.save(usuario);
        assertNotNull(result);
        assertEquals(usuario, result);
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void testUpdate() {
        Usuario existingUser = new Usuario(1L, "Juan", "juan@mail.com", EstadoUsuario.HABILITADO);
        Usuario updatedUser = new Usuario(1L, "Juan", "juan_actualizado@mail.com", EstadoUsuario.DESHABILITADO);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(existingUser));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(updatedUser);

        Usuario result = usuarioService.update(updatedUser.getId(), updatedUser);

        assertEquals(updatedUser.getEmail(), result.getEmail());
        assertEquals(updatedUser.getEstadoUsuario(), result.getEstadoUsuario());

        verify(usuarioRepository).findById(1L);
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void testUpdate_NotFound() {
        Usuario userToUpdate = new Usuario(1L, "Juan", "juan@mail.com", EstadoUsuario.HABILITADO);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(UsuarioNoEncontradoException.class, () -> {
            usuarioService.update(1L, userToUpdate);
        });
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void testFindById() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        Usuario result = usuarioService.findById(1L);
        assertNotNull(result);
        assertEquals(usuario, result);
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void testFindById_ThrowsException() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(UsuarioNoEncontradoException.class, () -> {
            usuarioService.findById(1L);
        });
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void testFindByNombre() {
        when(usuarioRepository.findByNombre("Victoria"))
                .thenReturn(Optional.of(usuario));
        Usuario result = usuarioService.findByNombre("Victoria");
        assertEquals(1L, result.getId());
        verify(usuarioRepository).findByNombre("Victoria");
    }


    @Test
    void testFindByNombre_ThrowsException() {
        when(usuarioRepository.findByNombre("Tadeo")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            usuarioService.findByNombre("Tadeo");
        });
        verify(usuarioRepository).findByNombre("Tadeo");
    }

    @Test
    void testFindAll() {
        List<Usuario> usuarios = List.of(
                new Usuario(1L, "Juan", "juan@mail.com", EstadoUsuario.HABILITADO)
        );
        when(usuarioRepository.findAll()).thenReturn(usuarios);
        List<Usuario> result = usuarioService.findAll();
        assertEquals(1, result.size());
        assertEquals("Juan", result.get(0).getNombre());
        verify(usuarioRepository).findAll();
    }


    @Test
    void testDelete() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        usuarioService.delete(1L);
        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void testDelete_NotFound() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(UsuarioNoEncontradoException.class, () -> {
            usuarioService.delete(1L);
        });
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void testExistsById() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);
        boolean exists = usuarioService.existsById(1L);
        assertTrue(exists);
        verify(usuarioRepository).existsById(1L);
    }
}

