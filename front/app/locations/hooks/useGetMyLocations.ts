import { useQuery } from "@tanstack/react-query";
import { getMyLocations } from "@/app/locations/api";
import { ResponseApiType } from "@/types";
import { Location } from "@/app/locations/types";

export const useGetMyLocations = () => {
    return useQuery<ResponseApiType<Location[]>>({
        queryKey: ["my-locations"],
        queryFn: getMyLocations,
    });
};
