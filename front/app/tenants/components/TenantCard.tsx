"use client";

import { Tenant } from "@/app/tenants/types";
import { Users } from "lucide-react";

type TenantCardProps = {
  tenant: Tenant;
  onAssign: (id: string) => void;
};

const TenantCard = ({ tenant, onAssign }: TenantCardProps) => {
  const colors = [
    "EF4444", "F97316", "F59E0B", "84CC16", "10B981",
    "06B6D4", "3B82F6", "6366F1", "8B5CF6", "EC4899",
    "14B8A6", "64748B", "4F46E5", "7C3AED", "DB2777",
  ];

  const getBgColor = (id: string) => {
    let hash = 0;
    for (let i = 0; i < id.length; i++) {
        hash = id.charCodeAt(i) + ((hash << 5) - hash);
    }
    return colors[Math.abs(hash) % colors.length];
  };

  const bgColor = getBgColor(tenant.id);

  return (
    <div className="relative flex flex-col overflow-hidden rounded-xl border border-gray-100 bg-white shadow-md transition-all hover:shadow-lg">
      <div className="relative h-32 w-full overflow-hidden">
        <div 
            className="absolute inset-0 flex items-center justify-center text-4xl font-bold text-white opacity-90"
            style={{ backgroundColor: `#${bgColor}` }}
        >
            <div className="flex flex-col items-center gap-1">
                <span className="text-4xl font-bold">{tenant.name.substring(0, 2).toUpperCase()}</span>
                <Users size={20} className="opacity-75" />
            </div>
        </div>
      </div>
    
      <div className="flex flex-1 flex-col p-5">
        <h3 className="text-xl font-bold text-gray-900 mb-1">{tenant.name}</h3>
        <p className="text-sm text-gray-500 mb-4">{tenant.email}</p>
        
        <div className="mt-auto space-y-2 border-t border-gray-100 pt-4">
          <div className="flex justify-between text-xs text-gray-600">
              <span className="font-medium">Documento:</span>
              <span>{tenant.document_number}</span>
          </div>
          <div className="flex justify-between text-xs text-gray-600">
              <span className="font-medium">Schema:</span>
              <span className="truncate max-w-[150px]" title={tenant.schema_prefix}>
                  {tenant.schema_prefix}
              </span>
          </div>
        </div>

        <div className="mt-4 pt-4 border-t border-gray-100">
          <button 
            onClick={() => onAssign(tenant.id)}
            className="block w-full cursor-pointer rounded-md bg-black px-3 py-2 text-xs font-semibold text-white shadow-sm hover:bg-gray-800 transition-colors"
          >
            Asignar Productos
          </button>
        </div>
      </div>
    </div>
  );
};

export default TenantCard;
