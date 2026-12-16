package com.example.appSpring_boot.services;

import com.example.appSpring_boot.exceptions.RecursoNaoEncontradoException;
import com.example.appSpring_boot.models.Produto;
import com.example.appSpring_boot.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listProduto() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto id " + id + "nao encontrado."));
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void atualizarProduto(Long id, Produto produto) {
        Produto produtoEntity = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com id " + id + " não encontrado."));

        Produto produtoAtualizado = Produto.builder()
                .id(produtoEntity.getId())
                .nome(produto.getNome() != null ? produto.getNome()
                        : produtoEntity.getNome())
                .preco(produto.getPreco() != null ? produto.getPreco()
                        : produtoEntity.getPreco())
                .build();

        produtoRepository.save(produtoAtualizado);
    }

    public void deleteProduto(Long id) {

        if(!produtoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Produto com id " + id + " não encontrado.");
        }

        produtoRepository.deleteById(id);
    }


}
