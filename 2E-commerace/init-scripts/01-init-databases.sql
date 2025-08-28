-- Initialize databases for E-commerce Microservices
-- This script runs when the PostgreSQL container starts for the first time

-- Create auth service database
CREATE DATABASE ecommerce_auth;

-- Create location service database  
CREATE DATABASE ecommerce_location;

-- Create search service database
CREATE DATABASE ecommerce_search;

-- Create wishlist service database
CREATE DATABASE ecommerce_wishlist;

-- Create recommendation service database
CREATE DATABASE ecommerce_recommendation;

-- Grant privileges to postgres user
GRANT ALL PRIVILEGES ON DATABASE ecommerce_auth TO postgres;
GRANT ALL PRIVILEGES ON DATABASE ecommerce_location TO postgres;
GRANT ALL PRIVILEGES ON DATABASE ecommerce_search TO postgres;
GRANT ALL PRIVILEGES ON DATABASE ecommerce_wishlist TO postgres;
GRANT ALL PRIVILEGES ON DATABASE ecommerce_recommendation TO postgres;
