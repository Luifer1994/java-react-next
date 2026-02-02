"use client";

import LocationsList from "@/app/locations/components/LocationsList";
import { useGetMyLocations } from "@/app/locations/hooks";
import Loader from "@/components/ui/Loader";
import Link from "next/link";

const LocationsPage = () => {
    const { data, isLoading, error } = useGetMyLocations();

    return (
        <div className="min-h-screen max-w-7xl mx-auto p-4">
            <div className="flex items-center justify-between mb-6">
                <h1 className="text-2xl font-bold">Mis Ubicaciones</h1>
                <Link
                    href="/locations/create"
                    className="rounded-md bg-black px-4 py-2 text-sm font-medium text-white shadow-sm hover:bg-gray-800 transition-colors"
                >
                    Crear Ubicación
                </Link>
            </div>

            {isLoading && <div className="flex justify-center mt-20"><Loader /></div>}
            {error && <p className="text-red-500">Error al cargar las ubicaciones</p>}
            
            {data?.data && (
                <LocationsList locations={data.data} />
            )}
            
            {data?.data?.length === 0 && (
                 <div className="text-center mt-20 text-gray-500">
                    No tienes ubicaciones registradas. ¡Crea una nueva!
                 </div>
            )}
        </div>
    );
};

export default LocationsPage;
