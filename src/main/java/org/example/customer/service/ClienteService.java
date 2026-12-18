package org.example.customer.service;

import org.example.customer.dto.ClienteDTO;
import org.example.customer.entity.Cliente;
import org.example.customer.exception.EmailJaCadastradoException;
import org.example.customer.exception.RecursoNaoEncontradoException;
import org.example.customer.exception.RegraNegocioException;
import org.example.customer.repository.ClienteRepository;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class ClienteService {

    @EJB
    private ClienteRepository clienteRepository;

    public ClienteDTO cadastrar(ClienteDTO dto) {

        validarDados(dto);

        String email = dto.getEmail().trim();

        if (clienteRepository.buscarPorEmail(email) != null) {
            throw new EmailJaCadastradoException(email);
        }

        Cliente cliente = new Cliente(
                dto.getNome().trim(),
                email,
                dto.getTelefone()
        );

        clienteRepository.salvar(cliente);

        return converterParaDTO(cliente);
    }

    public ClienteDTO atualizar(ClienteDTO dto) {

        validarDados(dto);

        if (dto.getId() == null) {
            throw new RegraNegocioException(
                    "O identificador do cliente é obrigatório."
            );
        }

        Cliente cliente = clienteRepository.buscarPorId(dto.getId());

        if (cliente == null) {
            throw new RecursoNaoEncontradoException(
                    "Cliente não encontrado."
            );
        }

        String email = dto.getEmail().trim();

        Cliente existente = clienteRepository.buscarPorEmail(email);

        if (existente != null &&
                !existente.getId().equals(cliente.getId())) {
            throw new EmailJaCadastradoException(email);
        }

        cliente.setNome(dto.getNome().trim());
        cliente.setEmail(email);
        cliente.setTelefone(dto.getTelefone());

        return converterParaDTO(clienteRepository.atualizar(cliente));
    }

    public ClienteDTO buscarPorId(Long id) {

        Cliente cliente = clienteRepository.buscarPorId(id);

        if (cliente == null) {
            throw new RecursoNaoEncontradoException(
                    "Cliente não encontrado."
            );
        }

        return converterParaDTO(cliente);
    }

    public List<ClienteDTO> listarTodos() {

        return clienteRepository.listarTodos()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public void excluir(Long id) {

        if (id == null) {
            throw new RegraNegocioException(
                    "O identificador do cliente é obrigatório."
            );
        }

        if (clienteRepository.buscarPorId(id) == null) {
            throw new RecursoNaoEncontradoException(
                    "Cliente não encontrado."
            );
        }

        clienteRepository.remover(id);
    }

    private void validarDados(ClienteDTO dto) {

        if (dto == null) {
            throw new RegraNegocioException(
                    "Os dados do cliente são obrigatórios."
            );
        }

        if (dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new RegraNegocioException("O nome é obrigatório.");
        }

        if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            throw new RegraNegocioException("O e-mail é obrigatório.");
        }

        if (dto.getNome().trim().length() > 150) {
            throw new RegraNegocioException(
                    "O nome deve ter no máximo 150 caracteres."
            );
        }

        if (dto.getEmail().trim().length() > 150) {
            throw new RegraNegocioException(
                    "O e-mail deve ter no máximo 150 caracteres."
            );
        }

        if (dto.getTelefone() != null &&
                dto.getTelefone().length() > 20) {
            throw new RegraNegocioException(
                    "O telefone deve ter no máximo 20 caracteres."
            );
        }
    }

    private ClienteDTO converterParaDTO(Cliente cliente) {

        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getDataCadastro()
        );
    }
}