import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';

import React, { useState } from 'react';
import { useKeycloak } from "@react-keycloak/web";

const DeleteBook = (keycloak, bookId) => {  
    fetch(`http://localhost:8081/api/v1/books/${bookId}`, {
              method: 'DELETE',
              headers: {
                Accept: 'application/json',
                'Content-Type': 'application/json',
                'Authorization': "Bearer " + keycloak.token
              }
    });
  };
  
  const AddCopy = async (keycloak, bookId) => {      
    fetch("http://localhost:8081/api/v1/copies", {
        method: 'POST',
        headers: {
          Accept: 'application/json',
          'Content-Type': 'application/json',
          'Authorization': "Bearer " + keycloak.token
        },
        body: JSON.stringify({
            accessible: true,
            book: {
                id: bookId
            }
        })
      })
  };
  
  const AdminBooks = () => {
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
  
      return (
        <Container>
          <h1>Lista ksiazek</h1>
          <Table striped bordered hover>
            <thead>
              <tr>
                <th>Title</th>
                <th>Author</th>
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
                    <td><Button onClick={() => DeleteBook(keycloak, book.id)}>Delete</Button></td>
                    <td><Button onClick={() => AddCopy(keycloak, book.id)}>Add copy</Button></td>
                  </tr>
                ))}
                </tbody>
              )}
          </Table>
        </Container>
    )
}

export default AdminBooks;