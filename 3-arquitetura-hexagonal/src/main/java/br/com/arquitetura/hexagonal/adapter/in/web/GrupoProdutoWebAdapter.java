package br.com.arquitetura.hexagonal.adapter.in.web;

import br.com.arquitetura.hexagonal.domain.exception.RegraNegocioException;
import br.com.arquitetura.hexagonal.domain.model.GrupoProduto;
import br.com.arquitetura.hexagonal.domain.port.in.GrupoProdutoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/grupos-produtos")
@RequiredArgsConstructor
public class GrupoProdutoWebAdapter {

    private final GrupoProdutoUseCase useCase;

    public record GrupoProdutoRequest(String nome, BigDecimal valorDesconto) {}
    public record GrupoProdutoResponse(Long id, String nome, BigDecimal valorDesconto) {
        static GrupoProdutoResponse fromDomain(GrupoProduto d) {
            return new GrupoProdutoResponse(d.getId(), d.getNome(), d.getValorDesconto());
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrupoProdutoResponse cadastrar(@RequestBody GrupoProdutoRequest req) {
        return GrupoProdutoResponse.fromDomain(useCase.cadastrarGrupoProduto(req.nome(), req.valorDesconto()));
    }

    @GetMapping
    public List<GrupoProdutoResponse> listarTodos() {
        return useCase.listarTodos().stream().map(GrupoProdutoResponse::fromDomain).toList();
    }

    @GetMapping("/{id}")
    public GrupoProdutoResponse buscarPorId(@PathVariable Long id) {
        return GrupoProdutoResponse.fromDomain(useCase.buscarPorId(id));
    }

    @PatchMapping("/{id}/desconto")
    public GrupoProdutoResponse atualizarDesconto(@PathVariable Long id, @RequestBody GrupoProdutoRequest req) {
        return GrupoProdutoResponse.fromDomain(useCase.atualizarDesconto(id, req.valorDesconto()));
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Map<String, String>> handleDomainException(RegraNegocioException ex) {
        return ResponseEntity.badRequest().body(Map.of("erro", ex.getMessage()));
    }
}
