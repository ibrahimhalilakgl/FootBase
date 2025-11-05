import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Header from './components/Header';
import Home from './pages/Home';
import Players from './pages/Players';
import Teams from './pages/Teams';
import Matches from './pages/Matches';
import PlayerDetail from './pages/PlayerDetail';
import TeamDetail from './pages/TeamDetail';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <Header />
        <main>
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/players" element={<Players />} />
            <Route path="/teams" element={<Teams />} />
            <Route path="/matches" element={<Matches />} />
            <Route path="/player/:id" element={<PlayerDetail />} />
            <Route path="/team/:id" element={<TeamDetail />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
