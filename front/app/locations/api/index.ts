import http from "@/utils/http";
import { ResponseApiType } from "@/types";
import { Location, CreateLocationDTO } from "@/app/locations/types";

// Generic Tenant Location Management (Current User)
export const getMyLocations = async (): Promise<ResponseApiType<Location[]>> => {
  const { data: res } = await http.get<ResponseApiType<Location[]>>("/tenant/locations");
  return res;
};

export const createLocation = async (data: CreateLocationDTO): Promise<ResponseApiType<Location>> => {
  const { data: res } = await http.post<ResponseApiType<Location>>("/tenant/locations", data);
  return res;
};


