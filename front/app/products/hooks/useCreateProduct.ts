import { useMutation, useQueryClient } from "@tanstack/react-query";
import { toast } from "sonner";
import { createProduct } from "@/app/products/api";
import { useRouter } from "next/navigation";

export const useCreateProduct = () => {
  const queryClient = useQueryClient();
  const router = useRouter();

  return useMutation({
    mutationFn: createProduct,
    onSuccess: async () => {
      await queryClient.invalidateQueries({ queryKey: ["all-products"] });
      toast.success("Producto creado exitosamente");
      router.push("/products");
    },
  });
};
