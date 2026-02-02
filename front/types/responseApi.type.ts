export type ResponseApiType<T> = {
  message: string;
  timestamp: string;
  status: number;
  data: T;
};

