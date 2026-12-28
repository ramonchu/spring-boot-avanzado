// Añadido: usa los hooks y el formulario del capítulo.

import { useEffect } from "react";
import { ProductoForm } from "@/components/ProductoForm";
import { useApiError } from "@/hooks/useApiError";
import { useAuth } from "@/hooks/useAuth";
import { useEventosEnTiempoReal } from "@/hooks/useEventosEnTiempoReal";
import { useCrearProducto, useProductos } from "@/hooks/useProductos";

export function ProductosPage() {
  const { user } = useAuth();
  const { data, error } = useProductos();
  const crear = useCrearProducto();
  const { handleError } = useApiError();
  const { eventos } = useEventosEnTiempoReal();

  useEffect(() => {
    if (error) handleError(error);
  }, [error, handleError]);

  return (
    <main>
      <h1>Productos</h1>
      <p>Sesión de {user}</p>
      <ul>
        {data?.map((p, i) => <li key={i}>{p.nombre}: {p.precio} €</li>)}
      </ul>
      <button
        onClick={() => crear.mutate(
          { nombre: "Silla", precio: 199.99 }, { onError: handleError })}
      >
        Añadir una silla
      </button>
      <h2>Formulario con validación</h2>
      <ProductoForm />
      <h2>Avisos en tiempo real</h2>
      <ul>{eventos.map((e) => <li key={e.id}>{e.mensaje}</li>)}</ul>
    </main>
  );
}
