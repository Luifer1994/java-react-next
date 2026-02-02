import { useMutation } from "@tanstack/react-query";
import { login } from "@/app/auth/api";
import { useAuthStore } from "@/app/auth/store/authStore";
import { useRouter } from "next/navigation";
import { decodeToken } from "@/utils/jwt";

import { UserLogind } from "@/app/auth/types/authState.type";

export const useLogin = () => {
  const setToken = useAuthStore((state) => state.setToken);
  const setUser = useAuthStore((state) => state.setUser);
  const router = useRouter();

  return useMutation({
    mutationFn: login,
    onSuccess: async (response) => {
      setToken(response.data.token);
      const decodedToken = decodeToken(response.data.token);
      if (decodedToken) setUser(decodedToken as UserLogind);
      await router.push("/products");
    },
    onError: (error: any) => {
      const message =
        error.response?.data?.message || "Error al iniciar sesión";
      console.error("Login Error:", message);
    },
  });
};
