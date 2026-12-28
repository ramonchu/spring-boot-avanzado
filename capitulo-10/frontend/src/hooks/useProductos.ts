// Apartado 10.5.1: React Query para estado del servidor

import { useQuery, useMutation,
  useQueryClient,
} from "@tanstack/react-query";
import { api } from "@/services/api";
import type { Producto } from "@/types";
export function useProductos() {
  return useQuery({
    queryKey: ["productos"],
    queryFn: () =>
      api.get<Producto[]>("/productos"),
    staleTime: 30_000,
  });
}
export function useCrearProducto() {
  const qc = useQueryClient();
  return useMutation({
    mutationFn: (d: Partial<Producto>) =>
      api.post<Producto>("/productos", d),
    onSuccess: () =>
      qc.invalidateQueries({
        queryKey: ["productos"] }),
  });
}
