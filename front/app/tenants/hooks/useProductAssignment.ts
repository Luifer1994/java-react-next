import { useQuery, useMutation } from "@tanstack/react-query";
import { toast } from "sonner";
import { getTenantLocations, assignProductsToLocation } from "@/app/tenants/api";
import { ResponseApiType } from "@/types";
import { Location, AssignProductDTO } from "@/app/locations/types";

export const useGetTenantLocations = (tenantId: string) => {
    return useQuery<ResponseApiType<Location[]>>({
        queryKey: ["tenant-locations", tenantId],
        queryFn: () => getTenantLocations(tenantId),
        enabled: !!tenantId,
    });
};

import { useRouter } from "next/navigation";

export const useAssignProducts = () => {
    const router = useRouter();

    return useMutation({
        mutationFn: (vars: { tenantId: string; locationId: string; data: AssignProductDTO }) =>
            assignProductsToLocation(vars.tenantId, vars.locationId, vars.data),
        onSuccess: () => {
            toast.success("Productos asignados exitosamente");
            router.push("/tenants");
        },
    });
};
