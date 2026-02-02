"use client";
import { Product } from "@/app/products/types";

const COLORS = [
  "EF4444",
  "F97316",
  "F59E0B",
  "84CC16",
  "10B981",
  "06B6D4",
  "3B82F6",
  "6366F1",
  "8B5CF6",
  "EC4899",
  "14B8A6",
  "64748B",
  "4F46E5",
  "7C3AED",
  "DB2777",
];

const getDeterministicColor = (id: string) => {
  const hash = [...id].reduce(
    (acc, char) => char.charCodeAt(0) + ((acc << 5) - acc),
    0,
  );
  return COLORS[Math.abs(hash) % COLORS.length];
};

import { Box } from "lucide-react";

// ... existing imports

const CardProduct = ({ product }: { product: Product }) => {
  const bgColor = getDeterministicColor(product.id);

  return (
    <div className="group relative flex w-full max-w-xs flex-col overflow-hidden rounded-xl border border-gray-100 bg-white shadow-md transition-all hover:shadow-lg">
      <div className="relative h-32 w-full overflow-hidden">
        <div 
            className="absolute inset-0 flex items-center justify-center text-white opacity-90 transition-transform duration-300 group-hover:scale-105"
            style={{ backgroundColor: `#${bgColor}` }}
        >
            <Box size={48} strokeWidth={1.5} />
        </div>
      </div>
      <div className="p-5 text-center">
        <h5 className="text-xl font-medium tracking-tight text-slate-900 truncate" title={product.name}>
          {product.name}
        </h5>
      </div>
    </div>
  );
};

export default CardProduct;
