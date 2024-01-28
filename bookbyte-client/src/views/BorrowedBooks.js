import Table from 'react-bootstrap/Table';
import Container from 'react-bootstrap/Container';

import React, { useState, useEffect } from 'react';

const BorrowedBooks = () => {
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
        <h1>My borrowed books</h1>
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
                </tr>
              ))}
              </tbody>
            )}
        </Table>
      </Container>
      )
}

export default BorrowedBooks;