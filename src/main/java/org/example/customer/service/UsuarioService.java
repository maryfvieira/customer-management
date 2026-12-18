package org.example.customer.service;

import org.example.customer.dto.UsuarioDTO;
import org.example.customer.entity.Usuario;
import org.example.customer.exception.RegraNegocioException;
import org.example.customer.repository.UsuarioRepository;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class UsuarioService {

    @Inject
    private UsuarioRepository usuarioRepository;

    public void cadastrar(UsuarioDTO dto) {

        validar(dto);

        if (usuarioRepository.buscarPorEmail(dto.getEmail()) != null) {
            throw new RegraNegocioException(
                    "Já existe um usuário cadastrado com este e-mail."
            );
        }

        if (usuarioRepository.buscarPorLogin(dto.getLogin()) != null) {
            throw new RegraNegocioException(
                    "Este login já está sendo utilizado."
            );
        }

        Usuario usuario = converterParaEntity(dto);

        usuarioRepository.salvar(usuario);
    }

    public void atualizar(UsuarioDTO dto) {

        validar(dto);

        Usuario existente = usuarioRepository.buscarPorId(dto.getId());

        if (existente == null) {
            throw new RegraNegocioException(
                    "Usuário não encontrado."
            );
        }

        Usuario mesmoEmail =
                usuarioRepository.buscarPorEmail(dto.getEmail());

        if (mesmoEmail != null &&
                !mesmoEmail.getId().equals(dto.getId())) {
            throw new RegraNegocioException(
                    "Já existe outro usuário com este e-mail."
            );
        }

        Usuario mesmoLogin =
                usuarioRepository.buscarPorLogin(dto.getLogin());

        if (mesmoLogin != null &&
                !mesmoLogin.getId().equals(dto.getId())) {
            throw new RegraNegocioException(
                    "Este login já está sendo utilizado."
            );
        }

        existente.setNome(dto.getNome());
        existente.setLogin(dto.getLogin());
        existente.setEmail(dto.getEmail());
        existente.setAtivo(dto.getAtivo());

        usuarioRepository.atualizar(existente);
    }

    public UsuarioDTO buscarPorId(Long id) {

        Usuario usuario = usuarioRepository.buscarPorId(id);

        if (usuario == null) {
            throw new RegraNegocioException(
                    "Usuário não encontrado."
            );
        }

        return converterParaDTO(usuario);
    }

    public List<UsuarioDTO> listarTodos() {

        List<Usuario> entidades = usuarioRepository.listarTodos();
        List<UsuarioDTO> resultado = new ArrayList<>();

        for (Usuario usuario : entidades) {
            resultado.add(converterParaDTO(usuario));
        }

        return resultado;
    }

    public void excluir(Long id) {

        Usuario usuario = usuarioRepository.buscarPorId(id);

        if (usuario == null) {
            throw new RegraNegocioException(
                    "Usuário não encontrado."
            );
        }

        usuarioRepository.excluir(id);
    }

    private void validar(UsuarioDTO dto) {

        if (dto == null) {
            throw new RegraNegocioException(
                    "Os dados do usuário não foram informados."
            );
        }

        if (dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new RegraNegocioException(
                    "Informe o nome do usuário."
            );
        }

        if (dto.getNome().trim().length() > 150) {
            throw new RegraNegocioException(
                    "O nome deve ter no máximo 150 caracteres."
            );
        }

        if (dto.getLogin() == null || dto.getLogin().trim().isEmpty()) {
            throw new RegraNegocioException(
                    "Informe o login."
            );
        }

        if (dto.getLogin().trim().length() > 50) {
            throw new RegraNegocioException(
                    "O login deve ter no máximo 50 caracteres."
            );
        }

        if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            throw new RegraNegocioException(
                    "Informe o e-mail."
            );
        }

        if (dto.getEmail().trim().length() > 150 ||
                !dto.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new RegraNegocioException(
                    "Informe um e-mail válido."
            );
        }

        if (dto.getAtivo() == null) {
            dto.setAtivo(Boolean.TRUE);
        }
    }

    private Usuario converterParaEntity(UsuarioDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNome(dto.getNome().trim());
        usuario.setLogin(dto.getLogin().trim());
        usuario.setEmail(dto.getEmail().trim());
        usuario.setAtivo(dto.getAtivo());

        return usuario;
    }

    private UsuarioDTO converterParaDTO(Usuario usuario) {

        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getLogin(),
                usuario.getEmail(),
                usuario.getAtivo()
        );
    }
}

