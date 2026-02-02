"use client";
import CardProduct from "@/app/products/components/CardProduct";
import { Product } from "@/app/products/types";

const ProductsList = ({ products }: { products: Product[] }) => {
  return (
    <div className="grid grid-cols-1 gap-3 sm:grid-cols-3 lg:grid-cols-3 xl:grid-cols-4">
      {products.map((product) => (
        <CardProduct key={product.id} product={product} />
      ))}
    </div>
  );
};

export default ProductsList;
