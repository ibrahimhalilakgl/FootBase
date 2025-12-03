import React, { useState, useEffect } from 'react';
import { Calendar, Clock, MapPin, Users } from 'lucide-react';
import { macAPI } from '../services/api';
import './Matches.css';

interface Match {
  id: number;
  evSahibiTakim: {
    id: number;
    ad: string;
    logo?: string;
  };
  deplasmanTakimi: {
    id: number;
    ad: string;
    logo?: string;
  };
  tarih: string;
  mekan: string;
  lig: string;
  sezon: string;
  durum: string;
  skorEv: number;
  skorDep: number;
  seyirci?: number;
  hakemAdi: string;
  hakemMilliyeti: string;
}

const Matches: React.FC = () => {
  const [matches, setMatches] = useState<Match[]>([]);
  const [filteredMatches, setFilteredMatches] = useState<Match[]>([]);
  const [statusFilter, setStatusFilter] = useState('');
  const [leagueFilter, setLeagueFilter] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const yukleMaclar = async () => {
      try {
        setLoading(true);
        setError(null);
        // Süper Lig (203) ve 2024 sezonu için anlık güncelleme
        // leagueId ve season parametreleri gönderildiğinde backend otomatik güncelleme yapar
        const response = await macAPI.listele(0, 100, 203, 2024);
        const macListesi = response.content || [];
        setMatches(macListesi);
        setFilteredMatches(macListesi);
      } catch (err) {
        console.error('Maçlar yüklenemedi:', err);
        setError('Maçlar yüklenirken bir hata oluştu. Backend çalışıyor mu?');
        setMatches([]);
        setFilteredMatches([]);
      } finally {
        setLoading(false);
      }
    };

    yukleMaclar();
  }, []);

  useEffect(() => {
    let filtered = matches;

    if (statusFilter) {
      filtered = filtered.filter(match => match.durum === statusFilter);
    }

    if (leagueFilter) {
      filtered = filtered.filter(match => match.lig === leagueFilter);
    }

    setFilteredMatches(filtered);
  }, [matches, statusFilter, leagueFilter]);

  const leagues = Array.from(new Set(matches.map(m => m.lig)));

  const durumMap: { [key: string]: { text: string; color: string } } = {
    'PLANLANAN': { text: 'YAKINDA', color: '#3b82f6' },
    'CANLI': { text: 'CANLI', color: '#ef4444' },
    'BITTI': { text: 'BİTTİ', color: '#10b981' },
    'ERTELENDI': { text: 'ERTELENDİ', color: '#f59e0b' },
    'IPTAL': { text: 'İPTAL', color: '#6b7280' }
  };

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Maçlar yükleniyor...</div>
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
                <option value="PLANLANAN">Yakında</option>
                <option value="CANLI">Canlı</option>
                <option value="BITTI">Bitti</option>
                <option value="ERTELENDI">Ertelendi</option>
                <option value="IPTAL">İptal</option>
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
          {filteredMatches.map((match) => {
            const durumBilgi = durumMap[match.durum] || { text: match.durum, color: '#6b7280' };
            const tarih = new Date(match.tarih);
            
            return (
              <div key={match.id} className="match-card">
                <div className="match-header">
                  <div className="match-status" style={{ backgroundColor: durumBilgi.color }}>
                    {durumBilgi.text}
                  </div>
                  <div className="match-league">{match.lig}</div>
                </div>

                <div className="match-teams">
                  <div className="team">
                    <img 
                      src={match.evSahibiTakim.logo || 'https://via.placeholder.com/60'} 
                      alt={match.evSahibiTakim.ad} 
                      className="team-logo"
                      onError={(e) => { e.currentTarget.src = 'https://via.placeholder.com/60'; }}
                    />
                    <span className="team-name">{match.evSahibiTakim.ad}</span>
                  </div>

                  <div className="match-score">
                    {match.durum === 'PLANLANAN' ? (
                      <div className="vs">VS</div>
                    ) : (
                      <div className="score">
                        <span className="home-score">{match.skorEv}</span>
                        <span className="separator">-</span>
                        <span className="away-score">{match.skorDep}</span>
                      </div>
                    )}
                  </div>

                  <div className="team">
                    <span className="team-name">{match.deplasmanTakimi.ad}</span>
                    <img 
                      src={match.deplasmanTakimi.logo || 'https://via.placeholder.com/60'} 
                      alt={match.deplasmanTakimi.ad} 
                      className="team-logo"
                      onError={(e) => { e.currentTarget.src = 'https://via.placeholder.com/60'; }}
                    />
                  </div>
                </div>

                <div className="match-info">
                  <div className="info-item">
                    <Calendar size={16} />
                    <span>{tarih.toLocaleDateString('tr-TR')}</span>
                  </div>
                  <div className="info-item">
                    <Clock size={16} />
                    <span>{tarih.toLocaleTimeString('tr-TR', { hour: '2-digit', minute: '2-digit' })}</span>
                  </div>
                  <div className="info-item">
                    <MapPin size={16} />
                    <span>{match.mekan}</span>
                  </div>
                  {match.seyirci && match.seyirci > 0 && (
                    <div className="info-item">
                      <Users size={16} />
                      <span>{match.seyirci.toLocaleString()} seyirci</span>
                    </div>
                  )}
                </div>

                <div className="match-details">
                  <div className="detail-item">
                    <span className="detail-label">Hakem:</span>
                    <span className="detail-value">{match.hakemAdi}</span>
                  </div>
                  <div className="detail-item">
                    <span className="detail-label">Sezon:</span>
                    <span className="detail-value">{match.sezon}</span>
                  </div>
                </div>
              </div>
            );
          })}
        </div>

        {filteredMatches.length === 0 && !loading && (
          <div className="no-results">
            <p>Aradığınız kriterlere uygun maç bulunamadı.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Matches;
