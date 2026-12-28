// Apartado 10.5.2: Context API para estado global

import { createContext, useContext,
  useState, type ReactNode,
} from "react";

interface AuthContextType {
  user: string | null;
  login: (u: string) => void;
  logout: () => void;
}

const Ctx = createContext<AuthContextType | null>(null);

export function AuthProvider(
  { children }: { children: ReactNode }) {
  const [user, su] =
    useState<string | null>(null);
  return <Ctx.Provider value={{
    user, login: su,
    logout: () => su(null),
  }}>{children}</Ctx.Provider>;
}

export const useAuth = (): AuthContextType => {
  const ctx = useContext(Ctx);
  if (!ctx) throw new Error("useAuth debe usarse dentro de AuthProvider");
  return ctx;
};
