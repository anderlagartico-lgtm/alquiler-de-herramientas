ackage com.example.demo.controller;


import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Controlador REST para la gestión de Usuarios (Clientes y Proveedores).
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Endpoint: POST /api/usuarios/registrar
    @PostMapping("/registrar")
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody Usuario usuario) {
        try {
            // Llama a la lógica de negocio (Service)
            Usuario usuarioCreado = usuarioService.registrarNuevoUsuario(usuario);
            return new ResponseEntity<>(usuarioCreado, HttpStatus.CREATED);
        } catch (IllegalStateException e) {
            // 409 Conflict por Email duplicado
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        } catch (Exception e) {
            // 400 Bad Request por otros errores de validación
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // Endpoint: GET /api/usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        try {
            Usuario usuario = usuarioService.buscarUsuarioPorId(id);
            return ResponseEntity.ok(usuario);
        } catch (NoSuchElementException e) {
            // 404 Not Found
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint: GET /api/usuarios/proveedores
    @GetMapping("/proveedores")
    public ResponseEntity<List<Usuario>> obtenerListaProveedores() {
        // Llama a la lógica de negocio Service para obtener solo los proveedores
        List<Usuario> proveedores = usuarioService.obtenerProveedores();
        return ResponseEntity.ok(proveedores);
    }

    // Endpoint: GET /api/usuarios/{id}/es_proveedor
    @GetMapping("/{id}/es_proveedor")
    public ResponseEntity<Boolean> verificarRolProveedor(@PathVariable Long id) {
        try {
            boolean esProveedor = usuarioService.esProveedor(id);
            return ResponseEntity.ok(esProveedor);
        } catch (Exception e) {
            // Maneja si el ID no existe
            return new ResponseEntity<>(false, HttpStatus.NOT_FOUND);
        }
    }
}
