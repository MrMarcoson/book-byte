import './App.css';

import { Routes, Route } from "react-router-dom";

import MainNavbar from './components/MainNavbar';
import Login from './views/Login';
import Register from './views/Register';
import Home from './views/Home';

function App() {
  return (
    <div className = "App">
      <MainNavbar></MainNavbar>
      <Routes>
        <Route path = "/" element = { <Login />} />
        <Route path = "register" element = { <Register />} />
        <Route path = "home" element = { <Home /> } />
      </Routes>
    </div>
  );
}

export default App;
