import { useMutation, useQueryClient } from "@tanstack/react-query";
import { toast } from "sonner";
import { createTenant } from "@/app/tenants/api";
import { useRouter } from "next/navigation";

export const useCreateTenant = () => {
  const queryClient = useQueryClient();
  const router = useRouter();

  return useMutation({
    mutationFn: createTenant,
    onSuccess: async () => {
      await queryClient.invalidateQueries({ queryKey: ["all-tenants"] });
      toast.success("Inquilino creado exitosamente");
      router.push("/tenants");
    },
  });
};
