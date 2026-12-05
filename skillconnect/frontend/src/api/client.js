import axios from 'axios';
const token = () => localStorage.getItem('skillconnect_token');
export const authApi = axios.create({ baseURL: import.meta.env.VITE_AUTH_API || 'http://localhost:8083/api' });
export const courseApi = axios.create({ baseURL: import.meta.env.VITE_COURSE_API || 'http://localhost:8081/api' });
export const enrollmentApi = axios.create({ baseURL: import.meta.env.VITE_ENROLLMENT_API || 'http://localhost:8082/api' });
[courseApi, enrollmentApi].forEach(api => api.interceptors.request.use(config => {
  const value = token(); if (value) config.headers.Authorization = `Bearer ${value}`; return config;
}));
export const errorMessage = error => error?.response?.data?.message || error?.response?.data?.error || error.message || 'Something went wrong';
