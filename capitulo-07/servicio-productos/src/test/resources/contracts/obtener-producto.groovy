// Apartado 7.7: Contract Testing con Spring Cloud Contract

// contrato en el proveedor
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "Debe devolver producto cuando existe"
    request {
        method GET()
        url "/api/productos/1"
    }
    response {
        status OK()
        headers {
            contentType applicationJson()
        }
        body([
            id: 1,
            nombre: "Teclado",
            precio: 49.99
        ])
    }
}
