import Table from 'react-bootstrap/Table';
import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';

import React, { useState, useEffect } from 'react';

const BorrowBook = (id) => {

};

const Home = () => {
    const [books, setBooks] = useState([])
    const [loading, setLoading] = useState(false)
    
    useEffect(() => {
      setLoading(true)
      fetch("http://localhost:8081/api/v1/books")
        .then(response => response.json())
        .then(json => setBooks(json))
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
              <></>
            ) : (
              <>
              {books.map(book => (
                <tr key={book.id}>
                  <td>{book.title}</td>
                  <td>{book.author}</td>
                  <td><Button onclick={BorrowBook(book.id)}>Borrow</Button></td>
                </tr>
              ))}
              </>
            )}
        </Table>
      </Container>
      )
}

export default Home;