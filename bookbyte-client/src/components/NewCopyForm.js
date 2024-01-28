import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';
import Form from 'react-bootstrap/Form';

import React, { useState, useEffect } from 'react';
import { useKeycloak } from "@react-keycloak/web";

const NewCopyForm = () => {
    const { keycloak } = useKeycloak();

    const [bookId, setBookId] = useState();
    const [isAccessible, setIsAccessible] = useState();
    const [books, setBooks] = useState([])
    
    useEffect(() => {
      fetch("http://localhost:8081/api/v1/books")
        .then(response => response.json())
        .then(json => setBooks(json.content))
    }, [])

    function addCopy(event) {
      event.preventDefault();

      console.log(isAccessible, bookId);
      
      fetch("http://localhost:8081/api/v1/copies", {
        method: 'POST',
        headers: {
          Accept: 'application/json',
          'Content-Type': 'application/json',
          'Authorization': "Bearer " + keycloak.token
        },
        body: JSON.stringify({
            accessible: isAccessible,
            book: {
                id: bookId
            }
        })
      })
    }

    return (
      <Container>
        <h1>Add copy</h1>
        <Form onSubmit={addCopy}>
            <Form.Group className="mb-3" controlId="bookId">
                <Form.Label>Book id</Form.Label>
                <Form.Control as="select" value={bookId ?? 1} onChange={(e) => setBookId(e.target.value)}>
                    {books.map(book => (
                        <option key={book.id} value={book.id}>{book.id}</option>
                    ))}
                </Form.Control>
            </Form.Group>

            <Form.Group className="mb-3" controlId="isAccessible">
                <Form.Check checked={isAccessible ?? false} onChange={() => setIsAccessible(!isAccessible)} type="checkbox" label="Accessible" />
            </Form.Group>

            <Button variant="primary" type="submit">
            Add
            </Button>
        </Form>
      </Container>
      )
}

export default NewCopyForm;