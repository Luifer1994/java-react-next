import { jwtDecode } from 'jwt-decode';

export interface TokenClaims {
  sub: string;
  exp: number;
  iat: number;
  [key: string]: any;
}

export const decodeToken = (token: string): TokenClaims | null => {
  try {
    return jwtDecode<TokenClaims>(token);
  } catch (error) {
    console.error("Failed to decode token:", error);
    return null;
  }
};
