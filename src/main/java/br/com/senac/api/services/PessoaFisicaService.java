package br.com.senac.api.services;


import br.com.senac.api.dtos.PessoaFisicaDto;
import br.com.senac.api.entidades.PessoaFisica;
import br.com.senac.api.repositorios.PessoaFisicaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaFisicaService {

    private PessoaFisicaRepositorio pessoaFisicaRepositorio;

    public PessoaFisicaService(PessoaFisicaRepositorio pessoaFisicaRepositorio) {
        this.pessoaFisicaRepositorio = pessoaFisicaRepositorio;
    }

    public PessoaFisica criar(PessoaFisicaDto pessoa) {

        //implementando regra de negócio

        PessoaFisica pessoaFisicaPersist = this.pessoaFisicaDtoParaPessoaFisica(pessoa);

        return pessoaFisicaRepositorio.save(pessoaFisicaPersist);
    }

    public PessoaFisica atualizar(Long id, PessoaFisicaDto pessoa) {

        this.validarQuantidadeCpf(pessoa.getCpf());

        if(pessoaFisicaRepositorio.existsById(id)) {
            PessoaFisica pessoaFisicaPersist = this.pessoaFisicaDtoParaPessoaFisica(pessoa);
            pessoaFisicaPersist.setId(id);

            return pessoaFisicaRepositorio.save(pessoaFisicaPersist);
        }

        throw new RuntimeException("Pessoa não encontrada");
    }

    public void deletar(Long id) {
        if (pessoaFisicaRepositorio.existsById(id)) {
            pessoaFisicaRepositorio.deleteById(id);
        }
        throw new RuntimeException("Pessoa não encontrada");
    }

    public List<PessoaFisica> listar() {
        return pessoaFisicaRepositorio.findAll();
    }

    private PessoaFisica pessoaFisicaDtoParaPessoaFisica(PessoaFisicaDto entrada){
        PessoaFisica saida = new PessoaFisica();
        saida.setCpf(entrada.getCpf());
        saida.setEmail(entrada.getEmail());
        saida.setNome(entrada.getNome());
        saida.setDataNascimento(entrada.getDataNascimento());

        return saida;


    }

    //ele fez isso depois de fazer PessoaFisica Criar
    private void validarQuantidadeCpf(String cpf){
        if(cpf == null){
            throw new RuntimeException("Cpf deve ser informado!");
        }

        if(cpf.length() != 11){
            throw new RuntimeException("Cpf inválido!");
        }
    }
}
