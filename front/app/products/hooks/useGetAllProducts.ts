import { useQuery } from "@tanstack/react-query";
import { getAllProducts } from "@/app/products/api";

export const useGetAllProducts = () => {
  const { data, isLoading, error } = useQuery({
    queryKey: ["all-products"],
    queryFn: getAllProducts,
  });

  return { data, isLoading, error };
};
