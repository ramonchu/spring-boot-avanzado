// Apartado 10.9.1: Server-Sent Events con Spring Boot

import { useEffect, useState } from "react";
import type { Evento } from "@/types";

export function useEventosEnTiempoReal() {
  const [eventos, setEventos] =
    useState<Evento[]>([]);

  useEffect(() => {
    const source = new EventSource(
      "/api/eventos/stream",
      { withCredentials: true }
    );

    source.onmessage = (event) => {
      const nuevoEvento: Evento =
        JSON.parse(event.data);
      setEventos(prev =>
        [nuevoEvento, ...prev]);
    };

    source.onerror = () => {
      // EventSource reconecta automáticamente
      console.log("Reconectando SSE...");
    };

    return () => source.close();
  }, []);

  return { eventos };
}
