package com.example.appSpring_boot.services;

import com.example.appSpring_boot.exceptions.RecursoNaoEncontradoException;
import com.example.appSpring_boot.models.Produto;
import com.example.appSpring_boot.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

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

    @Transactional
    public Produto atualizarProduto(Long id, Produto produto) {
        Produto produtoEntity = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com id " + id + " não encontrado."));

        if (produto.getNome() != null) produtoEntity.setNome(produto.getNome());
        if (produto.getPreco() != null) produtoEntity.setPreco(produto.getPreco());

        return produtoEntity;
    }

    public void deleteProduto(Long id) {

        if(!produtoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Produto com id " + id + " não encontrado.");
        }

        produtoRepository.deleteById(id);
    }

}
