// Apartado 10.6.2: Validación con Zod

import { z } from "zod";
export const ProductoSchema = z.object({
  nombre: z.string()
    .min(1, "Obligatorio"),
  precio: z.number()
    .positive("Debe ser positivo"),
});
export type Producto =
  z.infer<typeof ProductoSchema>;
