"use client";

import ProductsForm from "@/app/products/components/ProductsForm";
import { useCreateProduct } from "@/app/products/hooks";

const CreateProductPage = () => {
  const { mutate, isPending, error } = useCreateProduct();

  return (
    <div className="min-h-screen max-w-7xl mx-auto p-4">
      <ProductsForm
        onSubmit={mutate}
        isPending={isPending}
        error={error}
      />
    </div>
  );
};

export default CreateProductPage;
