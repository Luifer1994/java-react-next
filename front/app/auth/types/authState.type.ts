export interface AuthState {
  token: string | null;
  user: UserLogind | null;
  setToken: (token: string) => void;
  clearToken: () => void;

  setUser: (user: UserLogind) => void;
  clearUser: () => void;
}

export interface UserLogind {
    sub:            string;
    role:           string;
    tenants:        string[];
    current_tenant: string;
    iat:            number;
    exp:            number;
}