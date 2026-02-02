import { Tenant } from "@/app/tenants/types";
import TenantCard from "./TenantCard";

type TenantsListProps = {
  tenants: Tenant[];
  onAssign: (id: string) => void;
};

const TenantsList = ({ tenants, onAssign }: TenantsListProps) => {
  return (
    <div className="grid grid-cols-1 gap-6 sm:grid-cols-3 lg:grid-cols-3 xl:grid-cols-4">
      {tenants.map((tenant) => (
        <TenantCard 
          key={tenant.id} 
          tenant={tenant} 
          onAssign={onAssign} 
        />
      ))}
    </div>
  );
};

export default TenantsList;
