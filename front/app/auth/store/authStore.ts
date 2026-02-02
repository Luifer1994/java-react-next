import { create } from "zustand";
import { persist } from "zustand/middleware";
import { AuthState, UserLogind } from "@/app/auth/types/authState.type";


export const useAuthStore = create<AuthState>()(
  persist(
    (set) => ({
      token: null,
      user: null,
      setToken: (token: string) => set({ token }),
      clearToken: () => set({ token: null }),
      setUser: (user: UserLogind) => set({ user }),
      clearUser: () => set({ user: null }),
    }),
    {
      name: "auth"
    }
  )
);