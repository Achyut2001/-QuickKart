import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';

const authService = {
  async register(userData) {
    try {
      const response = await axios.post(`${API_BASE_URL}/api/auth/register`, userData);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Registration failed');
    }
  },

  async login(email, password) {
    try {
      const response = await axios.post(`${API_BASE_URL}/api/auth/login`, {
        email,
        password,
      });
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Login failed');
    }
  },

  async validateToken(token) {
    try {
      const response = await axios.post(`${API_BASE_URL}/api/auth/validate`, null, {
        params: { token },
      });
      return response.data;
    } catch (error) {
      throw new Error('Token validation failed');
    }
  },

  async getUsernameFromToken(token) {
    try {
      const response = await axios.get(`${API_BASE_URL}/api/auth/user/token`, {
        params: { token },
      });
      return response.data;
    } catch (error) {
      throw new Error('Failed to get username from token');
    }
  },
};

export { authService };
