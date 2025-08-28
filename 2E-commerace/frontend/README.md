# E-commerce Frontend

A modern, responsive React.js frontend application for the E-commerce Microservices Platform. Built with React 18, Tailwind CSS, and modern web technologies.

## 🚀 Features

- **Modern React 18** with Hooks and Context API
- **Responsive Design** optimized for all devices
- **Tailwind CSS** for utility-first styling
- **React Router** for client-side routing
- **React Query** for server state management
- **Form Handling** with React Hook Form
- **Toast Notifications** with React Hot Toast
- **Icon System** with Lucide React
- **Authentication** with JWT tokens
- **Protected Routes** for authenticated users
- **Product Search** with advanced filtering
- **Wishlist Management** for saved products
- **User Profile** management
- **Responsive Navigation** with mobile menu

## 🛠️ Tech Stack

- **Frontend Framework**: React 18.2.0
- **Build Tool**: Create React App
- **Styling**: Tailwind CSS 3.3.6
- **Routing**: React Router DOM 6.8.1
- **State Management**: React Context API + React Query 3.39.3
- **HTTP Client**: Axios 1.6.0
- **Forms**: React Hook Form 7.48.2
- **Notifications**: React Hot Toast 2.4.1
- **Icons**: Lucide React 0.294.0
- **CSS Utilities**: clsx + tailwind-merge

## 📁 Project Structure

```
frontend/
├── public/
│   └── index.html                 # Main HTML file
├── src/
│   ├── components/                 # Reusable components
│   │   ├── Auth/                  # Authentication components
│   │   │   └── ProtectedRoute.js  # Route protection
│   │   └── Layout/                # Layout components
│   │       ├── Header.js          # Navigation header
│   │       ├── Footer.js          # Site footer
│   │       └── Layout.js          # Main layout wrapper
│   ├── contexts/                  # React contexts
│   │   └── AuthContext.js         # Authentication context
│   ├── pages/                     # Page components
│   │   ├── Auth/                  # Authentication pages
│   │   │   ├── Login.js           # User login
│   │   │   └── Register.js        # User registration
│   │   ├── Home.js                # Homepage
│   │   ├── ProductSearch.js       # Product search & listing
│   │   ├── ProductDetail.js       # Product details
│   │   ├── Wishlist.js            # User wishlist
│   │   └── Profile.js             # User profile
│   ├── services/                  # API services
│   │   ├── authService.js         # Authentication API
│   │   ├── searchService.js       # Product search API
│   │   └── wishlistService.js     # Wishlist API
│   ├── App.js                     # Main app component
│   ├── index.js                   # App entry point
│   └── index.css                  # Global styles
├── package.json                   # Dependencies & scripts
├── tailwind.config.js             # Tailwind configuration
├── postcss.config.js              # PostCSS configuration
└── README.md                      # This file
```

## 🚀 Getting Started

### Prerequisites

- Node.js 16+ and npm/yarn
- Backend microservices running (see main README)
- Modern web browser

### Installation

1. **Navigate to the frontend directory:**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   # or
   yarn install
   ```

3. **Start the development server:**
   ```bash
   npm start
   # or
   yarn start
   ```

4. **Open your browser:**
   Navigate to [http://localhost:3000](http://localhost:3000)

### Build for Production

```bash
npm run build
# or
yarn build
```

The build artifacts will be stored in the `build/` directory.

## 🔧 Configuration

### Environment Variables

Create a `.env` file in the frontend directory:

```env
REACT_APP_API_URL=http://localhost:8080
```

### Tailwind CSS

The project uses Tailwind CSS with custom configuration:

- **Primary Colors**: Blue-based color scheme
- **Secondary Colors**: Gray-based color scheme
- **Custom Components**: Pre-built button, input, and card styles
- **Responsive Design**: Mobile-first approach

### API Configuration

The frontend is configured to communicate with the backend microservices through the API Gateway at `http://localhost:8080`.

## 📱 Pages & Features

### 1. **Homepage** (`/`)
- Hero section with call-to-action
- Featured products showcase
- Category browsing
- Company features and benefits

### 2. **Authentication** (`/login`, `/register`)
- User registration and login
- Form validation
- JWT token management
- Protected route handling

### 3. **Product Search** (`/search`)
- Advanced search functionality
- Category and brand filtering
- Price range filtering
- Rating-based filtering
- Grid and list view modes
- Responsive product cards

### 4. **Product Details** (`/product/:id`)
- Detailed product information
- Image gallery with thumbnails
- Product specifications
- Add to cart functionality
- Add to wishlist
- Related products

