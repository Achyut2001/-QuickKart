import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';

const wishlistService = {
  async getUserWishlist(userId, token) {
    try {
      const response = await axios.get(`${API_BASE_URL}/api/wishlist/${userId}`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to fetch wishlist');
    }
  },

  async addToWishlist(wishlistData, token) {
    try {
      const response = await axios.post(`${API_BASE_URL}/api/wishlist/add`, wishlistData, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to add to wishlist');
    }
  },

  async removeFromWishlist(itemId, token) {
    try {
      const response = await axios.delete(`${API_BASE_URL}/api/wishlist/remove/${itemId}`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to remove from wishlist');
    }
  },
};

export { wishlistService };
