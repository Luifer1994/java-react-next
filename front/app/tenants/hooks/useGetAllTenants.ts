import { useQuery } from "@tanstack/react-query";
import { getAllTenants } from "@/app/tenants/api";
import { ResponseApiType } from "@/types";
import { Tenant } from "@/app/tenants/types";

export const useGetAllTenants = () => {
    return useQuery<ResponseApiType<Tenant[]>>({
        queryKey: ["all-tenants"],
        queryFn: getAllTenants,
    });
};
