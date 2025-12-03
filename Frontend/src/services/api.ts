const API_BASE_URL = 'http://localhost:8082/api';

// Oyuncu API
export const oyuncuAPI = {
  listele: async (page = 0, size = 10, pozisyon?: string, takimId?: number, arama?: string) => {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('size', size.toString());
    if (pozisyon) params.append('pozisyon', pozisyon);
    if (takimId) params.append('takimId', takimId.toString());
    if (arama) params.append('arama', arama);
    
    const response = await fetch(`${API_BASE_URL}/oyuncular?${params}`);
    if (!response.ok) throw new Error('Oyuncular yüklenemedi');
    return response.json();
  },
  
  getir: async (id: number) => {
    const response = await fetch(`${API_BASE_URL}/oyuncular/${id}`);
    if (!response.ok) throw new Error('Oyuncu bulunamadı');
    return response.json();
  }
};

// Takım API
export const takimAPI = {
  listele: async (page = 0, size = 10) => {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('size', size.toString());
    
    const response = await fetch(`${API_BASE_URL}/takimlar?${params}`);
    if (!response.ok) throw new Error('Takımlar yüklenemedi');
    return response.json();
  },
  
  getir: async (id: number) => {
    const response = await fetch(`${API_BASE_URL}/takimlar/${id}`);
    if (!response.ok) throw new Error('Takım bulunamadı');
    return response.json();
  },
  
  oyunculariniGetir: async (id: number) => {
    const response = await fetch(`${API_BASE_URL}/takimlar/${id}/oyuncular`);
    if (!response.ok) throw new Error('Takım oyuncuları yüklenemedi');
    return response.json();
  }
};

// Maç API
export const macAPI = {
  listele: async (page = 0, size = 10, leagueId?: number, season?: number) => {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('size', size.toString());
    if (leagueId) params.append('leagueId', leagueId.toString());
    if (season) params.append('season', season.toString());
    
    const response = await fetch(`${API_BASE_URL}/maclar?${params}`);
    if (!response.ok) throw new Error('Maçlar yüklenemedi');
    return response.json();
  },
  
  getir: async (id: number) => {
    const response = await fetch(`${API_BASE_URL}/maclar/${id}`);
    if (!response.ok) throw new Error('Maç bulunamadı');
    return response.json();
  }
};

// API-Football API
export const apiFootballAPI = {
  durum: async () => {
    const response = await fetch(`${API_BASE_URL}/api-football/durum`);
    if (!response.ok) throw new Error('API durumu alınamadı');
    return response.json();
  },

  test: async () => {
    const response = await fetch(`${API_BASE_URL}/api-football/test`);
    if (!response.ok) throw new Error('API testi başarısız');
    return response.json();
  },

  tumVeriyiCek: async (leagueId = 203, season = 2024) => {
    const response = await fetch(`${API_BASE_URL}/api-football/tum-veriyi-cek?leagueId=${leagueId}&season=${season}`, {
      method: 'POST'
    });
    if (!response.ok) throw new Error('Veri çekilemedi');
    return response.json();
  },

  ligleriGetir: async (country?: number, season?: number, team?: number, type?: string, current?: string) => {
    const params = new URLSearchParams();
    if (country) params.append('country', country.toString());
    if (season) params.append('season', season.toString());
    if (team) params.append('team', team.toString());
    if (type) params.append('type', type);
    if (current) params.append('current', current);
    
    const response = await fetch(`${API_BASE_URL}/api-football/ligler?${params}`);
    if (!response.ok) throw new Error('Ligler yüklenemedi');
    return response.json();
  },

  puanDurumuGetir: async (leagueId: number, season: number) => {
    const response = await fetch(`${API_BASE_URL}/api-football/puan-durumu?leagueId=${leagueId}&season=${season}`);
    if (!response.ok) throw new Error('Puan durumu yüklenemedi');
    return response.json();
  },

  transferleriGetir: async (playerId: number) => {
    const response = await fetch(`${API_BASE_URL}/api-football/transferler?playerId=${playerId}`);
    if (!response.ok) throw new Error('Transferler yüklenemedi');
    return response.json();
  },

  teknikDirektorleriGetir: async (team?: number, league?: number) => {
    const params = new URLSearchParams();
    if (team) params.append('team', team.toString());
    if (league) params.append('league', league.toString());
    
    const response = await fetch(`${API_BASE_URL}/api-football/teknik-direktorler?${params}`);
    if (!response.ok) throw new Error('Teknik direktörler yüklenemedi');
    return response.json();
  },

  sakatliklariGetir: async (fixture?: number, team?: number, player?: number, league?: number, season?: number) => {
    const params = new URLSearchParams();
    if (fixture) params.append('fixture', fixture.toString());
    if (team) params.append('team', team.toString());
    if (player) params.append('player', player.toString());
    if (league) params.append('league', league.toString());
    if (season) params.append('season', season.toString());
    
    const response = await fetch(`${API_BASE_URL}/api-football/sakatliklar?${params}`);
    if (!response.ok) throw new Error('Sakatlıklar yüklenemedi');
    return response.json();
  },

  golKrallariGetir: async (leagueId: number, season: number) => {
    const response = await fetch(`${API_BASE_URL}/api-football/gol-krallari?leagueId=${leagueId}&season=${season}`);
    if (!response.ok) throw new Error('Gol kralları yüklenemedi');
    return response.json();
  },

  asistKrallariGetir: async (leagueId: number, season: number) => {
    const response = await fetch(`${API_BASE_URL}/api-football/asist-krallari?leagueId=${leagueId}&season=${season}`);
    if (!response.ok) throw new Error('Asist kralları yüklenemedi');
    return response.json();
  },

  maclariTariheGoreGetir: async (date: string) => {
    const response = await fetch(`${API_BASE_URL}/api-football/maclar/tarih?date=${date}`);
    if (!response.ok) throw new Error('Maçlar yüklenemedi');
    return response.json();
  },

  maclariTakimaGoreGetir: async (teamId: number, season: number) => {
    const response = await fetch(`${API_BASE_URL}/api-football/maclar/takim?teamId=${teamId}&season=${season}`);
    if (!response.ok) throw new Error('Maçlar yüklenemedi');
    return response.json();
  }
};

