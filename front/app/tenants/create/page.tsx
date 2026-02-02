"use client";

import TenantsForm from "@/app/tenants/components/TenantsForm";
import { useCreateTenant } from "@/app/tenants/hooks";;

const CreateTenantPage = () => {
    const { mutate, isPending, error } = useCreateTenant();

    return (
        <div className="min-h-screen max-w-7xl mx-auto p-4">
            <TenantsForm
                onSubmit={mutate}
                isPending={isPending}
                error={error}
            />
        </div>
    );
};

export default CreateTenantPage;
