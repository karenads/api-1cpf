package br.com.senac.api.repositorios;

import br.com.senac.api.entidades.PessoaFisica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaFisicaRepositorio extends JpaRepository<PessoaFisica, Long> {

}
