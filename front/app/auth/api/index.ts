import http from "@/utils/http";
import { ForLoginType } from "@/app/auth/types";
import type { ResponseApiType } from "@/types";

export const login = async (data: ForLoginType): Promise<ResponseApiType<{ token: string }>> => {
  const { data: res } = await http.post<ResponseApiType<{ token: string }>>("/auth/login", data);
  return res;
};