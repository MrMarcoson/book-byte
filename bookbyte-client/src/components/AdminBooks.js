import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';
import Table from 'react-bootstrap/Table';

import React, { useState, useEffect } from 'react';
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
  
      const [books, setBooks] = useState([]);
      const [loading, setLoading] = useState(false);
      
      useEffect(() => {
        setLoading(true)
        fetch("http://localhost:8081/api/v1/books")
          .then(response => response.json())
          .then(json => {
            const bookPromises = json.content.map(book => (
              fetch(`http://localhost:8081/api/v1/copies/book/${book.id}/accessible`)
                .then(response => response.json())
                .then(copyJson => ({ book, accessibleCopies: copyJson.length }))
            ));

            return Promise.all(bookPromises);
          })
          .then(booksWithCopies => {
            console.log(booksWithCopies);
            setBooks(booksWithCopies);
          })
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
                <th>Published year</th>
                <th>Tags</th>
                <th>Copies</th>
              </tr>
            </thead>
              {loading ? (
                <tbody></tbody>
              ) : (
                <tbody>
                {books.map(book => (
                  <tr key={book.book.id}>
                    <td>{book.book.title}</td>
                    <td>{book.book.author}</td>
                    <td>{book.book.publishedYear}</td>
                    <td>{book.book.tags.map(x => x.name).join(", ")}</td>
                    <td>{book.accessibleCopies}</td>
                    <td><Button variant="danger" onClick={() => DeleteBook(keycloak, book.book.id)}>Delete</Button></td>
                    <td><Button onClick={() => AddCopy(keycloak, book.book.id)}>Add copy</Button></td>
                  </tr>
                ))}
                </tbody>
              )}
          </Table>
        </Container>
    )
}

export default AdminBooks;