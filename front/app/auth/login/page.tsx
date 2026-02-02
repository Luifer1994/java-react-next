"use client";

import { useForm } from "react-hook-form";
import { useLogin } from "@/app/auth/hooks/useLogin";
import { ForLoginType } from "@/app/auth/types";
import Image from "next/image";

const LoginPage = () => {
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<ForLoginType>();

  const { mutate, isPending, error } = useLogin();

  const onSubmit = (data: ForLoginType) => {
    mutate(data);
  };

  return (
    <div className="flex min-h-screen items-center justify-center bg-gray-50 p-4 font-sans text-gray-900">
      <div className="w-full max-w-sm rounded-xl bg-white p-8 shadow-xl sm:p-10 border border-gray-100">
        <div className="mb-8 text-center">
          <Image
            className="mx-auto"
            src="/logo.png"
            alt="Logo"
            width={200}
            height={20}
            priority
          />
        </div>

        <form onSubmit={handleSubmit(onSubmit)} className="space-y-5">
          <div>
            <label
              htmlFor="email"
              className="mb-1.5 block text-sm font-medium text-gray-700"
            >
              email
            </label>
            <input
              id="email"
              type="text"
              {...register("email", { required: "email is required" })}
              className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
                errors.email ? "border-red-500" : "border-gray-300"
              }`}
              placeholder="Enter your email"
            />
            {errors.email && (
              <p className="mt-1 text-xs text-red-500">
                {errors.email.message}
              </p>
            )}
          </div>

          <div>
            <label
              htmlFor="password"
              className="mb-1.5 block text-sm font-medium text-gray-700"
            >
              Password
            </label>
            <input
              id="password"
              type="password"
              {...register("password", { required: "Password is required" })}
              className={`w-full rounded-md border px-3 py-2 text-sm shadow-sm transition-colors focus:border-black focus:ring-1 focus:ring-black focus:outline-none ${
                errors.password ? "border-red-500" : "border-gray-300"
              }`}
              placeholder="••••••••"
            />
            {errors.password && (
              <p className="mt-1 text-xs text-red-500">
                {errors.password.message}
              </p>
            )}
          </div>

          {error && (
            <p className="mt-1 text-xs text-red-500">
              {(error as any).response?.data?.message ||
                error.message ||
                "Error al iniciar sesión"}
            </p>
          )}

          <button
            type="submit"
            disabled={isPending}
            className="w-full cursor-pointer rounded-md bg-black px-4 py-2.5 text-sm font-semibold text-white shadow-sm hover:bg-gray-800 disabled:cursor-not-allowed disabled:opacity-70 transition-colors"
          >
            {isPending ? "Iniciando sesión..." : "Iniciar Sesión"}
          </button>
        </form>
      </div>
    </div>
  );
};

export default LoginPage;
