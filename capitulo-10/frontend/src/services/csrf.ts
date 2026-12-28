// Apartado 10.8.4: Tokens CSRF con React
// Añadido: lo que queda fuera de las marcas «Del libro»

// --- Del libro, 10.8.4
function getCsrfToken(): string | null {
  const m = document.cookie.split("; ")
    .find(c =>
      c.startsWith("XSRF-TOKEN="));
  return m
    ? decodeURIComponent(m.split("=")[1])
    : null;
}
// --- Fin

export { getCsrfToken };
