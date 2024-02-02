import Table from 'react-bootstrap/Table';
import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';

import React, { useState, useEffect } from 'react';
import { useKeycloak } from "@react-keycloak/web";

async function getAccessibleCopyId(bookId) {
  let response = await fetch(`http://localhost:8081/api/v1/copies/book/${bookId}/accessible`);
  let json = await response.json();

  if (json.length == 0){
    return;
  }

  return json[0].id;
};

const BorrowBook = async (keycloak, bookId) => {
    fetch("http://localhost:8081/api/v1/users", {
              method: 'POST',
              headers: {
                Accept: 'application/json',
                'Content-Type': 'application/json',
                'Authorization': "Bearer " + keycloak.token
              }
    });

    let copyId = await getAccessibleCopyId(bookId);

    if (copyId == undefined) {
      return;
    }

    fetch("http://localhost:8081/api/v1/loans", {
              method: 'POST',
              headers: {
                Accept: 'application/json',
                'Content-Type': 'application/json',
                'Authorization': "Bearer " + keycloak.token
              },
              body: JSON.stringify({
                copy: {
                  id: copyId
                }
              })
    })
};

const ReserveBook = async (keycloak, bookId) => {
    fetch("http://localhost:8081/api/v1/users", {
      method: 'POST',
      headers: {
        Accept: 'application/json',
        'Content-Type': 'application/json',
        'Authorization': "Bearer " + keycloak.token
      }
    });

    let copyId = await getAccessibleCopyId(bookId);

    if (copyId == undefined) {
      return;
    }

    fetch("http://localhost:8081/api/v1/reservations", {
              method: 'POST',
              headers: {
                Accept: 'application/json',
                'Content-Type': 'application/json',
                'Authorization': "Bearer " + keycloak.token
              },
              body: JSON.stringify({
                copy: {
                  id: copyId
                }
              })
    })
};

const Home = () => {
    const { keycloak } = useKeycloak();

    const [books, setBooks] = useState([])
    const [loading, setLoading] = useState(false)
    
    useEffect(() => {
      setLoading(true)
      fetch("http://localhost:8081/api/v1/books")
        .then(response => response.json())
        .then(json => setBooks(json.content))
        .finally(() => {
          setLoading(false)
        })
    }, [])

    fetch("http://localhost:8081/api/v1/users", {
      method: 'POST',
      headers: {
        Accept: 'application/json',
        'Content-Type': 'application/json',
        'Authorization': "Bearer " + keycloak.token
      }
    });

    return (
      <Container>
        <h1>Lista ksiazek</h1>
        <Table striped bordered hover>
          <thead>
            <tr>
              <th>Title</th>
              <th>Author</th>
              <th>Published year</th>
              <th>Tags</th>
            </tr>
          </thead>
            {loading ? (
              <tbody></tbody>
            ) : (
              <tbody>
              {books.map(book => (
                <tr key={book.id}>
                  <td>{book.title}</td>
                  <td>{book.author}</td>
                  <td>{book.publishedYear}</td>
                  <td>{book.tags.map(x => x.name).join(", ")}</td>
                  <td><Button onClick={() => BorrowBook(keycloak, book.id)}>Borrow</Button></td>
                  <td><Button onClick={() => ReserveBook(keycloak, book.id)}>Reserve</Button></td>
                </tr>
              ))}
              </tbody>
            )}
        </Table>
      </Container>
      )
}

export default Home;