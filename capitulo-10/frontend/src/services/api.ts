// Apartado 10.4.1: Cliente HTTP con fetch y tipos
// Añadido: lo que queda fuera de las marcas «Del libro»

import { getCsrfToken } from "@/services/csrf";

// --- Del libro, 10.4.1
export class ApiError extends Error {
  constructor(
    public status: number, msg: string
  ) { super(msg); }
}
async function request<T>(
  path: string, opts?: RequestInit
): Promise<T> {
  const res = await fetch(`/api${path}`, {
    ...opts,
    headers: {
      "Content-Type": "application/json",
      ...opts?.headers,
// --- Fin
      // La cabecera que pide el apartado 10.8.4
      "X-XSRF-TOKEN": getCsrfToken() ?? "",
// --- Del libro, 10.4.1
    },
  });
  if (!res.ok) throw new ApiError(
    res.status, await res.text());
  if (res.status === 204)
    return undefined as T;
  return res.json() as Promise<T>;
}
export const api = {
  get: <T>(p: string) => request<T>(p),
  post: <T>(p: string, b: unknown) =>
    request<T>(p, {
      method: "POST",
      body: JSON.stringify(b),
    }),
};
// --- Fin
