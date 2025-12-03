import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Search, Filter, Star } from 'lucide-react';
import { oyuncuAPI } from '../services/api';
import './Players.css';

interface Player {
  id: number;
  ad: string;
  pozisyon: string;
  takim?: {
    id: number;
    ad: string;
    logo?: string;
  };
  yas: number;
  milliyet: string;
  gorsel?: string;
  goller: number;
  asistler: number;
  formaNumarasi: number;
}

const Players: React.FC = () => {
  const [players, setPlayers] = useState<Player[]>([]);
  const [filteredPlayers, setFilteredPlayers] = useState<Player[]>([]);
  const [searchTerm, setSearchTerm] = useState('');
  const [positionFilter, setPositionFilter] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const pozisyonMap: { [key: string]: string } = {
    'KALECI': 'Kaleci',
    'DEFANS': 'Defans',
    'ORTA_SAHA': 'Orta Saha',
    'FORVET': 'Forvet'
  };

  useEffect(() => {
    const yukleOyuncular = async () => {
      try {
        setLoading(true);
        setError(null);
        const pozisyonParam = positionFilter ? positionFilter.toUpperCase().replace(' ', '_') : undefined;
        const response = await oyuncuAPI.listele(0, 100, pozisyonParam, undefined, searchTerm || undefined);
        const oyuncuListesi = response.content || [];
        setPlayers(oyuncuListesi);
        setFilteredPlayers(oyuncuListesi);
      } catch (err) {
        console.error('Oyuncular yüklenemedi:', err);
        setError('Oyuncular yüklenirken bir hata oluştu. Backend çalışıyor mu?');
        setPlayers([]);
        setFilteredPlayers([]);
      } finally {
        setLoading(false);
      }
    };

    yukleOyuncular();
  }, [searchTerm, positionFilter]);

  const positions = Array.from(new Set(players.map(p => pozisyonMap[p.pozisyon] || p.pozisyon)));

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Oyuncular yükleniyor...</div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="container">
        <div className="error" style={{ color: 'red', padding: '20px', textAlign: 'center' }}>
          {error}
        </div>
      </div>
    );
  }

  return (
    <div className="players-page">
      <div className="container">
        <div className="page-header">
          <h1>Futbolcular</h1>
          <p>Dünyanın en iyi futbolcularını keşfedin ve değerlendirin</p>
        </div>

        <div className="filters-section">
          <div className="search-container">
            <Search size={20} className="search-icon" />
            <input
              type="text"
              placeholder="Oyuncu, takım veya ülke ara..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              className="search-input"
            />
          </div>

          <div className="filters">
            <div className="filter-group">
              <label>Pozisyon:</label>
              <select
                value={positionFilter}
                onChange={(e) => setPositionFilter(e.target.value)}
                className="filter-select"
              >
                <option value="">Tümü</option>
                <option value="KALECI">Kaleci</option>
                <option value="DEFANS">Defans</option>
                <option value="ORTA_SAHA">Orta Saha</option>
                <option value="FORVET">Forvet</option>
              </select>
            </div>
          </div>
        </div>

        <div className="results-info">
          <p>{filteredPlayers.length} oyuncu bulundu</p>
        </div>

        <div className="players-grid">
          {filteredPlayers.map((player) => (
            <Link key={player.id} to={`/player/${player.id}`} className="player-card">
              <img 
                src={player.gorsel || 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'} 
                alt={player.ad}
                className="player-image"
                onError={(e) => {
                  e.currentTarget.src = 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face';
                }}
              />
              <div className="player-info">
                <h3 className="player-name">{player.ad}</h3>
                <p className="player-position">{pozisyonMap[player.pozisyon] || player.pozisyon}</p>
                <p className="player-team">{player.takim?.ad || 'Takım Yok'}</p>
                <p className="player-nationality">{player.milliyet}</p>
                <p className="player-age">{player.yas} yaş</p>
                <p className="player-number">Forma No: {player.formaNumarasi}</p>
                <p className="player-stats">Goller: {player.goller} | Asistler: {player.asistler}</p>
              </div>
            </Link>
          ))}
        </div>

        {filteredPlayers.length === 0 && !loading && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun oyuncu bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Players;
