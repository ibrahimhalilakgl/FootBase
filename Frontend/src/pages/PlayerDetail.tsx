import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Star, Calendar, MapPin, Trophy, Users, ArrowLeft } from 'lucide-react';
import { oyuncuAPI } from '../services/api';
import './PlayerDetail.css';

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
  maclar: number;
  formaNumarasi: number;
  sariKartlar: number;
  kirmiziKartlar: number;
}

const PlayerDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [player, setPlayer] = useState<Player | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const pozisyonMap: { [key: string]: string } = {
    'KALECI': 'Kaleci',
    'DEFANS': 'Defans',
    'ORTA_SAHA': 'Orta Saha',
    'FORVET': 'Forvet'
  };

  useEffect(() => {
    const yukleOyuncu = async () => {
      if (!id) return;
      try {
        setLoading(true);
        setError(null);
        const data = await oyuncuAPI.getir(parseInt(id));
        setPlayer(data);
      } catch (err) {
        console.error('Oyuncu yüklenemedi:', err);
        setError('Oyuncu bulunamadı veya yüklenirken bir hata oluştu');
        setPlayer(null);
      } finally {
        setLoading(false);
      }
    };

    yukleOyuncu();
  }, [id]);

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Oyuncu bilgileri yükleniyor...</div>
      </div>
    );
  }

  if (error || !player) {
    return (
      <div className="container">
        <div className="error" style={{ color: 'red', padding: '20px', textAlign: 'center' }}>
          {error || 'Oyuncu bulunamadı.'}
        </div>
        <Link to="/players" className="back-button">
          <ArrowLeft size={20} />
          Oyunculara Dön
        </Link>
      </div>
    );
  }

  return (
    <div className="player-detail">
      <div className="container">
        <Link to="/players" className="back-button">
          <ArrowLeft size={20} />
          Oyunculara Dön
        </Link>

        <div className="player-header">
          <div className="player-image-container">
            <img 
              src={player.gorsel || 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400&h=400&fit=crop&crop=face'} 
              alt={player.ad} 
              className="player-image"
              onError={(e) => {
                e.currentTarget.src = 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400&h=400&fit=crop&crop=face';
              }}
            />
          </div>
          <div className="player-basic-info">
            <h1 className="player-name">{player.ad}</h1>
            <p className="player-position">{pozisyonMap[player.pozisyon] || player.pozisyon}</p>
            <p className="player-team">{player.takim?.ad || 'Takım Yok'}</p>
            <p className="player-nationality">{player.milliyet}</p>
            <p className="player-number">Forma No: {player.formaNumarasi}</p>
          </div>
        </div>

        <div className="player-content">
          <div className="player-info-grid">
            <div className="info-card">
              <h3>Kişisel Bilgiler</h3>
              <div className="info-item">
                <Calendar size={20} />
                <span>Yaş: {player.yas}</span>
              </div>
              <div className="info-item">
                <MapPin size={20} />
                <span>Uyruk: {player.milliyet}</span>
              </div>
              <div className="info-item">
                <span>Forma Numarası: {player.formaNumarasi}</span>
              </div>
            </div>

            <div className="info-card">
              <h3>İstatistikler</h3>
              <div className="stats-table">
                <div className="stats-row">
                  <span>Maçlar</span>
                  <span>{player.maclar}</span>
                </div>
                <div className="stats-row">
                  <span>Goller</span>
                  <span>{player.goller}</span>
                </div>
                <div className="stats-row">
                  <span>Asistler</span>
                  <span>{player.asistler}</span>
                </div>
                <div className="stats-row">
                  <span>Sarı Kartlar</span>
                  <span>{player.sariKartlar}</span>
                </div>
                <div className="stats-row">
                  <span>Kırmızı Kartlar</span>
                  <span>{player.kirmiziKartlar}</span>
                </div>
              </div>
            </div>

            {player.takim && (
              <div className="info-card">
                <h3>Takım</h3>
                <div className="info-item">
                  <Users size={20} />
                  <Link to={`/team/${player.takim.id}`} style={{ color: 'inherit', textDecoration: 'none' }}>
                    <span>{player.takim.ad}</span>
                  </Link>
                </div>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default PlayerDetail;
