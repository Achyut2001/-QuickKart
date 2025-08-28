import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';

const searchService = {
  async searchProducts(searchParams) {
    try {
      const response = await axios.post(`${API_BASE_URL}/api/search/products`, searchParams);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Search failed');
    }
  },

  async searchByCategory(category) {
    try {
      const response = await axios.get(`${API_BASE_URL}/api/search/products/category/${category}`);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Category search failed');
    }
  },

  async searchByBrand(brand) {
    try {
      const response = await axios.get(`${API_BASE_URL}/api/search/products/brand/${brand}`);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Brand search failed');
    }
  },

  async getProductById(productId) {
    try {
      const response = await axios.get(`${API_BASE_URL}/api/search/products/${productId}`);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Product not found');
    }
  },
};

export { searchService };
