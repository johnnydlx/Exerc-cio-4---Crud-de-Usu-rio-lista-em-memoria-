package com.senai.api.controller;

import com.senai.api.dto.LoginDto;
import com.senai.api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api")
public class LoginContrroller {


        private final UsuarioService usuarioService;

        public LoginContrroller(UsuarioService usuarioService) {
            this.usuarioService = usuarioService;
        }

        @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginDto dados) {

            try {
                String resposta = usuarioService.login(dados);
                return ResponseEntity.status(HttpStatus.OK).body(resposta);

            } catch (IllegalArgumentException e) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(e.getMessage());
            } catch (RuntimeException e) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(e.getMessage());

            }
        }
    }

