// Apartado 12.6.3: Particionamiento para procesamiento paralelo
package com.ejemplo.batch.particion;

import java.util.HashMap;
import java.util.Map;
import org.springframework.batch.core.partition.support.Partitioner;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.stereotype.Component;

@Component
public class RangoPartitioner
        implements Partitioner {

    @Override
    public Map<String, ExecutionContext>
            partition(int gridSize) {
        Map<String, ExecutionContext>
            particiones = new HashMap<>();
        long total = contarRegistros();
        long tamano = total / gridSize;
        for (int i = 0; i < gridSize; i++) {
            ExecutionContext ctx =
                new ExecutionContext();
            ctx.putLong("desde",
                i * tamano);
            ctx.putLong("hasta", i == gridSize - 1
                ? total - 1 : (i + 1) * tamano - 1);
            particiones.put(
                "particion-" + i, ctx);
        }
        return particiones;
    }

    // Añadido: en una aplicación real, un SELECT count(*)
    private long contarRegistros() {
        return 1_002;
    }
}
