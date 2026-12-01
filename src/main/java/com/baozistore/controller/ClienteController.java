package com.baozistore.controller;
import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/clientes")
public class ClienteController {
    private final ClienteRepository repository;
    public ClienteController(ClienteRepository repository) { this.repository = repository; }
    @PostMapping public Cliente criar(@RequestBody Cliente c) { return repository.save(c); }
    @GetMapping public List<Cliente> listar() { return repository.findAll(); }
    @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { repository.deleteById(id); }
}
