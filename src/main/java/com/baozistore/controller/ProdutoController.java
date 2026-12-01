package com.baozistore.controller;
import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoRepository repository;
    public ProdutoController(ProdutoRepository repository) { this.repository = repository; }
    @PostMapping public Produto criar(@RequestBody Produto p) { return repository.save(p); }
    @GetMapping public List<Produto> listar() { return repository.findAll(); }
    @GetMapping("/{id}") public Produto buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { repository.deleteById(id); }
}
