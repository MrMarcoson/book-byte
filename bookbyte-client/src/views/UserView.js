import Table from 'react-bootstrap/Table';
import Container from 'react-bootstrap/Container';

import React, { useState, useEffect } from 'react';

import { useKeycloak } from "@react-keycloak/web";

const UserView = () => {
    const [reservations, setReservations] = useState([]);
    const [loans, setLoans] = useState([]);
    const [loadingLoans, setLoadingLoans] = useState(false)
    const [loadingReservations, setLoadingReservations] = useState(false)

    const { keycloak } = useKeycloak();
    
    useEffect(() => {
        setLoadingReservations(true);
        fetch("http://localhost:8081/api/v1/reservations/user", {
            method: 'GET',
              headers: {
                Accept: 'application/json',
                'Authorization': "Bearer " + keycloak.token
              }
            })
            .then(response => response.json())
            .then(json => setReservations(json))
            .finally(() => {
                setLoadingReservations(false);
            })
    }, []);

    useEffect(() => {
        setLoadingLoans(true);
        fetch("http://localhost:8081/api/v1/loans/user", {
            method: 'GET',
            headers: {
              Accept: 'application/json',
              'Authorization': "Bearer " + keycloak.token
            }
            })
            .then(response => response.json())
            .then(json => setLoans(json))
            .finally(() => {
                setLoadingLoans(false);
            })
      }, []);

    return (
      <Container>
        <h1>{keycloak.idTokenParsed.preferred_username}</h1>
        <h1>My borrowed books</h1>
        <Table striped bordered hover>
          <thead>
            <tr>
              <th>Title</th>
              <th>Author</th>
              <th>Return Date</th>
            </tr>
          </thead>
            {loadingLoans ? (
                <tbody></tbody>
              ) : (
              <tbody>
              {loans.map(loan => (
                <tr key={loan.id}>
                    <td>{loan.copy.book.title}</td>
                    <td>{loan.copy.book.author}</td>
                    <td>{loan.returnDate}</td>
                </tr>
              ))}
              </tbody>
            )}
        </Table>
        <h1>My reserved books</h1>
        <Table striped bordered hover>
            <thead>
                <tr>
                    <th>Title</th>
                    <th>Author</th>
                    <th>Created At</th>
                </tr>
            </thead>
            {loadingReservations ? (
                <tbody></tbody>
              ) : (
            <tbody>
              {reservations.map(reservation => (
                <tr key={reservation.id}>
                    <td>{reservation.copy.book.title}</td>
                    <td>{reservation.copy.book.author}</td>
                    <td>{reservation.createdAt}</td>
                </tr>
              ))}
            </tbody> 
            )}
        </Table>
      </Container>
      )
}

export default UserView;