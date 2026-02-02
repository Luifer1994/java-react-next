import http from "@/utils/http";
import type { ResponseApiType } from "@/types";
import { Tenant, CreateTenantDTO } from "@/app/tenants/types";
import { Location, AssignProductDTO } from "@/app/locations/types";

export const getAllTenants = async (): Promise<ResponseApiType<Tenant[]>> => {
  const { data: res } = await http.get<ResponseApiType<Tenant[]>>("/main/tenants");
  return res;
};

export const createTenant = async (data: CreateTenantDTO): Promise<ResponseApiType<Tenant>> => {
  const { data: res } = await http.post<ResponseApiType<Tenant>>("/main/tenants", data);
  return res;
};

// Admin Assignment Flow
export const getTenantLocations = async (tenantId: string): Promise<ResponseApiType<Location[]>> => {
  const { data: res } = await http.get<ResponseApiType<Location[]>>(`/main/tenants/${tenantId}/locations`);
  return res;
};

export const assignProductsToLocation = async (
  tenantId: string, 
  locationId: string, 
  data: AssignProductDTO
): Promise<ResponseApiType<any>> => {
  const { data: res } = await http.post<ResponseApiType<any>>(
    `/main/tenants/${tenantId}/locations/${locationId}/products`, 
    data
  );
  return res;
};
