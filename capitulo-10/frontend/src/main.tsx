// Añadido: el arranque de la aplicación.

import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { AuthProvider } from "@/hooks/useAuth";
import { NotificacionesProvider } from "@/hooks/useNotificaciones";
import App from "@/App";

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    <QueryClientProvider client={new QueryClient()}>
      <BrowserRouter>
        <NotificacionesProvider>
          <AuthProvider>
            <App />
          </AuthProvider>
        </NotificacionesProvider>
      </BrowserRouter>
    </QueryClientProvider>
  </StrictMode>
);
