"use client";

import { useGetAllTenants } from "@/app/tenants/hooks";
import TenantsList from "@/app/tenants/components/TenantsList";
import Loader from "@/components/ui/Loader";
import Link from "next/link";
import { useRouter } from "next/navigation";

const TenantsPage = () => {
    const { data, isLoading, error } = useGetAllTenants();
    const router = useRouter();

    const handleAssign = (id: string) => {
        router.push(`/tenants/${id}/assign`);
    };

    return (
        <div className="min-h-screen max-w-7xl mx-auto p-4">
            <div className="flex items-center justify-between mb-6">
                <h1 className="text-2xl font-bold">Inquilinos</h1>
                <Link
                    href="/tenants/create"
                    className="rounded-md bg-black px-4 py-2 text-sm font-medium text-white shadow-sm hover:bg-gray-800 transition-colors"
                >
                    Crear Inquilino
                </Link>
            </div>
            {isLoading && <div className="flex justify-center mt-20"><Loader /></div>}
            {error && <p className="text-red-500">Error al cargar inquilinos</p>}
            {data?.data && (
                <TenantsList 
                    tenants={data.data} 
                    onAssign={handleAssign} 
                />
            )}
        </div>
    );
};

export default TenantsPage;
