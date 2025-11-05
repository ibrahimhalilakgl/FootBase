import React, { useState, useEffect } from 'react';
import { Calendar, Clock, MapPin, Users, Star, Trophy } from 'lucide-react';
import './Matches.css';

interface Match {
  id: number;
  homeTeam: string;
  awayTeam: string;
  homeTeamLogo: string;
  awayTeamLogo: string;
  homeScore: number | null;
  awayScore: number | null;
  date: string;
  time: string;
  venue: string;
  league: string;
  status: 'upcoming' | 'live' | 'finished';
  referee: string;
  attendance: number;
  weather: string;
  temperature: number;
}

const Matches: React.FC = () => {
  const [matches, setMatches] = useState<Match[]>([]);
  const [filteredMatches, setFilteredMatches] = useState<Match[]>([]);
  const [statusFilter, setStatusFilter] = useState('');
  const [leagueFilter, setLeagueFilter] = useState('');
  const [loading, setLoading] = useState(true);

  // Mock data - gerçek uygulamada API'den gelecek
  const mockMatches: Match[] = [
    {
      id: 1,
      homeTeam: 'Real Madrid',
      awayTeam: 'Barcelona',
      homeTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Real-Madrid-Logo.png',
      awayTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Barcelona-Logo.png',
      homeScore: 2,
      awayScore: 1,
      date: '2024-01-15',
      time: '21:00',
      venue: 'Santiago Bernabéu',
      league: 'La Liga',
      status: 'finished',
      referee: 'Antonio Mateu Lahoz',
      attendance: 81044,
      weather: 'Açık',
      temperature: 18
    },
    {
      id: 2,
      homeTeam: 'Manchester City',
      awayTeam: 'Liverpool',
      homeTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Manchester-City-Logo.png',
      awayTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Liverpool-Logo.png',
      homeScore: null,
      awayScore: null,
      date: '2024-01-20',
      time: '17:30',
      venue: 'Etihad Stadium',
      league: 'Premier League',
      status: 'upcoming',
      referee: 'Michael Oliver',
      attendance: 0,
      weather: 'Bulutlu',
      temperature: 12
    },
    {
      id: 3,
      homeTeam: 'Bayern Munich',
      awayTeam: 'Paris Saint-Germain',
      homeTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Bayern-Munich-Logo.png',
      awayTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Paris-Saint-Germain-Logo.png',
      homeScore: 1,
      awayScore: 1,
      date: '2024-01-18',
      time: '20:45',
      venue: 'Allianz Arena',
      league: 'UEFA Şampiyonlar Ligi',
      status: 'live',
      referee: 'Daniele Orsato',
      attendance: 75000,
      weather: 'Yağmurlu',
      temperature: 8
    },
    {
      id: 4,
      homeTeam: 'Juventus',
      awayTeam: 'AC Milan',
      homeTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Juventus-Logo.png',
      awayTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/AC-Milan-Logo.png',
      homeScore: 3,
      awayScore: 0,
      date: '2024-01-12',
      time: '20:45',
      venue: 'Allianz Stadium',
      league: 'Serie A',
      status: 'finished',
      referee: 'Daniele Doveri',
      attendance: 41507,
      weather: 'Açık',
      temperature: 15
    },
    {
      id: 5,
      homeTeam: 'Barcelona',
      awayTeam: 'Real Madrid',
      homeTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Barcelona-Logo.png',
      awayTeamLogo: 'https://logos-world.net/wp-content/uploads/2020/06/Real-Madrid-Logo.png',
      homeScore: null,
      awayScore: null,
      date: '2024-01-25',
      time: '21:00',
      venue: 'Camp Nou',
      league: 'La Liga',
      status: 'upcoming',
      referee: 'Carlos del Cerro Grande',
      attendance: 0,
      weather: 'Açık',
      temperature: 20
    }
  ];

  useEffect(() => {
    // Simulate API call
    setTimeout(() => {
      setMatches(mockMatches);
      setFilteredMatches(mockMatches);
      setLoading(false);
    }, 1000);
  }, []);

  useEffect(() => {
    let filtered = matches;

    if (statusFilter) {
      filtered = filtered.filter(match => match.status === statusFilter);
    }

    if (leagueFilter) {
      filtered = filtered.filter(match => match.league === leagueFilter);
    }

    setFilteredMatches(filtered);
  }, [matches, statusFilter, leagueFilter]);

  const leagues = Array.from(new Set(matches.map(m => m.league)));

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'live':
        return '#ef4444';
      case 'finished':
        return '#10b981';
      case 'upcoming':
        return '#3b82f6';
      default:
        return '#6b7280';
    }
  };

  const getStatusText = (status: string) => {
    switch (status) {
      case 'live':
        return 'CANLI';
      case 'finished':
        return 'BİTTİ';
      case 'upcoming':
        return 'YAKINDA';
      default:
        return status;
    }
  };

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Maçlar yükleniyor...</div>
      </div>
    );
  }

  return (
    <div className="matches-page">
      <div className="container">
        <div className="page-header">
          <h1>Maçlar</h1>
          <p>Futbol dünyasının en önemli maçlarını takip edin</p>
        </div>

        <div className="filters-section">
          <div className="filters">
            <div className="filter-group">
              <label>Durum:</label>
              <select
                value={statusFilter}
                onChange={(e) => setStatusFilter(e.target.value)}
                className="filter-select"
              >
                <option value="">Tümü</option>
                <option value="upcoming">Yakında</option>
                <option value="live">Canlı</option>
                <option value="finished">Bitti</option>
              </select>
            </div>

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
          <p>{filteredMatches.length} maç bulundu</p>
        </div>

        <div className="matches-grid">
          {filteredMatches.map((match) => (
            <div key={match.id} className="match-card">
              <div className="match-header">
                <div className="match-status" style={{ backgroundColor: getStatusColor(match.status) }}>
                  {getStatusText(match.status)}
                </div>
                <div className="match-league">{match.league}</div>
              </div>

              <div className="match-teams">
                <div className="team">
                  <img src={match.homeTeamLogo} alt={match.homeTeam} className="team-logo" />
                  <span className="team-name">{match.homeTeam}</span>
                </div>

                <div className="match-score">
                  {match.status === 'upcoming' ? (
                    <div className="vs">VS</div>
                  ) : (
                    <div className="score">
                      <span className="home-score">{match.homeScore}</span>
                      <span className="separator">-</span>
                      <span className="away-score">{match.awayScore}</span>
                    </div>
                  )}
                </div>

                <div className="team">
                  <span className="team-name">{match.awayTeam}</span>
                  <img src={match.awayTeamLogo} alt={match.awayTeam} className="team-logo" />
                </div>
              </div>

              <div className="match-info">
                <div className="info-item">
                  <Calendar size={16} />
                  <span>{new Date(match.date).toLocaleDateString('tr-TR')}</span>
                </div>
                <div className="info-item">
                  <Clock size={16} />
                  <span>{match.time}</span>
                </div>
                <div className="info-item">
                  <MapPin size={16} />
                  <span>{match.venue}</span>
                </div>
                {match.status !== 'upcoming' && (
                  <div className="info-item">
                    <Users size={16} />
                    <span>{match.attendance.toLocaleString()} seyirci</span>
                  </div>
                )}
              </div>

              <div className="match-details">
                <div className="detail-item">
                  <span className="detail-label">Hakem:</span>
                  <span className="detail-value">{match.referee}</span>
                </div>
                <div className="detail-item">
                  <span className="detail-label">Hava:</span>
                  <span className="detail-value">{match.weather} ({match.temperature}°C)</span>
                </div>
              </div>
            </div>
          ))}
        </div>

        {filteredMatches.length === 0 && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun maç bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Matches;
