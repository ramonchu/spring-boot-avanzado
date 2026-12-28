// Apartado 10.4.2: Interceptores y manejo de errores

import { useCallback } from "react";
import { useNavigate } from "react-router-dom";
import { useNotificaciones } from "@/hooks/useNotificaciones";
import { ApiError } from "@/services/api";

export function useApiError() {
  const navigate = useNavigate();
  const { mostrarNotificacion } = useNotificaciones();

  const handleError = useCallback(
    (error: unknown) => {
      if (error instanceof ApiError) {
        if (error.status === 401) {
          navigate("/login");
          return;
        }
        if (error.status === 403) {
          mostrarNotificacion(
            "No tienes permisos para esta acción",
            "error"
          );
          return;
        }
        if (error.status >= 500) {
          mostrarNotificacion(
            "Error del servidor. Inténtalo más tarde.",
            "error"
          );
          return;
        }
        mostrarNotificacion(
          "No se ha podido completar la petición.",
          "error"
        );
        return;
      }
      // Error de red u otros
      mostrarNotificacion(
        "Error de conexión. Verifica tu red.",
        "error"
      );
    },
    [navigate, mostrarNotificacion]
  );

  return { handleError };
}
