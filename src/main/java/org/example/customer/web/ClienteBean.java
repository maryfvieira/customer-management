package org.example.customer.web;

import org.example.customer.dto.ClienteDTO;
import org.example.customer.exception.RegraNegocioException;
import org.example.customer.service.ClienteService;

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
public class ClienteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ClienteService clienteService;

    private ClienteDTO cliente;
    private List<ClienteDTO> clientes;

    @PostConstruct
    public void inicializar() {
        novo();
        carregarClientes();
    }

    public void carregarClientes() {
        clientes = clienteService.listarTodos();
    }

    public void novo() {
        cliente = new ClienteDTO();
    }

    public void editar(ClienteDTO selecionado) {

        cliente = new ClienteDTO(
                selecionado.getId(),
                selecionado.getNome(),
                selecionado.getEmail(),
                selecionado.getTelefone(),
                selecionado.getDataCadastro()
        );
    }

    public void salvar() {

        try {

            if (cliente.getId() == null) {
                clienteService.cadastrar(cliente);
                adicionarMensagem(
                        FacesMessage.SEVERITY_INFO,
                        "Sucesso",
                        "Cliente cadastrado."
                );
            } else {
                clienteService.atualizar(cliente);
                adicionarMensagem(
                        FacesMessage.SEVERITY_INFO,
                        "Sucesso",
                        "Cliente atualizado."
                );
            }

            carregarClientes();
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

            clienteService.excluir(id);
            carregarClientes();

            adicionarMensagem(
                    FacesMessage.SEVERITY_INFO,
                    "Sucesso",
                    "Cliente excluído."
            );

        } catch (RegraNegocioException e) {

            adicionarMensagem(
                    FacesMessage.SEVERITY_ERROR,
                    "Atenção",
                    e.getMessage()
            );
        }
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

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public List<ClienteDTO> getClientes() {
        return clientes;
    }

    public void setClientes(List<ClienteDTO> clientes) {
        this.clientes = clientes;
    }
}
