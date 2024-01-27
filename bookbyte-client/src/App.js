import { Routes, Route } from "react-router-dom";

import MainNavbar from './components/MainNavbar';
import Home from './views/Home';
import BorrowedBooks from "./views/BorrowedBooks";
import AdminPanel from "./views/AdminPanel";

import { useKeycloak } from "@react-keycloak/web";

function App() {
  const { keycloak } = useKeycloak();
  return (
    <div>
      <MainNavbar></MainNavbar>
        <Routes>
          <Route path="/" element={keycloak.authenticated ? <Home /> : <></>}/>
          <Route path="/borrowed-books" element={keycloak.authenticated ? <BorrowedBooks /> : <></>}/>
          <Route path="/admin" element={keycloak.authenticated && keycloak.hasRealmRole("admin") ? <AdminPanel /> : <></>}/>
        </Routes>
    </div>
  );
}

export default App;
