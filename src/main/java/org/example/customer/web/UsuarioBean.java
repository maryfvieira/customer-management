package org.example.customer.web;

import org.example.customer.dto.UsuarioDTO;
import org.example.customer.exception.RegraNegocioException;
import org.example.customer.service.UsuarioService;
import org.primefaces.PrimeFaces;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class UsuarioBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UsuarioService usuarioService;

    private UsuarioDTO usuario;
    private List<UsuarioDTO> usuarios;

    @PostConstruct
    public void inicializar() {
        novo();
        carregarUsuarios();
    }

    public void carregarUsuarios() {
        usuarios = usuarioService.listarTodos();
    }

    public void novo() {
        usuario = new UsuarioDTO();
        usuario.setAtivo(Boolean.TRUE);
        resetarFormularioDialog();
    }

    public void editar(UsuarioDTO selecionado) {

        usuario = new UsuarioDTO(
                selecionado.getId(),
                selecionado.getNome(),
                selecionado.getLogin(),
                selecionado.getEmail(),
                selecionado.getAtivo()
        );
        resetarFormularioDialog();
    }

    public void salvar() {

        try {

            if (usuario.getId() == null) {

                usuarioService.cadastrar(usuario);

                adicionarMensagem(
                        FacesMessage.SEVERITY_INFO,
                        "Sucesso",
                        "Usuário cadastrado."
                );

            } else {

                usuarioService.atualizar(usuario);

                adicionarMensagem(
                        FacesMessage.SEVERITY_INFO,
                        "Sucesso",
                        "Usuário atualizado."
                );
            }

            carregarUsuarios();
            novo();

        } catch (RegraNegocioException e) {

            adicionarMensagem(
                    FacesMessage.SEVERITY_ERROR,
                    "Atenção",
                    e.getMessage()
            );

            FacesContext.getCurrentInstance().validationFailed();
        }
    }

    public void excluir(Long id) {

        try {

            usuarioService.excluir(id);
            carregarUsuarios();

            adicionarMensagem(
                    FacesMessage.SEVERITY_INFO,
                    "Sucesso",
                    "Usuário excluído."
            );

        } catch (RegraNegocioException e) {

            adicionarMensagem(
                    FacesMessage.SEVERITY_ERROR,
                    "Atenção",
                    e.getMessage()
            );
        }
    }

    private void resetarFormularioDialog() {
        PrimeFaces.current().resetInputs("formUsuarioDialog");
    }

    private void adicionarMensagem(
            FacesMessage.Severity severity,
            String titulo,
            String detalhe) {

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(severity, titulo, detalhe)
        );
    }

    public UsuarioDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuario = usuario;
    }

    public List<UsuarioDTO> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<UsuarioDTO> usuarios) {
        this.usuarios = usuarios;
    }
}