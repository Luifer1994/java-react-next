"use client";

import LocationsForm from "@/app/locations/components/LocationsForm";
import { useCreateLocation } from "@/app/locations/hooks";

const CreateLocationPage = () => {
    const { mutate, isPending, error } = useCreateLocation();

    return (
        <div className="min-h-screen max-w-7xl mx-auto p-4">
            <LocationsForm 
                onSubmit={mutate} 
                isPending={isPending} 
                error={error} 
            />
        </div>
    );
};

export default CreateLocationPage;
