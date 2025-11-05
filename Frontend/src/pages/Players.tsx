import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Search, Filter, Star } from 'lucide-react';
import './Players.css';

interface Player {
  id: number;
  name: string;
  position: string;
  team: string;
  rating: number;
  age: number;
  nationality: string;
  image: string;
}

const Players: React.FC = () => {
  const [players, setPlayers] = useState<Player[]>([]);
  const [filteredPlayers, setFilteredPlayers] = useState<Player[]>([]);
  const [searchTerm, setSearchTerm] = useState('');
  const [positionFilter, setPositionFilter] = useState('');
  const [teamFilter, setTeamFilter] = useState('');
  const [loading, setLoading] = useState(true);

  // Mock data - gerçek uygulamada API'den gelecek
  const mockPlayers: Player[] = [
    {
      id: 1,
      name: 'Lionel Messi',
      position: 'Forvet',
      team: 'Inter Miami',
      rating: 4.9,
      age: 36,
      nationality: 'Arjantin',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 2,
      name: 'Cristiano Ronaldo',
      position: 'Forvet',
      team: 'Al Nassr',
      rating: 4.8,
      age: 39,
      nationality: 'Portekiz',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 3,
      name: 'Kylian Mbappé',
      position: 'Forvet',
      team: 'Real Madrid',
      rating: 4.7,
      age: 25,
      nationality: 'Fransa',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 4,
      name: 'Erling Haaland',
      position: 'Forvet',
      team: 'Manchester City',
      rating: 4.6,
      age: 23,
      nationality: 'Norveç',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 5,
      name: 'Kevin De Bruyne',
      position: 'Orta Saha',
      team: 'Manchester City',
      rating: 4.5,
      age: 32,
      nationality: 'Belçika',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 6,
      name: 'Luka Modrić',
      position: 'Orta Saha',
      team: 'Real Madrid',
      rating: 4.4,
      age: 38,
      nationality: 'Hırvatistan',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 7,
      name: 'Virgil van Dijk',
      position: 'Defans',
      team: 'Liverpool',
      rating: 4.3,
      age: 32,
      nationality: 'Hollanda',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    },
    {
      id: 8,
      name: 'Manuel Neuer',
      position: 'Kaleci',
      team: 'Bayern Munich',
      rating: 4.2,
      age: 37,
      nationality: 'Almanya',
      image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=300&h=300&fit=crop&crop=face'
    }
  ];

  useEffect(() => {
    // Simulate API call
    setTimeout(() => {
      setPlayers(mockPlayers);
      setFilteredPlayers(mockPlayers);
      setLoading(false);
    }, 1000);
  }, []);

  useEffect(() => {
    let filtered = players;

    if (searchTerm) {
      filtered = filtered.filter(player =>
        player.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
        player.team.toLowerCase().includes(searchTerm.toLowerCase()) ||
        player.nationality.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    if (positionFilter) {
      filtered = filtered.filter(player => player.position === positionFilter);
    }

    if (teamFilter) {
      filtered = filtered.filter(player => player.team === teamFilter);
    }

    setFilteredPlayers(filtered);
  }, [players, searchTerm, positionFilter, teamFilter]);

  const positions = Array.from(new Set(players.map(p => p.position)));
  const teams = Array.from(new Set(players.map(p => p.team)));

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Oyuncular yükleniyor...</div>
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
                {positions.map(position => (
                  <option key={position} value={position}>{position}</option>
                ))}
              </select>
            </div>

            <div className="filter-group">
              <label>Takım:</label>
              <select
                value={teamFilter}
                onChange={(e) => setTeamFilter(e.target.value)}
                className="filter-select"
              >
                <option value="">Tümü</option>
                {teams.map(team => (
                  <option key={team} value={team}>{team}</option>
                ))}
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
                src={player.image} 
                alt={player.name}
                className="player-image"
              />
              <div className="player-info">
                <h3 className="player-name">{player.name}</h3>
                <p className="player-position">{player.position}</p>
                <p className="player-team">{player.team}</p>
                <p className="player-nationality">{player.nationality}</p>
                <p className="player-age">{player.age} yaş</p>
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

        {filteredPlayers.length === 0 && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun oyuncu bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Players;
