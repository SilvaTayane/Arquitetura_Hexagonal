package br.com.arquitetura.hexagonal.config;

import br.com.arquitetura.hexagonal.domain.port.in.GrupoProdutoUseCase;
import br.com.arquitetura.hexagonal.domain.port.out.GrupoProdutoRepositoryPort;
import br.com.arquitetura.hexagonal.domain.service.GrupoProdutoDomainService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class BeanConfiguration {

    @Bean
    public GrupoProdutoUseCase grupoProdutoUseCase(
            GrupoProdutoRepositoryPort repositoryPort,
            @Value("${dominio.grupo-produto.desconto-maximo-permitido:50.00}") BigDecimal descontoMaximo) {
        return new GrupoProdutoDomainService(repositoryPort, descontoMaximo);
    }
}
