package br.com.arquitetura.hexagonal;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArquiteturaHexagonalTest {

    @Test
    void dominioNaoDeveDependerDeFrameworksOuAdaptadores() {
        var classes = new ClassFileImporter().importPackages("br.com.arquitetura.hexagonal");

        ArchRule regraIsolamento = noClasses()
                .that().resideInAPackage("..domain..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("org.springframework..", "jakarta.persistence..", "..adapter..");

        regraIsolamento.check(classes);
    }
}
