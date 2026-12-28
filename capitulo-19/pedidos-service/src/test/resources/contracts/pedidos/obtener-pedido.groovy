// Apartado 19.7.1: Spring Cloud Contract

// src/test/resources/contracts/
//   pedidos/obtener-pedido.groovy
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "Obtiene un pedido por ID"

    request {
        method GET()
        url "/api/pedidos/42"
        headers {
            accept(applicationJson())
        }
    }

    response {
        status OK()
        headers {
            contentType(applicationJson())
        }
        body([
            id: 42,
            estado: "CONFIRMADO",
            total: 150.00,
            clienteId: 7
        ])
    }
}
