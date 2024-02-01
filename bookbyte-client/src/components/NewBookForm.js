import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';
import Form from 'react-bootstrap/Form';
import Col from 'react-bootstrap/Col';

import React, { useState, useEffect } from 'react';
import { useKeycloak } from "@react-keycloak/web";

const NewBookForm = () => {
    const [title, setTitle] = useState();
    const [author, setAuthor] = useState();
    const [publishedYear, setPublishedYear] = useState();
    const [allTags, setAllTags] = useState([]);
    const [responseStatus, setResponseStatus] = useState();
    const [selectedTags, setSelectedTags] = useState([]);

    const { keycloak } = useKeycloak();

    function addBook(event){
      event.preventDefault();

      fetch("http://localhost:8081/api/v1/users", {
            method: 'POST',
            headers: {
              Accept: 'application/json',
              'Content-Type': 'application/json',
              'Authorization': "Bearer " + keycloak.token
            }
      });
      
      fetch("http://localhost:8081/api/v1/books", {
        method: 'POST',
        headers: {
          Accept: 'application/json',
          'Content-Type': 'application/json',
          'Authorization': "Bearer " + keycloak.token
        },
        body: JSON.stringify({
          author: author,
          title: title,
          publishedYear: publishedYear,
          tags: selectedTags
        })
      }).then((response) => {
          setResponseStatus(response.status);
      });
    }

    useEffect(() => {
      fetch("http://localhost:8081/api/v1/tags")
        .then(response => response.json())
        .then(json => setAllTags(json.content))
    }, [])

    const onInputTitle = ({target:{value}}) => setTitle(value);
    const onInputAuthor = ({target:{value}}) => setAuthor(value);
    const onInputPublishedYear = ({target:{value}}) => setPublishedYear(value);

    return (
      <Container>
        <h1>Add book</h1>
        <Form onSubmit={addBook}>
          <Form.Group className="mb-3" controlId="title">
            <Form.Label>Title</Form.Label>
            <Form.Control type="text" value={title ?? ""} onChange={onInputTitle} placeholder="Book title" />
          </Form.Group>

          <Form.Group className="mb-3" controlId="author">
            <Form.Label>Author</Form.Label>
            <Form.Control type="text" value={author ?? ""} onChange={onInputAuthor} placeholder="Book author" />
          </Form.Group>

          <Form.Group className="mb-3" controlId="publishedYear">
            <Form.Label>Published year</Form.Label>
            <Form.Control type="number"  value={publishedYear ?? 0} onChange={onInputPublishedYear} placeholder="2023" />
          </Form.Group>

          <Button variant="primary" type="submit">
            Add
          </Button>
        </Form>
        {responseStatus >= 200 && responseStatus < 300 && "Success"}
        {(responseStatus < 200 || responseStatus > 300) && "Error"}
      </Container>
      )
}

export default NewBookForm;