import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import { Search, Users, Trophy, Home, Calendar } from 'lucide-react';
import './Header.css';

const Header: React.FC = () => {
  const location = useLocation();

  return (
    <header className="header">
      <div className="container">
        <div className="header-content">
          <Link to="/" className="logo">
            <img src="/logo.png" alt="FootBase Logo" className="logo-image" />
            <span>FootBase</span>
          </Link>
          
          <nav className="nav">
            <Link 
              to="/" 
              className={`nav-link ${location.pathname === '/' ? 'active' : ''}`}
            >
              <Home size={18} />
              Ana Sayfa
            </Link>
            <Link 
              to="/players" 
              className={`nav-link ${location.pathname === '/players' ? 'active' : ''}`}
            >
              <Users size={18} />
              Futbolcular
            </Link>
            <Link 
              to="/teams" 
              className={`nav-link ${location.pathname === '/teams' ? 'active' : ''}`}
            >
              <Trophy size={18} />
              Kulüpler
            </Link>
            <Link 
              to="/matches" 
              className={`nav-link ${location.pathname === '/matches' ? 'active' : ''}`}
            >
              <Calendar size={18} />
              Maçlar
            </Link>
          </nav>

          <div className="search-container">
            <Search size={20} className="search-icon" />
            <input 
              type="text" 
              placeholder="Futbolcu, kulüp ara..." 
              className="search-input"
            />
          </div>
        </div>
      </div>
    </header>
  );
};

export default Header;
