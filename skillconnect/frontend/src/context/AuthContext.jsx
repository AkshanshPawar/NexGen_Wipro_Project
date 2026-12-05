import { createContext, useContext, useMemo, useState } from 'react';
import { authApi } from '../api/client';
export const AuthContext = createContext(null);
export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => { try { return JSON.parse(localStorage.getItem('skillconnect_user')); } catch { return null; } });
  const login = async (email, password) => {
    const { data } = await authApi.post('/auth/login', { email, password });
    localStorage.setItem('skillconnect_token', data.token); localStorage.setItem('skillconnect_user', JSON.stringify(data.user)); setUser(data.user); return data.user;
  };
  const register = async payload => (await authApi.post('/auth/register', payload)).data;
  const logout = () => { localStorage.removeItem('skillconnect_token'); localStorage.removeItem('skillconnect_user'); setUser(null); };
  const value = useMemo(() => ({ user, login, register, logout }), [user]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}
export const useAuth = () => useContext(AuthContext);
