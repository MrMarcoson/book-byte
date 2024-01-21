import Table from 'react-bootstrap/Table';
import Container from 'react-bootstrap/Container';

import React, { useState, useEffect } from 'react';

const Home = () => {
    const [books, setBooks] = useState([])
    const [loading, setLoading] = useState(false)
    
    useEffect(() => {
      setLoading(true)
      fetch("https://jsonplaceholder.typicode.com/users")
        .then(response => response.json())
        .then(json => setBooks(json))
        .finally(() => {
          setLoading(false)
        })
    }, [])

    return (
        <div className="App">
          {loading ? (
            <div>Loading...</div>
          ) : (
            <>
              <h1>Your books</h1>
              <table border={1}>
                <tr>
                  <th>Name</th>
                  <th>Email</th>
                  <th>Phone</th>
                </tr>
                {books.map(user => (
                  <tr key={user.id}>
                    <td>{user.name}</td>
                    <td>{user.email}</td>
                    <td>{user.phone}</td>
                  </tr>
                ))}
              </table>
            </>
          )}
        </div>
      )
}

export default Home;