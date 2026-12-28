// Apartado 19.4.2: Integración con Spring Boot
package com.empresa.pedidos;

import com.empresa.inventario.grpc.InventarioServiceGrpc;
import com.empresa.inventario.grpc.StockRequest;
import com.empresa.inventario.grpc.StockResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

// Cliente gRPC
@Service
public class InventarioGrpcClient {

    @GrpcClient("inventario-service")
    private InventarioServiceGrpc
        .InventarioServiceBlockingStub
        inventarioStub;

    public StockDto consultarStock(
            Long productoId) {
        StockRequest request =
            StockRequest.newBuilder()
                .setProductoId(productoId)
                .build();
        StockResponse response =
            inventarioStub
                .consultarStock(request);
        return new StockDto(
            response.getProductoId(),
            response.getDisponible(),
            response.getReservado());
    }
}
