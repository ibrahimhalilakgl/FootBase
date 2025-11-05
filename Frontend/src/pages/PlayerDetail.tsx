import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Star, Calendar, MapPin, Trophy, Users, ArrowLeft } from 'lucide-react';
import './PlayerDetail.css';

interface Player {
  id: number;
  name: string;
  position: string;
  team: string;
  rating: number;
  age: number;
  nationality: string;
  image: string;
  height: number;
  weight: number;
  birthDate: string;
  birthPlace: string;
  career: {
    season: string;
    team: string;
    goals: number;
    assists: number;
    appearances: number;
  }[];
  achievements: string[];
}

const PlayerDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [player, setPlayer] = useState<Player | null>(null);
  const [loading, setLoading] = useState(true);

  // Mock data - gerçek uygulamada API'den gelecek
  const mockPlayer: Player = {
    id: 1,
    name: 'Lionel Messi',
    position: 'Forvet',
    team: 'Paris Saint-Germain',
    rating: 4.9,
    age: 36,
    nationality: 'Arjantin',
    image: 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400&h=400&fit=crop&crop=face',
    height: 170,
    weight: 72,
    birthDate: '1987-06-24',
    birthPlace: 'Rosario, Arjantin',
    career: [
      { season: '2023-24', team: 'Paris Saint-Germain', goals: 16, assists: 8, appearances: 32 },
      { season: '2022-23', team: 'Paris Saint-Germain', goals: 21, assists: 20, appearances: 41 },
      { season: '2021-22', team: 'Paris Saint-Germain', goals: 11, assists: 15, appearances: 34 },
      { season: '2020-21', team: 'Barcelona', goals: 38, assists: 9, appearances: 47 }
    ],
    achievements: [
      '7x Ballon d\'Or',
      '4x UEFA Şampiyonlar Ligi',
      '10x La Liga Şampiyonluğu',
      '1x FIFA Dünya Kupası',
      '1x Copa América'
    ]
  };

  useEffect(() => {
    // Simulate API call
    setTimeout(() => {
      setPlayer(mockPlayer);
      setLoading(false);
    }, 1000);
  }, [id]);

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Oyuncu bilgileri yükleniyor...</div>
      </div>
    );
  }

  if (!player) {
    return (
      <div className="container">
        <div className="error">Oyuncu bulunamadı.</div>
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
            <img src={player.image} alt={player.name} className="player-image" />
          </div>
          <div className="player-basic-info">
            <h1 className="player-name">{player.name}</h1>
            <p className="player-position">{player.position}</p>
            <p className="player-team">{player.team}</p>
            <div className="player-rating">
              <div className="rating-stars">
                {[...Array(5)].map((_, i) => (
                  <Star 
                    key={i} 
                    size={24} 
                    fill={i < Math.floor(player.rating) ? '#fbbf24' : 'none'}
                  />
                ))}
              </div>
              <span className="rating-text">{player.rating}/5</span>
            </div>
          </div>
        </div>

        <div className="player-content">
          <div className="player-info-grid">
            <div className="info-card">
              <h3>Kişisel Bilgiler</h3>
              <div className="info-item">
                <Calendar size={20} />
                <span>Yaş: {player.age}</span>
              </div>
              <div className="info-item">
                <MapPin size={20} />
                <span>Doğum Yeri: {player.birthPlace}</span>
              </div>
              <div className="info-item">
                <span>Boy: {player.height} cm</span>
              </div>
              <div className="info-item">
                <span>Kilo: {player.weight} kg</span>
              </div>
              <div className="info-item">
                <span>Uyruk: {player.nationality}</span>
              </div>
            </div>

            <div className="info-card">
              <h3>Kariyer İstatistikleri</h3>
              <div className="stats-table">
                <div className="stats-header">
                  <span>Sezon</span>
                  <span>Takım</span>
                  <span>Maç</span>
                  <span>Gol</span>
                  <span>Asist</span>
                </div>
                {player.career.map((season, index) => (
                  <div key={index} className="stats-row">
                    <span>{season.season}</span>
                    <span>{season.team}</span>
                    <span>{season.appearances}</span>
                    <span>{season.goals}</span>
                    <span>{season.assists}</span>
                  </div>
                ))}
              </div>
            </div>

            <div className="info-card">
              <h3>Başarılar</h3>
              <div className="achievements-list">
                {player.achievements.map((achievement, index) => (
                  <div key={index} className="achievement-item">
                    <Trophy size={20} />
                    <span>{achievement}</span>
                  </div>
                ))}
              </div>
            </div>
          </div>

          <div className="reviews-section">
            <h3>Değerlendirmeler</h3>
            <div className="reviews-summary">
              <div className="rating-breakdown">
                <div className="rating-item">
                  <span>5 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '85%' }}></div>
                  </div>
                  <span>85%</span>
                </div>
                <div className="rating-item">
                  <span>4 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '12%' }}></div>
                  </div>
                  <span>12%</span>
                </div>
                <div className="rating-item">
                  <span>3 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '2%' }}></div>
                  </div>
                  <span>2%</span>
                </div>
                <div className="rating-item">
                  <span>2 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '1%' }}></div>
                  </div>
                  <span>1%</span>
                </div>
                <div className="rating-item">
                  <span>1 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '0%' }}></div>
                  </div>
                  <span>0%</span>
                </div>
              </div>
            </div>

            <div className="reviews-list">
              <div className="review-item">
                <div className="review-header">
                  <div className="reviewer-info">
                    <div className="reviewer-avatar">FK</div>
                    <div>
                      <div className="reviewer-name">Futbol Kolektifi</div>
                      <div className="review-date">2 gün önce</div>
                    </div>
                  </div>
                  <div className="review-rating">
                    {[...Array(5)].map((_, i) => (
                      <Star key={i} size={16} fill="#fbbf24" />
                    ))}
                  </div>
                </div>
                <div className="review-text">
                  "Messi'nin teknik yetenekleri ve oyun zekası gerçekten eşsiz. 
                  Futbol tarihinin en büyük oyuncularından biri."
                </div>
              </div>

              <div className="review-item">
                <div className="review-header">
                  <div className="reviewer-info">
                    <div className="reviewer-avatar">SK</div>
                    <div>
                      <div className="reviewer-name">Spor Kanalı</div>
                      <div className="review-date">1 hafta önce</div>
                    </div>
                  </div>
                  <div className="review-rating">
                    {[...Array(5)].map((_, i) => (
                      <Star key={i} size={16} fill="#fbbf24" />
                    ))}
                  </div>
                </div>
                <div className="review-text">
                  "Lionel Messi, futbolun Picasso'su. Her maçta sanat eseri yaratıyor."
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default PlayerDetail;
