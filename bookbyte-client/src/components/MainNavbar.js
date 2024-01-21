import Container from 'react-bootstrap/Container';
import Nav from 'react-bootstrap/Nav';
import Navbar from 'react-bootstrap/Navbar';
import NavDropdown from 'react-bootstrap/NavDropdown';

import { NavLink } from "react-router-dom";

import 'bootstrap/dist/css/bootstrap.min.css'

function MainNavbar() {
    return (
      <Navbar expand="lg" className="bg-body-tertiary" bg="dark" data-bs-theme="dark">
        <Container>
          <Navbar.Brand href="#home">BookByte</Navbar.Brand>
          <Navbar.Toggle aria-controls="basic-navbar-nav" />
          <Navbar.Collapse id="basic-navbar-nav">
            <Nav className="me-auto">
              <NavLink to="/home">Home</NavLink>
              <NavLink to="/register">Register</NavLink>
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>
    );
}
  
export default MainNavbar;