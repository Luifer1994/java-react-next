"use client";

import { useGetAllProducts } from "@/app/products/hooks";
import ProductsList from "@/app/products/components/ProductsList";
import Link from "next/link";
import Loader from "@/components/ui/Loader";

import { useAuthStore } from "@/app/auth/store/authStore";

const Products = () => {
  const { data, isLoading, error } = useGetAllProducts();
  const user = useAuthStore((state) => state.user);
  const isSuperAdmin = user?.role?.includes("SUPER_ADMIN");

  return (
    <div className="min-h-screen max-w-7xl mx-auto p-4">
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Productos</h1>
        {isSuperAdmin && (
            <Link
            href="/products/create"
            className="rounded-md bg-black px-4 py-2 text-sm font-medium text-white shadow-sm hover:bg-gray-800 transition-colors"
            >
            Crear Producto
            </Link>
        )}
      </div>
      {isLoading && <div className="flex justify-center mt-20"><Loader /></div>}
      {error && <p className="text-red-500">Error al cargar productos</p>}
      {data?.data && <ProductsList products={data.data} />}
    </div>
  );
};

export default Products;
