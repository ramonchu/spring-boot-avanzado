// Apartado 10.6.1: React Hook Form

import { useForm } from "react-hook-form";
import { zodResolver }
  from "@hookform/resolvers/zod";
import { ProductoSchema, Producto }
  from "@/types/producto";
export function ProductoForm() {
  const { register, handleSubmit,
    formState: { errors } } =
    useForm<Producto>({
      resolver:
        zodResolver(ProductoSchema) });
  return (<form onSubmit={handleSubmit(
    (d) => console.log(d))}>
    <input {...register("nombre")} />
    {errors.nombre && <span>
      {errors.nombre.message}</span>}
    <input type="number"
      {...register("precio",
        { valueAsNumber: true })} />
    <button type="submit">Crear</button>
  </form>);
}
