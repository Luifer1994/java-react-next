"use client";

import { useState } from "react";
import Loader from "@/components/ui/Loader";
import { Location } from "@/app/locations/types";
import { Product } from "@/app/products/types";
import { Box } from "lucide-react";

// Helper for random color (inline for simplicity, could be utility)
const getBgColor = (id: string) => {
    const colors = ["EF4444", "F97316", "F59E0B", "84CC16", "10B981", "06B6D4", "3B82F6", "6366F1", "8B5CF6", "EC4899"];
    let hash = 0;
    for (let i = 0; i < id.length; i++) hash = id.charCodeAt(i) + ((hash << 5) - hash);
    return colors[Math.abs(hash) % colors.length];
};

type AssignProductsWizardProps = {
    locations: Location[];
    products: Product[];
    onAssign: (locationId: string, productIds: string[]) => void;
    isAssigning: boolean;
    error: Error | null;
};

const AssignProductsWizard = ({ 
    locations, 
    products, 
    onAssign, 
    isAssigning, 
    error 
}: AssignProductsWizardProps) => {
    const [selectedLocation, setSelectedLocation] = useState<string>("");
    const [selectedProducts, setSelectedProducts] = useState<string[]>([]);

    const toggleProduct = (productId: string) => {
        setSelectedProducts(prev => 
            prev.includes(productId) 
                ? prev.filter(id => id !== productId)
                : [...prev, productId]
        );
    };

    const handleAssignClick = () => {
        if (!selectedLocation || selectedProducts.length === 0) return;
        onAssign(selectedLocation, selectedProducts);
    };

    return (
        <>
             <div className="bg-white p-6 rounded-xl shadow-sm border border-gray-100 mb-6">
                <h2 className="text-lg font-semibold mb-4">1. Seleccionar Ubicación</h2>
                
                <div className="max-w-md">
                    <label className="block text-sm font-medium text-gray-700 mb-2">Ubicación</label>
                    <select 
                        className="w-full rounded-md border border-gray-300 p-2 text-sm focus:border-black focus:ring-1 focus:ring-black outline-none"
                        value={selectedLocation}
                        onChange={(e) => setSelectedLocation(e.target.value)}
                    >
                        <option value="">Seleccione una ubicación</option>
                        {locations.map((loc) => (
                            <option key={loc.id} value={loc.id}>
                                {loc.name}
                            </option>
                        ))}
                    </select>
                </div>
             </div>

             {selectedLocation && (
                <div className="space-y-6">
                    <div className="flex items-center justify-between">
                        <h2 className="text-lg font-semibold">2. Seleccionar Productos</h2>
                        <span className="text-sm font-medium bg-gray-100 px-3 py-1 rounded-full text-gray-700">
                            {selectedProducts.length} seleccionados
                        </span>
                    </div>
                    
                    <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-4">
                        {products.map((product) => {
                             const isSelected = selectedProducts.includes(product.id);
                             const bgColor = getBgColor(product.id);
                             
                             return (
                                <div 
                                    key={product.id}
                                    onClick={() => toggleProduct(product.id)}
                                    className={`relative cursor-pointer overflow-hidden rounded-xl border transition-all duration-200 group ${
                                        isSelected 
                                            ? "border-black ring-2 ring-black ring-offset-2 shadow-md" 
                                            : "border-gray-200 hover:border-gray-300 hover:shadow-sm"
                                    }`}
                                >
                                    <div className="relative h-24 w-full">
                                        <div 
                                            className="absolute inset-0 flex items-center justify-center text-white transition-all duration-200"
                                            style={{ backgroundColor: `#${bgColor}` }}
                                        >
                                            <Box size={32} strokeWidth={1.5} />
                                        </div>
                                        {isSelected && (
                                            <div className="absolute inset-0 bg-black/40 flex items-center justify-center animate-in fade-in duration-200">
                                                <div className="bg-white rounded-full p-1 shadow-lg transform transition-transform scale-110">
                                                    <svg className="w-5 h-5 text-black" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={3} d="M5 13l4 4L19 7" />
                                                    </svg>
                                                </div>
                                            </div>
                                        )}
                                    </div>
                                    <div className="p-3">
                                        <p className="font-medium text-sm text-gray-900 truncate" title={product.name}>
                                            {product.name}
                                        </p>
                                    </div>
                                </div>
                             );
                        })}
                    </div>
                    
                    {error && (
                            <p className="text-sm text-red-500 bg-red-50 p-3 rounded-md border border-red-100">
                            {(error as any).response?.data?.message || "Error al asignar productos"}
                            </p>
                    )}

                    <div className="fixed bottom-0 left-0 right-0 p-4 bg-white border-t border-gray-200 flex justify-end items-center max-w-7xl mx-auto md:relative md:border-0 md:bg-transparent md:p-0">
                        <button
                            onClick={handleAssignClick}
                            disabled={isAssigning || selectedProducts.length === 0}
                            className="w-full md:w-auto bg-black text-white px-8 py-3 rounded-md font-semibold text-sm hover:bg-gray-800 disabled:opacity-50 disabled:cursor-not-allowed shadow-lg md:shadow-sm"
                        >
                            {isAssigning ? <Loader /> : `Asignar ${selectedProducts.length} productos`}
                        </button>
                    </div>
                </div>
             )}
        </>
    );
};

export default AssignProductsWizard;
