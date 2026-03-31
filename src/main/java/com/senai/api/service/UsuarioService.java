    package com.senai.api.service;
    import com.senai.api.dto.LoginDto;
    import com.senai.api.dto.RespostaUsuarioDto;
    import com.senai.api.dto.TrocarSenhaDto;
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

        public String login (LoginDto dados) {
            if (dados.getLogin().isBlank() || dados.getSenha().isBlank()) {
                throw new RuntimeException("Login e senha são obrigatórios");
            }
            for (UsuarioEntity usuario : usuarios) {
                if (usuario.getLogin().equals(dados.getLogin())) {
                    if (usuario.getSenha().equals(dados.getSenha())) {
                        return "Login realizado com sucesso";

                    }
                }
            }


            throw new RuntimeException("Erro ao realizar login: credenciais inválidas");


        }

        public String trocarSenha(TrocarSenhaDto dados, String login) {

                if (dados.getSenhaAtual() == null || dados.getSenhaAtual().isBlank() ||
                        dados.getSenhaNova() == null || dados.getSenhaNova().isBlank() ||
                        dados.getSenhaNovaConfirmacao() == null || dados.getSenhaNovaConfirmacao().isBlank()) {

                    throw new RuntimeException("Senha atual e nova senha são obrigatórias.");
                }

                if (dados.getSenhaNova().length() < 8) {
                    throw new RuntimeException("Erro ao realizar a troca de senha: a nova senha deve ter pelo menos 8 caracteres.");
                }

                if (!dados.getSenhaNova().equals(dados.getSenhaNovaConfirmacao())) {
                    throw new RuntimeException("Erro ao realizar a troca de senha: confirmação da senha incorreta.");
                }

                for (UsuarioEntity usuario : usuarios) {

                    if (usuario.getLogin().equals(login)) {

                        if (!usuario.getSenha().equals(dados.getSenhaAtual())) {
                            throw new IllegalArgumentException("Erro ao realizar a troca de senha: senha atual incorreta.");
                        }

                        usuario.setSenha(dados.getSenhaNova());

                        return "Senha alterada com sucesso.";
                    }
                }

                throw new RuntimeException("Usuário não encontrado.");
            }
        }

