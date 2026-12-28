// Apartado 16.7.2: Dependencias entre módulos
package com.empresa;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

// Test de arquitectura con ArchUnit
@AnalyzeClasses(
    packages = "com.empresa")
class ArchitectureTest {

    @ArchTest
    static final ArchRule dominio_libre_de_spring =
        noClasses()
            .that().resideInAPackage(
                "..dominio..")
            .should().dependOnClassesThat()
            .resideInAPackage(
                "org.springframework..");

    @ArchTest
    static final ArchRule ventas_no_importa_facturacion =
        noClasses()
            .that().resideInAPackage(
                "..ventas..")
            .should().dependOnClassesThat()
            .resideInAPackage(
                "..facturacion..");
}
