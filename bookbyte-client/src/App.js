import { Routes, Route } from "react-router-dom";

import MainNavbar from './components/MainNavbar';
import Home from './views/Home';
import AdminPanel from "./views/AdminPanel";
import UserView from "./views/UserView";

import { useKeycloak } from "@react-keycloak/web";

function App() {
  const { keycloak } = useKeycloak();
  return (
    <div>
      <MainNavbar></MainNavbar>
        <Routes>
          <Route path="/" element={keycloak.authenticated ? <Home /> : <></>}/>
          <Route path="/admin" element={keycloak.authenticated && keycloak.hasRealmRole("admin") ? <AdminPanel /> : <></>}/>
          <Route path="/user" element={keycloak.authenticated ? <UserView /> : <></>}/>
        </Routes>
    </div>
  );
}

export default App;
