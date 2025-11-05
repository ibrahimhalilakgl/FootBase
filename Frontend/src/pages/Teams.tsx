import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Search, Trophy, Star, Users } from 'lucide-react';
import './Teams.css';

interface Team {
  id: number;
  name: string;
  league: string;
  country: string;
  rating: number;
  founded: number;
  stadium: string;
  logo: string;
  playersCount: number;
}

const Teams: React.FC = () => {
  const [teams, setTeams] = useState<Team[]>([]);
  const [filteredTeams, setFilteredTeams] = useState<Team[]>([]);
  const [searchTerm, setSearchTerm] = useState('');
  const [leagueFilter, setLeagueFilter] = useState('');
  const [countryFilter, setCountryFilter] = useState('');
  const [loading, setLoading] = useState(true);

  // Mock data - gerçek uygulamada API'den gelecek
  const mockTeams: Team[] = [
    {
      id: 1,
      name: 'Real Madrid',
      league: 'La Liga',
      country: 'İspanya',
      rating: 4.8,
      founded: 1902,
      stadium: 'Santiago Bernabéu',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Real-Madrid-Logo.png',
      playersCount: 25
    },
    {
      id: 2,
      name: 'Barcelona',
      league: 'La Liga',
      country: 'İspanya',
      rating: 4.7,
      founded: 1899,
      stadium: 'Camp Nou',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Barcelona-Logo.png',
      playersCount: 28
    },
    {
      id: 3,
      name: 'Manchester City',
      league: 'Premier League',
      country: 'İngiltere',
      rating: 4.6,
      founded: 1880,
      stadium: 'Etihad Stadium',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Manchester-City-Logo.png',
      playersCount: 26
    },
    {
      id: 4,
      name: 'Bayern Munich',
      league: 'Bundesliga',
      country: 'Almanya',
      rating: 4.5,
      founded: 1900,
      stadium: 'Allianz Arena',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Bayern-Munich-Logo.png',
      playersCount: 24
    },
    {
      id: 5,
      name: 'Paris Saint-Germain',
      league: 'Ligue 1',
      country: 'Fransa',
      rating: 4.4,
      founded: 1970,
      stadium: 'Parc des Princes',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Paris-Saint-Germain-Logo.png',
      playersCount: 27
    },
    {
      id: 6,
      name: 'Liverpool',
      league: 'Premier League',
      country: 'İngiltere',
      rating: 4.3,
      founded: 1892,
      stadium: 'Anfield',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Liverpool-Logo.png',
      playersCount: 25
    },
    {
      id: 7,
      name: 'Juventus',
      league: 'Serie A',
      country: 'İtalya',
      rating: 4.2,
      founded: 1897,
      stadium: 'Allianz Stadium',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/Juventus-Logo.png',
      playersCount: 23
    },
    {
      id: 8,
      name: 'AC Milan',
      league: 'Serie A',
      country: 'İtalya',
      rating: 4.1,
      founded: 1899,
      stadium: 'San Siro',
      logo: 'https://logos-world.net/wp-content/uploads/2020/06/AC-Milan-Logo.png',
      playersCount: 26
    }
  ];

  useEffect(() => {
    // Simulate API call
    setTimeout(() => {
      setTeams(mockTeams);
      setFilteredTeams(mockTeams);
      setLoading(false);
    }, 1000);
  }, []);

  useEffect(() => {
    let filtered = teams;

    if (searchTerm) {
      filtered = filtered.filter(team =>
        team.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
        team.league.toLowerCase().includes(searchTerm.toLowerCase()) ||
        team.country.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    if (leagueFilter) {
      filtered = filtered.filter(team => team.league === leagueFilter);
    }

    if (countryFilter) {
      filtered = filtered.filter(team => team.country === countryFilter);
    }

    setFilteredTeams(filtered);
  }, [teams, searchTerm, leagueFilter, countryFilter]);

  const leagues = Array.from(new Set(teams.map(t => t.league)));
  const countries = Array.from(new Set(teams.map(t => t.country)));

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Takımlar yükleniyor...</div>
      </div>
    );
  }

  return (
    <div className="teams-page">
      <div className="container">
        <div className="page-header">
          <h1>Kulüpler</h1>
          <p>Dünyanın en büyük futbol kulüplerini keşfedin ve takip edin</p>
        </div>

        <div className="filters-section">
          <div className="search-container">
            <Search size={20} className="search-icon" />
            <input
              type="text"
              placeholder="Takım, lig veya ülke ara..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              className="search-input"
            />
          </div>

          <div className="filters">
            <div className="filter-group">
              <label>Lig:</label>
              <select
                value={leagueFilter}
                onChange={(e) => setLeagueFilter(e.target.value)}
                className="filter-select"
              >
                <option value="">Tümü</option>
                {leagues.map(league => (
                  <option key={league} value={league}>{league}</option>
                ))}
              </select>
            </div>

            <div className="filter-group">
              <label>Ülke:</label>
              <select
                value={countryFilter}
                onChange={(e) => setCountryFilter(e.target.value)}
                className="filter-select"
              >
                <option value="">Tümü</option>
                {countries.map(country => (
                  <option key={country} value={country}>{country}</option>
                ))}
              </select>
            </div>
          </div>
        </div>

        <div className="results-info">
          <p>{filteredTeams.length} takım bulundu</p>
        </div>

        <div className="teams-grid">
          {filteredTeams.map((team) => (
            <Link key={team.id} to={`/team/${team.id}`} className="team-card">
              <div className="team-logo">
                <img src={team.logo} alt={team.name} />
              </div>
              <div className="team-info">
                <h3 className="team-name">{team.name}</h3>
                <p className="team-league">{team.league}</p>
                <p className="team-country">{team.country}</p>
                <p className="team-stadium">{team.stadium}</p>
                <p className="team-founded">Kuruluş: {team.founded}</p>
                <div className="team-stats">
                  <div className="stat">
                    <Users size={16} />
                    <span>{team.playersCount} oyuncu</span>
                  </div>
                  <div className="rating">
                    <div className="rating-stars">
                      {[...Array(5)].map((_, i) => (
                        <Star 
                          key={i} 
                          size={16} 
                          fill={i < Math.floor(team.rating) ? '#fbbf24' : 'none'}
                        />
                      ))}
                    </div>
                    <span className="rating-text">{team.rating}</span>
                  </div>
                </div>
              </div>
            </Link>
          ))}
        </div>

        {filteredTeams.length === 0 && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun takım bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Teams;
