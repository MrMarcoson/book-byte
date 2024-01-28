import { Container } from 'react-bootstrap';
import NewBookForm from '../components/NewBookForm';
import NewCopyForm from '../components/NewCopyForm';

const AdminPanel = () => {
    return (
      <Container>
        <NewBookForm></NewBookForm>
        <NewCopyForm></NewCopyForm>
      </Container>
    )
}

export default AdminPanel;