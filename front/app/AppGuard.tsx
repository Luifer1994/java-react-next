"use client";

import { useAuthStore } from "@/app/auth/store/authStore";
import { useRouter, usePathname } from "next/navigation";
import { useEffect, useState } from "react";

const AppGuard = ({ children }: { children: React.ReactNode }) => {
  const token = useAuthStore((state) => state.token);
  const router = useRouter();
  const pathname = usePathname();
  const [isClient, setIsClient] = useState(false);

  useEffect(() => {
    setIsClient(true);
  }, []);

  useEffect(() => {
    if (!isClient) return;

    const publicRoutes = ["/auth/login"];

    if (!token && !publicRoutes.includes(pathname)) {
        router.push("/auth/login");
        return;
    }

    if (token && publicRoutes.includes(pathname)) {
        router.push("/"); // Let subsequent logic decide
        return;
    }

    if (token) {
        const role = useAuthStore.getState().user?.role || "";
        const isSuperAdmin = role.includes("SUPER_ADMIN");

        // Rules
        if (isSuperAdmin) {
             if (pathname.startsWith("/locations")) {
                 router.replace("/not-found-redirect");
             }
        } else {
             // Non Super Admin (Tenant)
             // Can view products, but cannot create (list is fine).
             // Cannot access tenants module at all.
             if (pathname.startsWith("/tenants")) {
                 router.replace("/not-found-redirect");
             }
             // Restrict creation page explicitly if accessed directly
             if (pathname === "/products/create") {
                 router.replace("/not-found-redirect");
             }
        }
    }
  }, [token, router, pathname, isClient]);

  if (!isClient) return null;

  return <div>{children}</div>;
};

export default AppGuard;
