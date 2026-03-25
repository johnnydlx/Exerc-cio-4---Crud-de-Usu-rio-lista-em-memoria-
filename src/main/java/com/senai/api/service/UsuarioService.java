package com.senai.api.service;
import com.senai.api.dto.RespostaUsuarioDto;
import com.senai.api.dto.UsuarioDto;
import com.senai.api.entity.UsuarioEntity;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {


    private List<UsuarioEntity> usuarios = new ArrayList<>();


    public RespostaUsuarioDto adicionarUsuario(UsuarioDto usuarioDto) {
        for (UsuarioEntity u : usuarios) {
            if (u.getLogin().equals(usuarioDto.getLogin())) {
                throw new RuntimeException("Erro: O login '" + usuarioDto.getLogin() + "' já existe.");
            }
        }


        UsuarioEntity novoUsuario = new UsuarioEntity(
                usuarioDto.getCpf(), usuarioDto.getNome(), usuarioDto.getLogin(), usuarioDto.getSenha()
        );
        usuarios.add(novoUsuario);


        return new RespostaUsuarioDto(novoUsuario.getCpf(), novoUsuario.getNome(), novoUsuario.getLogin());
    }


    public List<RespostaUsuarioDto> listarUsuarios() {
        List<RespostaUsuarioDto> listaDto = new ArrayList<>();
        for (UsuarioEntity u : usuarios) {
            listaDto.add(new RespostaUsuarioDto(u.getCpf(), u.getNome(), u.getLogin()));
        }
        return listaDto;
    }


    public RespostaUsuarioDto buscarUsuarioPorCpf(String cpf) {
        for (UsuarioEntity u : usuarios) {
            if (u.getCpf().equals(cpf)) {
                return new RespostaUsuarioDto(u.getCpf(), u.getNome(), u.getLogin());
            }
        }
        throw new RuntimeException("Erro: Usuário com CPF '" + cpf + "' não existe.");
    }


    public RespostaUsuarioDto atualizarUsuario(String cpf, String novoNome, String novoLogin, String novaSenha) {
        UsuarioEntity usuarioExistente = null;


        for (UsuarioEntity u : usuarios) {
            if (u.getCpf().equals(cpf)) {
                usuarioExistente = u;
                break;
            }
        }

        if (usuarioExistente == null) {
            throw new RuntimeException("Erro: Usuário com CPF '" + cpf + "' não encontrado para atualização.");
        }


        for (UsuarioEntity u : usuarios) {
            if (u.getLogin().equals(novoLogin) && !u.getCpf().equals(cpf)) {
                throw new RuntimeException("Erro: O novo login '" + novoLogin + "' já está em uso.");
            }
        }


        usuarioExistente.setNome(novoNome);
        usuarioExistente.setLogin(novoLogin);
        usuarioExistente.setSenha(novaSenha);

        return new RespostaUsuarioDto(usuarioExistente.getCpf(), usuarioExistente.getNome(), usuarioExistente.getLogin());
    }

    @Null
    public void removerUsuario(String cpf) {
        UsuarioEntity usuarioRemover = null;
        for (UsuarioEntity u : usuarios) {
            if (u.getCpf().equals(cpf)) {
                usuarioRemover = u;
                break;
            }
        }

        if (usuarioRemover != null) {
            usuarios.remove(usuarioRemover);
        } else {
            throw new RuntimeException("Erro: Usuário com CPF '" + cpf + "' não existe e não pode ser removido.");
        }
    }
}