import React from 'react';
import { Link } from 'react-router-dom';
import { Users, Trophy, Star, TrendingUp, Calendar } from 'lucide-react';
import './Home.css';

const Home: React.FC = () => {
  const featuredPlayers = [
    {
      id: 1,
      name: 'Lionel Messi',
      position: 'Forvet',
      team: 'Inter Miami',
      rating: 4.9,
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 2,
      name: 'Cristiano Ronaldo',
      position: 'Forvet',
      team: 'Al Nassr',
      rating: 4.8,
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 3,
      name: 'Kylian Mbappé',
      position: 'Forvet',
      team: 'Real Madrid',
      rating: 4.7,
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 4,
      name: 'Erling Haaland',
      position: 'Forvet',
      team: 'Manchester City',
      rating: 4.6,
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    }
  ];

  const stats = [
    { number: '50,000+', label: 'Futbolcu', icon: Users },
    { number: '2,000+', label: 'Kulüp', icon: Trophy },
    { number: '100,000+', label: 'Değerlendirme', icon: Star },
    { number: '1M+', label: 'Futbolsever', icon: TrendingUp }
  ];

  return (
    <div className="home">
      <section className="hero">
        <div className="container">
          <h1>FootBase'e Hoş Geldiniz</h1>
          <p>Futbolseverlere yönelik kapsamlı multimedya veritabanı ve etkileşimli platform</p>
          <div className="search-section">
            <div className="search-bar">
              <input 
                type="text" 
                placeholder="Futbolcu veya kulüp ara..." 
                className="search-input"
              />
              <button className="btn btn-primary">Ara</button>
            </div>
          </div>
        </div>
      </section>

      <section className="stats-section">
        <div className="container">
          <div className="stats-grid">
            {stats.map((stat, index) => (
              <div key={index} className="stat-card">
                <stat.icon size={32} className="stat-icon" />
                <div className="stat-number">{stat.number}</div>
                <div className="stat-label">{stat.label}</div>
              </div>
            ))}
          </div>
        </div>
      </section>

      <section className="featured-section">
        <div className="container">
          <h2 className="section-title">Öne Çıkan Futbolcular</h2>
          <div className="players-grid">
            {featuredPlayers.map((player) => (
              <Link key={player.id} to={`/player/${player.id}`} className="player-card">
                <img 
                  src={player.image} 
                  alt={player.name}
                  className="player-image"
                />
                <div className="player-info">
                  <h3 className="player-name">{player.name}</h3>
                  <p className="player-position">{player.position}</p>
                  <p className="player-team">{player.team}</p>
                  <div className="player-rating">
                    <div className="rating-stars">
                      {[...Array(5)].map((_, i) => (
                        <Star 
                          key={i} 
                          size={16} 
                          fill={i < Math.floor(player.rating) ? '#fbbf24' : 'none'}
                        />
                      ))}
                    </div>
                    <span className="rating-text">{player.rating}</span>
                  </div>
                </div>
              </Link>
            ))}
          </div>
          <div className="text-center" style={{ marginTop: '2rem' }}>
            <Link to="/players" className="btn btn-primary">
              Tüm Futbolcuları Gör
            </Link>
          </div>
        </div>
      </section>

      <section className="matches-preview-section">
        <div className="container">
          <h2 className="section-title">Bugünün Maçları</h2>
          <div className="matches-preview">
            <div className="match-preview-card">
              <div className="match-teams">
                <div className="team">
                  <img src="https://logos-world.net/wp-content/uploads/2020/06/Real-Madrid-Logo.png" alt="Real Madrid" className="team-logo" />
                  <span>Real Madrid</span>
                </div>
                <div className="vs">VS</div>
                <div className="team">
                  <span>Barcelona</span>
                  <img src="https://logos-world.net/wp-content/uploads/2020/06/Barcelona-Logo.png" alt="Barcelona" className="team-logo" />
                </div>
              </div>
              <div className="match-info">
                <div className="match-time">21:00</div>
                <div className="match-venue">Santiago Bernabéu</div>
              </div>
            </div>
          </div>
          <div className="text-center" style={{ marginTop: '2rem' }}>
            <Link to="/matches" className="btn btn-secondary">
              <Calendar size={18} />
              Tüm Maçları Gör
            </Link>
          </div>
        </div>
      </section>

      <section className="features-section">
        <div className="container">
          <h2 className="section-title">Neden FootBase?</h2>
          <div className="features-grid">
            <div className="feature-card">
              <Users size={48} className="feature-icon" />
              <h3>Kapsamlı Veritabanı</h3>
              <p>Futbolcu, kulüp, turnuva ve maç verileri için CRUD işlemleri</p>
            </div>
            <div className="feature-card">
              <Star size={48} className="feature-icon" />
              <h3>Puanlama ve Yorum Sistemi</h3>
              <p>Oyuncuları ve maçları puanlayın, yorum yapın ve favorilere ekleyin</p>
            </div>
            <div className="feature-card">
              <TrendingUp size={48} className="feature-icon" />
              <h3>Kişiselleştirilmiş Öneriler</h3>
              <p>Geçmiş etkileşimlerinize dayalı akıllı içerik önerileri</p>
            </div>
          </div>
        </div>
      </section>
    </div>
  );
};

export default Home;
