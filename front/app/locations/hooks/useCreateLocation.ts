import { useMutation, useQueryClient } from "@tanstack/react-query";
import { createLocation } from "@/app/locations/api";
import { useRouter } from "next/navigation";
import { toast } from "sonner";

export const useCreateLocation = () => {
  const queryClient = useQueryClient();
  const router = useRouter();

  return useMutation({
    mutationFn: createLocation,
    onSuccess: async () => {
      await queryClient.invalidateQueries({ queryKey: ["my-locations"] });
      toast.success("Ubicación creada exitosamente");
      router.push("/locations");
    },
  });
};
