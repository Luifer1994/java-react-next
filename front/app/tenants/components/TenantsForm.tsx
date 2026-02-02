"use client";

import { useForm } from "react-hook-form";
import Loader from "@/components/ui/Loader";
import { CreateTenantDTO } from "@/app/tenants/types";

type TenantsFormProps = {
  onSubmit: (data: CreateTenantDTO) => void;
  isPending: boolean;
  error: Error | null;
};

const TenantsForm = ({ onSubmit, isPending, error }: TenantsFormProps) => {
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<CreateTenantDTO>();

  return (
    <div className="w-full bg-white p-8 rounded-xl shadow-sm border border-gray-100">
      <h2 className="mb-8 text-2xl font-bold text-gray-900">
        Nuevo Inquilino
      </h2>

      <form onSubmit={handleSubmit(onSubmit)} className="space-y-5">
        <div>
          <label htmlFor="name" className="mb-1.5 block text-sm font-medium text-gray-700">
            Nombre
          </label>
          <input
            id="name"
            type="text"
            {...register("name", { required: "El nombre es requerido" })}
            className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
              errors.name ? "border-red-500" : "border-gray-300"
            }`}
            placeholder="Ej. Tenant 1"
          />
          {errors.name && (
            <p className="mt-1 text-xs text-red-500">{errors.name.message}</p>
          )}
        </div>

        <div>
          <label htmlFor="email" className="mb-1.5 block text-sm font-medium text-gray-700">
            Email
          </label>
          <input
            id="email"
            type="email"
            {...register("email", { 
                required: "El email es requerido",
                pattern: {
                    value: /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,}$/i,
                    message: "Email inválido"
                }
            })}
            className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
              errors.email ? "border-red-500" : "border-gray-300"
            }`}
            placeholder="Ej. tenant@example.com"
          />
          {errors.email && (
            <p className="mt-1 text-xs text-red-500">{errors.email.message}</p>
          )}
        </div>

        <div>
          <label htmlFor="document_number" className="mb-1.5 block text-sm font-medium text-gray-700">
            Documento
          </label>
          <input
            id="document_number"
            type="number"
            {...register("document_number", { required: "El documento es requerido", valueAsNumber: true })}
            className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
              errors.document_number ? "border-red-500" : "border-gray-300"
            }`}
             placeholder="Ej. 12345678"
          />
          {errors.document_number && (
            <p className="mt-1 text-xs text-red-500">{errors.document_number.message}</p>
          )}
        </div>

        {error && (
          <p className="mt-1 text-xs text-red-500">
            {(error as any).response?.data?.message ||
              (error as any).message ||
              "Error al crear el inquilino"}
          </p>
        )}

        <button
          type="submit"
          disabled={isPending}
          className="w-full cursor-pointer rounded-md bg-black px-4 py-2.5 text-sm font-semibold text-white shadow-sm hover:bg-gray-800 disabled:cursor-not-allowed disabled:opacity-70 transition-colors"
        >
          {isPending ? <Loader /> : "Crear Inquilino"}
        </button>
      </form>
    </div>
  );
};

export default TenantsForm;
