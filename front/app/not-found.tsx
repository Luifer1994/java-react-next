import Link from "next/link";

export default function NotFound() {
  return (
    <div className="flex min-h-[80vh] flex-col items-center justify-center px-4 text-center">
      <h2 className="text-4xl font-bold tracking-tight text-gray-900 sm:text-6xl">
        404
      </h2>
      <p className="mt-6 text-lg leading-8 text-gray-600">
        Lo sentimos, no pudimos encontrar la página que buscas o no tienes permisos para acceder a ella.
      </p>
      <div className="mt-10 flex items-center justify-center gap-x-6">
        <Link
          href="/"
          className="rounded-md bg-black px-3.5 py-2.5 text-sm font-semibold text-white shadow-sm hover:bg-gray-800 focus-visible:outline focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-black"
        >
          Volver al inicio
        </Link>
      </div>
    </div>
  );
}
