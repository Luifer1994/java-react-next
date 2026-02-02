"use client";

import { Location } from "@/app/locations/types";
import LocationCard from "./LocationCard";

type LocationsListProps = {
  locations: Location[];
};

const LocationsList = ({ locations }: LocationsListProps) => {
  return (
    <div className="grid grid-cols-1 gap-6 sm:grid-cols-3 lg:grid-cols-4">
      {locations.map((location) => (
        <LocationCard key={location.id} location={location} />
      ))}
    </div>
  );
};

export default LocationsList;
