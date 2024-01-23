import { Routes, Route } from "react-router-dom";

import MainNavbar from './components/MainNavbar';
import Home from './views/Home';
import ProtectedRoute from "./components/ProtectedRoute";

import { useKeycloak } from "@react-keycloak/web";

function App() {
  const { keycloak } = useKeycloak();
  return (
    <div>
      <MainNavbar></MainNavbar>
        <Routes>
          <Route path="/" element={keycloak.authenticated ? <Home /> : <></>}/>
        </Routes>
    </div>
  );
}

export default App;
