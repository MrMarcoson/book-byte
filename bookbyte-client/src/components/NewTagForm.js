import Container from 'react-bootstrap/Container';
import Button from 'react-bootstrap/Button';
import Form from 'react-bootstrap/Form';

import React, { useState } from 'react';
import { useKeycloak } from "@react-keycloak/web";

const NewTagForm = () => {
    const { keycloak } = useKeycloak();

    const [tagName, setTagName] = useState();
    const [responseStatus, setResponseStatus] = useState();
    
    function addTag(event) {
      event.preventDefault();

      fetch("http://localhost:8081/api/v1/users", {
            method: 'POST',
            headers: {
              Accept: 'application/json',
              'Content-Type': 'application/json',
              'Authorization': "Bearer " + keycloak.token
            }
      });
      
      fetch("http://localhost:8081/api/v1/tags", {
        method: 'POST',
        headers: {
          Accept: 'application/json',
          'Content-Type': 'application/json',
          'Authorization': "Bearer " + keycloak.token
        },
        body: JSON.stringify({
            name: tagName
        })
      }).then((response) => {
        setResponseStatus(response.status);
      });
    }

    const onInputTagName = ({target:{value}}) => setTagName(value);

    return (
      <Container>
        <h1>Add tag</h1>
        <Form onSubmit={addTag}>
            <Form.Group className="mb-3" controlId="title">
                <Form.Label>Tag name</Form.Label>
                <Form.Control type="text" value={tagName ?? ""} onChange={onInputTagName} placeholder="Tag name" />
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

export default NewTagForm;