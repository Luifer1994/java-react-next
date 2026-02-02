import type { Metadata } from "next";
import { Inter } from "next/font/google";
import AppGuard from "@/app/AppGuard";
import AppNav from "@/components/layout/AppNav";
import QueryProvider from "@/providers/QueryProvider";
import { Toaster } from "sonner";
import "./globals.css";

const inter = Inter({ subsets: ["latin"] });

export const metadata: Metadata = {
  title: "Lista de usuarios",
  description: "Lista de usuarios",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={inter.className}>
        <QueryProvider>
          <AppGuard>
            <AppNav />
            {children}
            <Toaster position="top-right" richColors />
          </AppGuard>
        </QueryProvider>
      </body>
    </html>
  );
}
