"use client";

import { useForm } from "react-hook-form";

import Loader from "@/components/ui/Loader";

type CreateProductFormValues = {
  name: string;
};

type ProductsFormProps = {
  onSubmit: (data: CreateProductFormValues) => void;
  isPending: boolean;
  error: Error | null;
};

const ProductsForm = ({ onSubmit, isPending, error }: ProductsFormProps) => {
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<CreateProductFormValues>();

  return (
    <div className="w-full bg-white p-8 rounded-xl shadow-sm border border-gray-100">
      <h2 className="mb-8 text-2xl font-bold text-gray-900">Nuevo Producto</h2>

      <form onSubmit={handleSubmit(onSubmit)} className="space-y-5">
        <div>
          <label
            htmlFor="name"
            className="mb-1.5 block text-sm font-medium text-gray-700"
          >
            Nombre del producto
          </label>
          <input
            id="name"
            type="text"
            {...register("name", { required: "El nombre es requerido" })}
            className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
              errors.name ? "border-red-500" : "border-gray-300"
            }`}
            placeholder="Ej. Sneakers Nike"
          />
          {errors.name && (
            <p className="mt-1 text-xs text-red-500">{errors.name.message}</p>
          )}
        </div>

        {error && (
          <p className="mt-1 text-xs text-red-500">
            {(error as any).response?.data?.message ||
              (error as any).message ||
              "Error al crear el producto"}
          </p>
        )}

        <button
          type="submit"
          disabled={isPending}
          className="w-full cursor-pointer rounded-md bg-black px-4 py-2.5 text-sm font-semibold text-white shadow-sm hover:bg-gray-800 disabled:cursor-not-allowed disabled:opacity-70 transition-colors"
        >
          {isPending ? <Loader /> : "Crear Producto"}
        </button>
      </form>
    </div>
  );
};

export default ProductsForm;
