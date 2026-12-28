// Añadido: el aviso que usa useApiError.

import { createContext, useCallback, useContext, useState, type ReactNode } from "react";

type Tipo = "error" | "info";
interface Notificaciones {
  mostrarNotificacion: (texto: string, tipo: Tipo) => void;
}

const Ctx = createContext<Notificaciones>({ mostrarNotificacion: () => {} });

export function NotificacionesProvider({ children }: { children: ReactNode }) {
  const [aviso, setAviso] = useState<{ texto: string; tipo: Tipo } | null>(null);
  const mostrarNotificacion = useCallback(
    (texto: string, tipo: Tipo) => setAviso({ texto, tipo }), []);
  return (
    <Ctx.Provider value={{ mostrarNotificacion }}>
      {aviso && <p role={aviso.tipo === "error" ? "alert" : "status"}>{aviso.texto}</p>}
      {children}
    </Ctx.Provider>
  );
}

export const useNotificaciones = () => useContext(Ctx);
