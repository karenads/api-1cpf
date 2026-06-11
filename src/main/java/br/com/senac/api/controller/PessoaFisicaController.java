package br.com.senac.api.controller;

import br.com.senac.api.dtos.PessoaFisicaDto;
import br.com.senac.api.entidades.PessoaFisica;
import br.com.senac.api.services.PessoaFisicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pessoaFisica")
public class PessoaFisicaController {
    private PessoaFisicaService pessoaFisicaService;

    public PessoaFisicaController(PessoaFisicaService pessoaFisicaService) {
        this.pessoaFisicaService = pessoaFisicaService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<PessoaFisica>> listar() {
        return ResponseEntity
                .ok(pessoaFisicaService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<PessoaFisica> criar(
            @RequestBody PessoaFisicaDto pessoaFisica) {
        try {
            return ResponseEntity
                    .ok(pessoaFisicaService.criar(pessoaFisica));
        } catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<PessoaFisica> atualizar(
            @RequestBody PessoaFisicaDto pessoaFisica,
            @PathVariable Long id) {
        try {
            return ResponseEntity
                    .ok(pessoaFisicaService.atualizar(id, pessoaFisica));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }

    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {
        try {
            pessoaFisicaService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }

}
