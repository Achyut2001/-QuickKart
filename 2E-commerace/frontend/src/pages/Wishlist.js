import React, { useState, useEffect } from 'react';
import { useAuth } from '../contexts/AuthContext';
import { wishlistService } from '../services/wishlistService';
import { Star, Heart, ShoppingCart, Trash2, Eye } from 'lucide-react';
import { useQuery, useMutation, useQueryClient } from 'react-query';
import toast from 'react-hot-toast';

const Wishlist = () => {
  const { user, token } = useAuth();
  const queryClient = useQueryClient();
  const [selectedItems, setSelectedItems] = useState([]);

  const { data: wishlistItems, isLoading, error } = useQuery(
    ['wishlist', user?.id],
    () => wishlistService.getUserWishlist(user.id, token),
    {
      enabled: !!user?.id && !!token,
    }
  );

  const removeFromWishlistMutation = useMutation(
    (itemId) => wishlistService.removeFromWishlist(itemId, token),
    {
      onSuccess: () => {
        queryClient.invalidateQueries(['wishlist']);
        toast.success('Item removed from wishlist');
      },
      onError: (error) => {
        toast.error(error.message || 'Failed to remove item');
      },
    }
  );

  // Mock data for demonstration
  const mockWishlistItems = [
    {
      id: 1,
      productId: '1',
      name: 'Wireless Bluetooth Headphones',
      price: 99.99,
      originalPrice: 129.99,
      rating: 4.5,
      reviews: 128,
      image: 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400&h=400&fit=crop',
      category: 'Electronics',
      brand: 'TechSound',
      addedDate: '2024-01-15',
    },
    {
      id: 2,
      productId: '2',
      name: 'Smart Fitness Watch',
      price: 199.99,
      originalPrice: 249.99,
      rating: 4.3,
      reviews: 89,
      image: 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400&h=400&fit=crop',
      category: 'Electronics',
      brand: 'FitTech',
      addedDate: '2024-01-10',
    },
    {
      id: 3,
      productId: '3',
      name: 'Organic Cotton T-Shirt',
      price: 29.99,
      originalPrice: 39.99,
      rating: 4.7,
      reviews: 256,
      image: 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400&h=400&fit=crop',
      category: 'Fashion',
      brand: 'EcoWear',
      addedDate: '2024-01-08',
    },
  ];

  const items = wishlistItems || mockWishlistItems;

  const handleSelectItem = (itemId) => {
    setSelectedItems(prev => 
      prev.includes(itemId) 
        ? prev.filter(id => id !== itemId)
        : [...prev, itemId]
    );
  };

  const handleSelectAll = () => {
    if (selectedItems.length === items.length) {
      setSelectedItems([]);
    } else {
      setSelectedItems(items.map(item => item.id));
    }
  };

  const handleRemoveSelected = () => {
    if (selectedItems.length === 0) {
      toast.error('Please select items to remove');
      return;
    }

    if (window.confirm(`Are you sure you want to remove ${selectedItems.length} item(s) from your wishlist?`)) {
      selectedItems.forEach(itemId => {
        removeFromWishlistMutation.mutate(itemId);
      });
      setSelectedItems([]);
    }
  };

  const handleRemoveItem = (itemId) => {
    if (window.confirm('Are you sure you want to remove this item from your wishlist?')) {
      removeFromWishlistMutation.mutate(itemId);
    }
  };

  if (isLoading) {
    return (
      <div className="min-h-screen bg-gray-50 py-8">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="animate-pulse">
            <div className="h-8 bg-gray-200 rounded w-1/4 mb-8"></div>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {[...Array(6)].map((_, i) => (
                <div key={i} className="bg-white rounded-lg shadow-sm p-4">
                  <div className="bg-gray-200 h-48 rounded mb-4"></div>
                  <div className="space-y-2">
                    <div className="bg-gray-200 h-4 rounded"></div>
                    <div className="bg-gray-200 h-4 rounded w-3/4"></div>
                    <div className="bg-gray-200 h-4 rounded w-1/2"></div>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="min-h-screen bg-gray-50 py-8">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center py-12">
            <p className="text-red-600">Error loading wishlist. Please try again.</p>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900 mb-4">My Wishlist</h1>
          <p className="text-lg text-gray-600">
            Save products you love and track their prices
          </p>
        </div>

        {/* Actions Bar */}
        {items.length > 0 && (
          <div className="bg-white rounded-lg shadow-sm p-4 mb-6">
            <div className="flex flex-col sm:flex-row items-center justify-between gap-4">
              <div className="flex items-center space-x-4">
                <label className="flex items-center">
                  <input
                    type="checkbox"
                    checked={selectedItems.length === items.length}
                    onChange={handleSelectAll}
                    className="h-4 w-4 text-primary-600 focus:ring-primary-500 border-gray-300 rounded"
                  />
                  <span className="ml-2 text-sm text-gray-700">
                    Select All ({selectedItems.length}/{items.length})
                  </span>
                </label>
              </div>
              
              <div className="flex space-x-3">
                <button
                  onClick={handleRemoveSelected}
                  disabled={selectedItems.length === 0}
                  className="btn-secondary flex items-center disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  <Trash2 className="h-4 w-4 mr-2" />
                  Remove Selected
                </button>
              </div>
            </div>
          </div>
        )}

        {/* Wishlist Items */}
        {items.length === 0 ? (
          <div className="text-center py-16">
            <div className="w-24 h-24 bg-gray-100 rounded-full flex items-center justify-center mx-auto mb-6">
              <Heart className="h-12 w-12 text-gray-400" />
            </div>
            <h3 className="text-xl font-semibold text-gray-900 mb-2">Your wishlist is empty</h3>
            <p className="text-gray-600 mb-6">
              Start adding products you love to your wishlist
            </p>
            <a
              href="/search"
              className="btn-primary inline-flex items-center"
            >
              Browse Products
            </a>
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {items.map((item) => (
              <div key={item.id} className="group">
                <div className="bg-white rounded-lg shadow-sm hover:shadow-md transition-shadow duration-200 overflow-hidden">
                  <div className="relative">
                    <img
                      src={item.image}
                      alt={item.name}
                      className="w-full h-48 object-cover group-hover:scale-105 transition-transform duration-200"
                    />
                    <div className="absolute top-2 right-2">
                      <button className="p-2 bg-white rounded-full shadow-md hover:bg-gray-100 transition-colors">
                        <Heart className="h-5 w-5 text-red-500 fill-current" />
                      </button>
                    </div>
                    {item.originalPrice > item.price && (
                      <div className="absolute top-2 left-2">
                        <span className="bg-red-500 text-white text-xs px-2 py-1 rounded-full">
                          {Math.round(((item.originalPrice - item.price) / item.originalPrice) * 100)}% OFF
                        </span>
                      </div>
                    )}
                  </div>
                  
                  <div className="p-4">
                    <div className="flex items-center justify-between mb-2">
                      <div className="flex items-center">
                        {[...Array(5)].map((_, i) => (
                          <Star
                            key={i}
                            className={`h-4 w-4 ${
                              i < Math.floor(item.rating)
                                ? 'text-yellow-400 fill-current'
                                : 'text-gray-300'
                            }`}
                          />
                        ))}
                      </div>
                      <span className="text-sm text-gray-500">
                        ({item.reviews})
                      </span>
                    </div>
                    
                    <h3 className="font-semibold text-gray-900 mb-2 line-clamp-2">
                      {item.name}
                    </h3>
                    
                    <div className="flex items-center justify-between mb-3">
                      <div className="flex items-center space-x-2">
                        <span className="text-lg font-bold text-gray-900">
                          ${item.price}
                        </span>
                        {item.originalPrice > item.price && (
                          <span className="text-sm text-gray-500 line-through">
                            ${item.originalPrice}
                          </span>
                        )}
                      </div>
                      <div className="flex space-x-2">
                        <span className="text-xs text-gray-500 bg-gray-100 px-2 py-1 rounded">
                          {item.category}
                        </span>
                        <span className="text-xs text-gray-500 bg-gray-100 px-2 py-1 rounded">
                          {item.brand}
                        </span>
                      </div>
                    </div>
                    
                    <div className="text-xs text-gray-500 mb-3">
                      Added on {new Date(item.addedDate).toLocaleDateString()}
                    </div>
                    
                    <div className="flex space-x-2">
                      <button className="flex-1 btn-primary flex items-center justify-center py-2">
                        <ShoppingCart className="h-4 w-4 mr-2" />
                        Add to Cart
                      </button>
                      <button className="p-2 border border-gray-300 rounded hover:bg-gray-50 transition-colors">
                        <Eye className="h-4 w-4 text-gray-600" />
                      </button>
                      <button 
                        onClick={() => handleRemoveItem(item.id)}
                        className="p-2 border border-gray-300 rounded hover:bg-gray-50 transition-colors"
                      >
                        <Trash2 className="h-4 w-4 text-gray-600" />
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default Wishlist;