### 5. **Wishlist** (`/wishlist`)
- Saved products management
- Bulk operations (select all, remove selected)
- Individual item removal
- Add to cart from wishlist

### 6. **User Profile** (`/profile`)
- Personal information management
- Editable profile fields
- Account settings
- Password change options

## 🎨 Design System

### Color Palette
- **Primary**: Blue shades (#3B82F6 to #1E3A8A)
- **Secondary**: Gray shades (#F8FAFC to #0F172A)
- **Success**: Green (#10B981)
- **Warning**: Yellow (#F59E0B)
- **Error**: Red (#EF4444)

### Typography
- **Font Family**: Inter (Google Fonts)
- **Headings**: Bold weights (600, 700)
- **Body**: Regular weight (400)
- **Captions**: Light weight (300)

### Components
- **Buttons**: Primary, secondary, and outline variants
- **Cards**: Product cards with hover effects
- **Forms**: Consistent input styling
- **Navigation**: Responsive header with mobile menu

## 🔒 Authentication & Security

- **JWT Token Management**: Secure token storage and validation
- **Protected Routes**: Automatic redirection for unauthenticated users
- **Form Validation**: Client-side and server-side validation
- **Secure API Calls**: Token-based authentication headers

## 📱 Responsive Design

- **Mobile-First**: Optimized for mobile devices
- **Breakpoints**: Tailwind CSS responsive utilities
- **Touch-Friendly**: Optimized for touch interactions
- **Progressive Enhancement**: Core functionality works on all devices

## 🚀 Performance Features

- **Code Splitting**: Route-based code splitting
- **Lazy Loading**: Images and components
- **React Query**: Efficient data fetching and caching
- **Optimized Builds**: Production-ready builds with optimization

## 🧪 Testing

```bash
# Run tests
npm test

# Run tests with coverage
npm test -- --coverage

# Run tests in watch mode
npm test -- --watch
```

## 📦 Build & Deployment

### Development
```bash
npm start
```

### Production Build
```bash
npm run build
```

### Testing Build
```bash
npm test
```

## 🔧 Customization

### Adding New Pages
1. Create a new component in `src/pages/`
2. Add the route in `src/App.js`
3. Update navigation if needed

### Adding New Components
1. Create component in `src/components/`
2. Export the component
3. Import and use in pages

### Styling Customization
1. Modify `tailwind.config.js` for theme changes
2. Add custom CSS in `src/index.css`
3. Use Tailwind utility classes for component styling

## 🌐 Browser Support

- **Modern Browsers**: Chrome, Firefox, Safari, Edge (latest versions)
- **Mobile Browsers**: iOS Safari, Chrome Mobile
- **IE**: Not supported (React 18 requirement)

## 📱 Mobile Features

- **Touch Gestures**: Swipe and tap interactions
- **Responsive Navigation**: Collapsible mobile menu
- **Optimized Images**: Responsive image loading
- **Touch-Friendly Buttons**: Appropriate sizing for mobile

## 🔍 SEO Features

- **Meta Tags**: Dynamic meta information
- **Structured Data**: Product schema markup
- **Clean URLs**: SEO-friendly routing
- **Performance**: Core Web Vitals optimization

## 🚀 Future Enhancements

- **PWA Support**: Progressive Web App features
- **Offline Support**: Service worker implementation
- **Advanced Search**: Elasticsearch integration
- **Real-time Updates**: WebSocket integration
- **Analytics**: User behavior tracking
- **A/B Testing**: Feature flag implementation
- **Internationalization**: Multi-language support

## 🐛 Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```bash
   # Kill process on port 3000
   npx kill-port 3000
   ```

2. **Build Errors**
   ```bash
   # Clear cache and reinstall
   rm -rf node_modules package-lock.json
   npm install
   ```

3. **API Connection Issues**
   - Verify backend services are running
   - Check API Gateway configuration
   - Verify CORS settings

### Development Tips

- Use React Developer Tools for debugging
- Enable React Strict Mode for better error detection
- Use Tailwind CSS IntelliSense extension in VS Code
- Monitor network requests in browser DevTools

## 📚 Additional Resources

- [React Documentation](https://reactjs.org/docs/)
- [Tailwind CSS Documentation](https://tailwindcss.com/docs)
- [React Router Documentation](https://reactrouter.com/)
- [React Query Documentation](https://react-query.tanstack.com/)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

For issues and questions:
1. Check the troubleshooting section
2. Review the component documentation
3. Check browser console for errors
4. Verify API connectivity
5. Review the main project README for backend setup
