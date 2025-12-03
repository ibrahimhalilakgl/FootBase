import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Star, Calendar, MapPin, Trophy, Users, ArrowLeft, Shield } from 'lucide-react';
import { takimAPI } from '../services/api';
import './TeamDetail.css';

interface Team {
  id: number;
  ad: string;
  lig: string;
  ulke: string;
  kurulusYili: number;
  stadyumAdi: string;
  stadyumKapasitesi: number;
  logo?: string;
  teknikDirektorAdi: string;
  teknikDirektorMilliyeti: string;
  renkBirincil: string;
  renkIkincil: string;
}

interface Player {
  id: number;
  ad: string;
  pozisyon: string;
  formaNumarasi: number;
  milliyet: string;
  yas: number;
}

const TeamDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [team, setTeam] = useState<Team | null>(null);
  const [players, setPlayers] = useState<Player[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const pozisyonMap: { [key: string]: string } = {
    'KALECI': 'Kaleci',
    'DEFANS': 'Defans',
    'ORTA_SAHA': 'Orta Saha',
    'FORVET': 'Forvet'
  };

  useEffect(() => {
    const yukleTakim = async () => {
      if (!id) return;
      try {
        setLoading(true);
        setError(null);
        const [takimData, oyuncuData] = await Promise.all([
          takimAPI.getir(parseInt(id)),
          takimAPI.oyunculariniGetir(parseInt(id)).catch(() => [])
        ]);
        setTeam(takimData);
        setPlayers(Array.isArray(oyuncuData) ? oyuncuData : []);
      } catch (err) {
        console.error('Takım yüklenemedi:', err);
        setError('Takım bulunamadı veya yüklenirken bir hata oluştu');
        setTeam(null);
        setPlayers([]);
      } finally {
        setLoading(false);
      }
    };

    yukleTakim();
  }, [id]);

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Takım bilgileri yükleniyor...</div>
      </div>
    );
  }

  if (error || !team) {
    return (
      <div className="container">
        <div className="error" style={{ color: 'red', padding: '20px', textAlign: 'center' }}>
          {error || 'Takım bulunamadı.'}
        </div>
        <Link to="/teams" className="back-button">
          <ArrowLeft size={20} />
          Takımlara Dön
        </Link>
      </div>
    );
  }

  return (
    <div className="team-detail">
      <div className="container">
        <Link to="/teams" className="back-button">
          <ArrowLeft size={20} />
          Takımlara Dön
        </Link>

        <div className="team-header">
          <div className="team-logo-container">
            <img 
              src={team.logo || 'https://via.placeholder.com/150'} 
              alt={team.ad} 
              className="team-logo"
              onError={(e) => {
                e.currentTarget.src = 'https://via.placeholder.com/150';
              }}
            />
          </div>
          <div className="team-basic-info">
            <h1 className="team-name">{team.ad}</h1>
            <p className="team-league">{team.lig}</p>
            <p className="team-country">{team.ulke}</p>
          </div>
        </div>

        <div className="team-content">
          <div className="team-info-grid">
            <div className="info-card">
              <h3>Kulüp Bilgileri</h3>
              <div className="info-item">
                <Calendar size={20} />
                <span>Kuruluş: {team.kurulusYili}</span>
              </div>
              <div className="info-item">
                <MapPin size={20} />
                <span>Stadyum: {team.stadyumAdi}</span>
              </div>
              <div className="info-item">
                <Users size={20} />
                <span>Kapasite: {team.stadyumKapasitesi.toLocaleString()}</span>
              </div>
              <div className="info-item">
                <Shield size={20} />
                <span>Teknik Direktör: {team.teknikDirektorAdi}</span>
              </div>
              <div className="info-item">
                <span>Teknik Direktör Milliyeti: {team.teknikDirektorMilliyeti}</span>
              </div>
              <div className="info-item">
                <span>Renkler: {team.renkBirincil} / {team.renkIkincil}</span>
              </div>
            </div>
          </div>

          {players.length > 0 && (
            <div className="squad-section">
              <h3>Kadro ({players.length} oyuncu)</h3>
              <div className="squad-grid">
                {players.map((player) => (
                  <Link key={player.id} to={`/player/${player.id}`} className="squad-player" style={{ textDecoration: 'none', color: 'inherit' }}>
                    <div className="player-number">{player.formaNumarasi}</div>
                    <div className="player-info">
                      <div className="player-name">{player.ad}</div>
                      <div className="player-position">{pozisyonMap[player.pozisyon] || player.pozisyon}</div>
                      <div className="player-nationality">{player.milliyet}</div>
                      <div className="player-age">{player.yas} yaş</div>
                    </div>
                  </Link>
                ))}
              </div>
            </div>
          )}

          {players.length === 0 && (
            <div className="no-squad">
              <p>Bu takım için henüz oyuncu bilgisi bulunmuyor.</p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default TeamDetail;
