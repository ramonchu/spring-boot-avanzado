// Apartado 8.2.4: Personalización de endpoints
package com.ejemplo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

@Component
@Endpoint(id = "features")
public class FeatureEndpoint {
  private final Map<String, Boolean> flags =
      new ConcurrentHashMap<>();
  @ReadOperation
  public Map<String, Boolean> getAll() {
    return Map.copyOf(flags);
  }
  @WriteOperation
  public void toggle(@Selector String name,
                     boolean enabled) {
    flags.put(name, enabled);
  }
}
