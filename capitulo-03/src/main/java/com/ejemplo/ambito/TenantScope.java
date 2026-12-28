// Apartado 3.6.3: Ámbitos personalizados
package com.ejemplo.ambito;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.config.Scope;

public class TenantScope implements Scope {

    private final ThreadLocal<
        Map<String, Object>> store =
        ThreadLocal.withInitial(
            HashMap::new);

    @Override
    public Object get(String name,
            ObjectFactory<?> factory) {
        Map<String, Object> beans =
            store.get();
        Object bean = beans.get(name);
        if (bean == null) {
            bean = factory.getObject();
            beans.put(name, bean);
        }
        return bean;
    }

    @Override
    public Object remove(String name) {
        return store.get().remove(name);
    }

    public void limpiar() {
        store.remove();
    }

    @Override
    public void registerDestructionCallback(
        String name, Runnable callback) { }

    @Override
    public Object resolveContextualObject(
        String key) { return null; }

    @Override
    public String getConversationId() {
        return null;
    }
}
