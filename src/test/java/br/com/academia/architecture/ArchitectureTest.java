package br.com.academia.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

class ArchitectureTest {

    private final JavaClasses importedClasses = new ClassFileImporter()
            .importPackages("br.com.academia");

    @Test
    void domainShouldNotDependOnInfrastructure() {
        ArchRule rule = noClasses().that().resideInAPackage("..domain..")
                .should().dependOnClassesThat().resideInAPackage("..infrastructure..");
        
        rule.check(importedClasses);
    }

    @Test
    void servicesShouldOnlyBeAccessedThroughPorts() {
        ArchRule rule = noClasses().that().resideInAPackage("..infrastructure.adapter.in..")
                .should().dependOnClassesThat().resideInAPackage("..application.service..");
        
        rule.check(importedClasses);
    }

    @Test
    void layeredArchitectureShouldBeRespected() {
        ArchRule rule = layeredArchitecture()
                .consideringAllDependencies()
                .layer("Domain").definedBy("..domain..")
                .layer("Application").definedBy("..application..")
                .layer("Infrastructure").definedBy("..infrastructure..")
                .whereLayer("Domain").mayOnlyBeAccessedByLayers("Application", "Infrastructure")
                .whereLayer("Application").mayOnlyBeAccessedByLayers("Infrastructure")
                .whereLayer("Infrastructure").mayNotBeAccessedByAnyLayer();
        
        rule.check(importedClasses);
    }

    @Test
    void controllersShouldResideInWebPackage() {
        ArchRule rule = classes().that().haveSimpleNameEndingWith("Controller")
                .should().resideInAPackage("..infrastructure.adapter.in.web");
        
        rule.check(importedClasses);
    }

    @Test
    void repositoriesShouldResideInPersistencePackage() {
        ArchRule rule = classes().that().haveSimpleNameEndingWith("Repository")
                .should().resideInAPackage("..infrastructure.adapter.out.persistence");
        
        rule.check(importedClasses);
    }
}
