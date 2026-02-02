"use client";

import { useParams } from "next/navigation";
import Loader from "@/components/ui/Loader";
import { useGetTenantLocations, useAssignProducts } from "@/app/tenants/hooks";
import { useGetAllProducts } from "@/app/products/hooks";
import AssignProductsWizard from "@/app/tenants/components/AssignProductsWizard";

const AssignProductsPage = () => {
    const params = useParams();
    const tenantId = params.id as string;

    // Fetch Tenant Locations
    const { 
        data: locationsData, 
        isLoading: isLoadingLocations 
    } = useGetTenantLocations(tenantId);

    // Fetch All Products
    const { 
        data: productsData, 
        isLoading: isLoadingProducts 
    } = useGetAllProducts();

    // Assignment Mutation
    const { 
        mutate: assignMutate, 
        isPending: isAssigning,
        error: assignError 
    } = useAssignProducts();

    const handleAssign = (locationId: string, productIds: string[]) => {
        assignMutate({
            tenantId,
            locationId,
            data: { product_ids: productIds }
        });
    };

    if (isLoadingLocations || isLoadingProducts) {
        return <div className="flex justify-center mt-20"><Loader /></div>;
    }

    return (
        <div className="min-h-screen max-w-7xl mx-auto p-4">
             <div className="flex items-center justify-between mb-6">
                <h1 className="text-2xl font-bold">Asignar Productos</h1>
             </div>

             <AssignProductsWizard 
                locations={locationsData?.data || []}
                products={productsData?.data || []}
                onAssign={handleAssign}
                isAssigning={isAssigning}
                error={assignError}
             />
        </div>
    );
};

export default AssignProductsPage;
