export interface Tenant {
  id: string;
  name: string;
  email: string;
  document_number: string;
  schema_prefix: string;
}

export interface CreateTenantDTO {
  name: string;
  email: string;
  document_number: number;
}
