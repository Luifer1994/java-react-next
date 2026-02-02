"use client";

import { Location } from "@/app/locations/types";
import { MapPin } from "lucide-react";

type LocationCardProps = {
  location: Location;
};

const COLORS = [
  "EF4444", "F97316", "F59E0B", "84CC16", "10B981",
  "06B6D4", "3B82F6", "6366F1", "8B5CF6", "EC4899",
  "14B8A6", "64748B", "4F46E5", "7C3AED", "DB2777",
];

const getDeterministicColor = (id: string) => {
  const hash = [...id].reduce(
    (acc, char) => char.charCodeAt(0) + ((acc << 5) - acc),
    0,
  );
  return COLORS[Math.abs(hash) % COLORS.length];
};

const LocationCard = ({ location }: LocationCardProps) => {
  const bgColor = getDeterministicColor(location.id);

  return (
    <div className="group relative flex w-full flex-col overflow-hidden rounded-xl border border-gray-100 bg-white shadow-md transition-all hover:shadow-lg">
      <div className="relative h-32 w-full overflow-hidden">
        <div 
            className="absolute inset-0 flex items-center justify-center text-4xl font-bold text-white opacity-90 transition-transform duration-300 group-hover:scale-105"
            style={{ backgroundColor: `#${bgColor}` }}
        >
            <div className="flex flex-col items-center gap-1">
                <span className="text-4xl font-bold">{location.name.substring(0, 2).toUpperCase()}</span>
                <MapPin size={20} className="opacity-75" />
            </div>
        </div>
      </div>
      
      <div className="p-5 text-center">
        <h5
          className="text-xl font-medium tracking-tight text-slate-900 truncate"
          title={location.name}
        >
          {location.name}
        </h5>
      </div>
    </div>
  );
};

export default LocationCard;
