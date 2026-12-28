// Añadido: las rutas.

import { Navigate, Route, Routes } from "react-router-dom";
import { useAuth } from "@/hooks/useAuth";
import { LoginPage } from "@/pages/LoginPage";
import { ProductosPage } from "@/pages/ProductosPage";

export default function App() {
  const { user } = useAuth();
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route path="*" element={user ? <ProductosPage /> : <Navigate to="/login" replace />} />
    </Routes>
  );
}
