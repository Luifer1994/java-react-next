import http from "@/utils/http";
import type { ResponseApiType } from "@/types";
import { Product } from "@/app/products/types";
import {useAuthStore} from "@/app/auth/store/authStore";
export const getAllProducts = async (): Promise<ResponseApiType<Product[]>> => {
  const { user } = useAuthStore.getState();
  const prefix = !user?.role?.includes("SUPER_ADMIN") ? "tenant" : "main";
  const { data: res } = await http.get<ResponseApiType<Product[]>>(`/${prefix}/products`);
  return res;
};

export const createProduct = async (data: { name: string }): Promise<ResponseApiType<Product>> => {
  const { user } = useAuthStore.getState();
  const prefix = !user?.role?.includes("SUPER_ADMIN") ? "tenant" : "main";
  const { data: res } = await http.post<ResponseApiType<Product>>(`/${prefix}/products`, data);
  return res;
};
