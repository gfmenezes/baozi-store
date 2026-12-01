package com.baozistore.controller;
import com.baozistore.model.Pedido;
import com.baozistore.repository.PedidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository repository;
    public PedidoController(PedidoRepository repository) { this.repository = repository; }
    @PostMapping public Pedido criar(@RequestBody Pedido p) { return repository.save(p); }
    @GetMapping public List<Pedido> listar() { return repository.findAll(); }
    @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { repository.deleteById(id); }
}
