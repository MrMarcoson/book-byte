import Navbar from 'react-bootstrap/Navbar';

import { useKeycloak } from "@react-keycloak/web";
import { NavLink, Link } from "react-router-dom";

import 'bootstrap/dist/css/bootstrap.min.css'

function MainNavbar() {
    const { keycloak, initialized } = useKeycloak();
    return (
      <Navbar expand="lg" className="bg-body-tertiary" bg="dark" data-bs-theme="dark">
          <Navbar.Brand as={Link} to="/">BookByte</Navbar.Brand>
          {!keycloak.authenticated && <NavLink to="/" onClick={keycloak.register}>Register</NavLink>}
          {!keycloak.authenticated && <NavLink to="/" onClick={keycloak.login}>Login</NavLink>}
      </Navbar>
    );
}
  
export default MainNavbar;