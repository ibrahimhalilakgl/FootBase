import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Search, Trophy, Star, Users } from 'lucide-react';
import { takimAPI } from '../services/api';
import './Teams.css';

interface Team {
  id: number;
  ad: string;
  lig: string;
  ulke: string;
  kurulusYili: number;
  stadyumAdi: string;
  stadyumKapasitesi: number;
  logo?: string;
}

const Teams: React.FC = () => {
  const [teams, setTeams] = useState<Team[]>([]);
  const [filteredTeams, setFilteredTeams] = useState<Team[]>([]);
  const [searchTerm, setSearchTerm] = useState('');
  const [leagueFilter, setLeagueFilter] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const yukleTakimlar = async () => {
      try {
        setLoading(true);
        setError(null);
        const response = await takimAPI.listele(0, 100);
        const takimListesi = response.content || [];
        setTeams(takimListesi);
        setFilteredTeams(takimListesi);
      } catch (err) {
        console.error('Takımlar yüklenemedi:', err);
        setError('Takımlar yüklenirken bir hata oluştu. Backend çalışıyor mu?');
        setTeams([]);
        setFilteredTeams([]);
      } finally {
        setLoading(false);
      }
    };

    yukleTakimlar();
  }, []);

  useEffect(() => {
    let filtered = teams;

    if (searchTerm) {
      filtered = filtered.filter(team =>
        team.ad.toLowerCase().includes(searchTerm.toLowerCase()) ||
        team.lig.toLowerCase().includes(searchTerm.toLowerCase()) ||
        team.ulke.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    if (leagueFilter) {
      filtered = filtered.filter(team => team.lig === leagueFilter);
    }

    setFilteredTeams(filtered);
  }, [teams, searchTerm, leagueFilter]);

  const leagues = Array.from(new Set(teams.map(t => t.lig)));

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Takımlar yükleniyor...</div>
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
          </div>
        </div>

        <div className="results-info">
          <p>{filteredTeams.length} takım bulundu</p>
        </div>

        <div className="teams-grid">
          {filteredTeams.map((team) => (
            <Link key={team.id} to={`/team/${team.id}`} className="team-card">
              <div className="team-logo">
                <img src={team.logo || 'https://via.placeholder.com/100'} alt={team.ad} onError={(e) => {
                  e.currentTarget.src = 'https://via.placeholder.com/100';
                }} />
              </div>
              <div className="team-info">
                <h3 className="team-name">{team.ad}</h3>
                <p className="team-league">{team.lig}</p>
                <p className="team-country">{team.ulke}</p>
                <p className="team-stadium">{team.stadyumAdi}</p>
                <p className="team-founded">Kuruluş: {team.kurulusYili}</p>
                <p className="team-capacity">Kapasite: {team.stadyumKapasitesi.toLocaleString()}</p>
              </div>
            </Link>
          ))}
        </div>

        {filteredTeams.length === 0 && !loading && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun takım bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Teams;
