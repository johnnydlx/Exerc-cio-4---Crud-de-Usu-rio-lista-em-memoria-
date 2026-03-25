package com.senai.api.controller;
import com.senai.api.dto.RespostaUsuarioDto;
import com.senai.api.dto.UsuarioDto;
import com.senai.api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // POST /api/usuario
    @PostMapping("/usuario")
    public ResponseEntity<?> criarUsuario(@RequestBody UsuarioDto usuarioDto) {
        try {
            RespostaUsuarioDto resposta = usuarioService.adicionarUsuario(usuarioDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // GET /api/usuarios
    @GetMapping("/usuarios")
    public ResponseEntity<List<RespostaUsuarioDto>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    // GET /api/usuario/{cpf}
    @GetMapping("/usuario/{cpf}")
    public ResponseEntity<?> buscarUsuario(@PathVariable String cpf) {
        try {
            RespostaUsuarioDto resposta = usuarioService.buscarUsuarioPorCpf(cpf);
            return ResponseEntity.ok(resposta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // PUT /api/usuario/{cpf}
    @PutMapping("/usuario/{cpf}")
    public ResponseEntity<?> atualizarUsuario(@PathVariable String cpf, @RequestBody UsuarioDto dto) {
        try {
            RespostaUsuarioDto resposta = usuarioService.atualizarUsuario(cpf, dto.getNome(), dto.getLogin(), dto.getSenha());
            return ResponseEntity.ok(resposta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // DELETE /api/usuario/{cpf}
    @DeleteMapping("/usuario/{cpf}")
    public ResponseEntity<?> deletarUsuario(@PathVariable String cpf) {
        try {
            usuarioService.removerUsuario(cpf);
            return ResponseEntity.ok("Usuário com CPF " + cpf + " removido com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}