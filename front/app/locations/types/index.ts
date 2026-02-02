export interface Location {
  id: string;
  name: string;
}

export interface CreateLocationDTO {
  name: string;
}

export interface AssignProductDTO {
  product_ids: string[];
}
