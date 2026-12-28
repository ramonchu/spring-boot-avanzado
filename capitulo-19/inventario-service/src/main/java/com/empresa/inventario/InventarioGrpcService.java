// Apartado 19.4.2: Integración con Spring Boot
package com.empresa.inventario;

import com.empresa.inventario.grpc.InventarioServiceGrpc;
import com.empresa.inventario.grpc.StockRequest;
import com.empresa.inventario.grpc.StockResponse;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

// Servidor gRPC
@GrpcService
@RequiredArgsConstructor
public class InventarioGrpcService
        extends InventarioServiceGrpc
        .InventarioServiceImplBase {

    private final StockService stock;

    @Override
    public void consultarStock(
            StockRequest request,
            StreamObserver<StockResponse>
                responseObserver) {
        StockDto dto = stock.consultar(
            request.getProductoId());

        StockResponse response =
            StockResponse.newBuilder()
                .setProductoId(
                    dto.productoId())
                .setDisponible(
                    dto.disponible())
                .setReservado(
                    dto.reservado())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
