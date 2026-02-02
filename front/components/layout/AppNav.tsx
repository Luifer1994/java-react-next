"use client";

import { useAuthStore } from "@/app/auth/store/authStore";
import Link from "next/link";
import { useRouter, usePathname } from "next/navigation";
import Image from "next/image";
import { LogOut, Box, Users, MapPin } from "lucide-react";
import { useQueryClient } from "@tanstack/react-query";

const AppNav = () => {
  const { clearToken, user, clearUser } = useAuthStore();
  const router = useRouter();
  const pathname = usePathname();
  const queryClient = useQueryClient();

  if (pathname === "/auth/login") return null;

  const handleLogout = () => {
    clearToken();
    clearUser();
    queryClient.clear();
    router.push("/auth/login");
  };

  return (
    <nav className="sticky top-0 z-50 flex items-center justify-between border-b border-gray-100 bg-white/80 px-6 py-2 shadow-sm backdrop-blur-md">
      
      {/* Grupo Izquierdo: Logo + Links */}
      <div className="flex items-center gap-10">
        <Link href="/products" className="transition-transform hover:scale-105">
          <Image
            src="/logo.png"
            alt="Logo"
            width={150}
            height={75}
            className="h-10 w-auto object-contain"
            priority
          />
        </Link>

        <div className="flex items-center gap-6">
          {/* Productos: Visible for all */}
          <Link
            href="/products"
            className={`flex items-center gap-2 text-sm transition-all ${
              pathname.startsWith("/products")
                ? "font-bold text-black border-b-2 border-black" 
                : "font-medium text-gray-500 hover:text-black"
            }`}
          >
            <Box size={18} />
            Products
          </Link>
          
          {user?.role?.includes("SUPER_ADMIN") ? (
            <Link
              href="/tenants"
              className={`flex items-center gap-2 text-sm transition-all ${
                pathname.startsWith("/tenants") 
                  ? "font-bold text-black border-b-2 border-black" 
                  : "font-medium text-gray-500 hover:text-black"
              }`}
            >
              <Users size={18} />
              Tenants
            </Link>
          ) : (
            <Link
              href="/locations"
              className={`flex items-center gap-2 text-sm transition-all ${
                pathname.startsWith("/locations") 
                  ? "font-bold text-black border-b-2 border-black" 
                  : "font-medium text-gray-500 hover:text-black"
              }`}
            >
              <MapPin size={18} />
              Locations
            </Link>
          )}
        </div>
      </div>

      {/* Grupo Derecho: Usuario + Logout */}
      <div className="flex items-center gap-4">
        {user && (
          <div className="flex items-center gap-3 border-r border-gray-100 pr-4">
            <div className="hidden text-right sm:block">
              <p className="text-sm font-bold text-gray-900 leading-none">
                {user.role}
              </p>
              <p className="mt-1 text-xs font-medium text-gray-500">
                {user.sub}
              </p>
            </div>
            <div className="flex h-10 w-10 items-center justify-center rounded-full bg-black text-xs font-bold text-white shadow-md ring-2 ring-gray-100">
              {(() => {
                if (!user.role) return "U";
                const parts = user.role.split("_");
                return parts.length >= 2 
                  ? (parts[0][0] + parts[1][0]).toUpperCase() 
                  : user.role.substring(0, 2).toUpperCase();
              })()}
            </div>
          </div>
        )}

        <button
          onClick={handleLogout}
          className="group flex h-10 w-10 items-center justify-center rounded-full bg-gray-50 text-gray-500 transition-all hover:bg-red-50 hover:text-red-600"
          title="Cerrar sesión"
        >
          <LogOut size={18} />
        </button>
      </div>
    </nav>
  );
};

export default AppNav;