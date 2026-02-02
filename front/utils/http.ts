import axios, { AxiosResponse } from "axios";

import { useAuthStore } from "@/app/auth/store/authStore";
import { ResponseApiType } from "@/types";

const http = axios.create({
  baseURL: "http://localhost:8080/api",
  headers: {
    "Content-Type": "application/json",
  },
});

http.interceptors.request.use(
  (config) => {
    const token = useAuthStore.getState().token;
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  },
);

http.interceptors.response.use(
  (response: AxiosResponse<ResponseApiType<unknown>>) => {
    return response;
  },
  (error) => {
    if (error.response?.status === 401 || error.response?.status === 403) {
      useAuthStore.getState().clearToken();
    }
    return Promise.reject(error);
  },
);

export default http;
