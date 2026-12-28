// Añadido: la página de entrada.

import { useEffect, useState, type FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "@/hooks/useAuth";
import { getCsrfToken } from "@/services/csrf";

export function LoginPage() {
  const { login } = useAuth();
  const navigate = useNavigate();
  const [error, setError] = useState("");

  // Con el servidor de Vite, la página no viene de Spring y falta la cookie del token
  useEffect(() => {
    if (!getCsrfToken()) void fetch("/api/csrf");
  }, []);

  async function entrar(e: FormEvent<HTMLFormElement>) {
    e.preventDefault();
    const datos = new FormData(e.currentTarget);
    const res = await fetch("/api/login", {
      method: "POST",
      headers: { "X-XSRF-TOKEN": getCsrfToken() ?? "" },
      body: new URLSearchParams({
        username: String(datos.get("usuario")),
        password: String(datos.get("clave")),
      }),
    });
    if (!res.ok) return setError("Usuario o clave incorrectos");
    login(String(datos.get("usuario")));
    navigate("/");
  }

  return (
    <main>
      <h1>Entrar</h1>
      <form onSubmit={entrar}>
        <label>Usuario <input name="usuario" autoComplete="username" /></label>
        <label>Clave <input name="clave" type="password" autoComplete="current-password" /></label>
        <button type="submit">Entrar</button>
      </form>
      {error && <p role="alert">{error}</p>}
    </main>
  );
}
