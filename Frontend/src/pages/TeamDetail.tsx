import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Star, Calendar, MapPin, Trophy, Users, ArrowLeft, Shield } from 'lucide-react';
import './TeamDetail.css';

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
  coach: string;
  capacity: number;
  website: string;
  achievements: string[];
  squad: {
    name: string;
    position: string;
    number: number;
    nationality: string;
  }[];
}

const TeamDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [team, setTeam] = useState<Team | null>(null);
  const [loading, setLoading] = useState(true);

  // Mock data - gerçek uygulamada API'den gelecek
  const mockTeam: Team = {
    id: 1,
    name: 'Real Madrid',
    league: 'La Liga',
    country: 'İspanya',
    rating: 4.8,
    founded: 1902,
    stadium: 'Santiago Bernabéu',
    logo: 'https://logos-world.net/wp-content/uploads/2020/06/Real-Madrid-Logo.png',
    playersCount: 25,
    coach: 'Carlo Ancelotti',
    capacity: 81044,
    website: 'realmadrid.com',
    achievements: [
      '14x UEFA Şampiyonlar Ligi',
      '35x La Liga Şampiyonluğu',
      '20x Copa del Rey',
      '5x FIFA Kulüpler Dünya Kupası'
    ],
    squad: [
      { name: 'Thibaut Courtois', position: 'Kaleci', number: 1, nationality: 'Belçika' },
      { name: 'Dani Carvajal', position: 'Defans', number: 2, nationality: 'İspanya' },
      { name: 'Éder Militão', position: 'Defans', number: 3, nationality: 'Brezilya' },
      { name: 'David Alaba', position: 'Defans', number: 4, nationality: 'Avusturya' },
      { name: 'Jude Bellingham', position: 'Orta Saha', number: 5, nationality: 'İngiltere' },
      { name: 'Luka Modrić', position: 'Orta Saha', number: 10, nationality: 'Hırvatistan' },
      { name: 'Vinícius Júnior', position: 'Forvet', number: 7, nationality: 'Brezilya' },
      { name: 'Karim Benzema', position: 'Forvet', number: 9, nationality: 'Fransa' }
    ]
  };

  useEffect(() => {
    // Simulate API call
    setTimeout(() => {
      setTeam(mockTeam);
      setLoading(false);
    }, 1000);
  }, [id]);

  if (loading) {
    return (
      <div className="container">
        <div className="loading">Takım bilgileri yükleniyor...</div>
      </div>
    );
  }

  if (!team) {
    return (
      <div className="container">
        <div className="error">Takım bulunamadı.</div>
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
            <img src={team.logo} alt={team.name} className="team-logo" />
          </div>
          <div className="team-basic-info">
            <h1 className="team-name">{team.name}</h1>
            <p className="team-league">{team.league}</p>
            <p className="team-country">{team.country}</p>
            <div className="team-rating">
              <div className="rating-stars">
                {[...Array(5)].map((_, i) => (
                  <Star 
                    key={i} 
                    size={24} 
                    fill={i < Math.floor(team.rating) ? '#fbbf24' : 'none'}
                  />
                ))}
              </div>
              <span className="rating-text">{team.rating}/5</span>
            </div>
          </div>
        </div>

        <div className="team-content">
          <div className="team-info-grid">
            <div className="info-card">
              <h3>Kulüp Bilgileri</h3>
              <div className="info-item">
                <Calendar size={20} />
                <span>Kuruluş: {team.founded}</span>
              </div>
              <div className="info-item">
                <MapPin size={20} />
                <span>Stadyum: {team.stadium}</span>
              </div>
              <div className="info-item">
                <Users size={20} />
                <span>Kapasite: {team.capacity.toLocaleString()}</span>
              </div>
              <div className="info-item">
                <Shield size={20} />
                <span>Teknik Direktör: {team.coach}</span>
              </div>
              <div className="info-item">
                <span>Website: {team.website}</span>
              </div>
            </div>

            <div className="info-card">
              <h3>Başarılar</h3>
              <div className="achievements-list">
                {team.achievements.map((achievement, index) => (
                  <div key={index} className="achievement-item">
                    <Trophy size={20} />
                    <span>{achievement}</span>
                  </div>
                ))}
              </div>
            </div>
          </div>

          <div className="squad-section">
            <h3>Kadro</h3>
            <div className="squad-grid">
              {team.squad.map((player, index) => (
                <div key={index} className="squad-player">
                  <div className="player-number">{player.number}</div>
                  <div className="player-info">
                    <div className="player-name">{player.name}</div>
                    <div className="player-position">{player.position}</div>
                    <div className="player-nationality">{player.nationality}</div>
                  </div>
                </div>
              ))}
            </div>
          </div>

          <div className="reviews-section">
            <h3>Değerlendirmeler</h3>
            <div className="reviews-summary">
              <div className="rating-breakdown">
                <div className="rating-item">
                  <span>5 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '75%' }}></div>
                  </div>
                  <span>75%</span>
                </div>
                <div className="rating-item">
                  <span>4 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '20%' }}></div>
                  </div>
                  <span>20%</span>
                </div>
                <div className="rating-item">
                  <span>3 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '3%' }}></div>
                  </div>
                  <span>3%</span>
                </div>
                <div className="rating-item">
                  <span>2 Yıldız</span>
                  <div className="rating-bar">
                    <div className="rating-fill" style={{ width: '2%' }}></div>
                  </div>
                  <span>2%</span>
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
                    <div className="reviewer-avatar">RM</div>
                    <div>
                      <div className="reviewer-name">Real Madrid Taraftarı</div>
                      <div className="review-date">3 gün önce</div>
                    </div>
                  </div>
                  <div className="review-rating">
                    {[...Array(5)].map((_, i) => (
                      <Star key={i} size={16} fill="#fbbf24" />
                    ))}
                  </div>
                </div>
                <div className="review-text">
                  "Dünyanın en büyük kulübü! Tarihi başarıları ve kaliteli oyuncuları ile 
                  her zaman favori takımım."
                </div>
              </div>

              <div className="review-item">
                <div className="review-header">
                  <div className="reviewer-info">
                    <div className="reviewer-avatar">FB</div>
                    <div>
                      <div className="reviewer-name">Futbol Bilirkişisi</div>
                      <div className="review-date">1 hafta önce</div>
                    </div>
                  </div>
                  <div className="review-rating">
                    {[...Array(4)].map((_, i) => (
                      <Star key={i} size={16} fill="#fbbf24" />
                    ))}
                    <Star size={16} fill="none" />
                  </div>
                </div>
                <div className="review-text">
                  "Real Madrid, futbol dünyasında efsanevi bir konuma sahip. 
                  Şampiyonlar Ligi'ndeki başarıları takdire şayan."
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default TeamDetail;
