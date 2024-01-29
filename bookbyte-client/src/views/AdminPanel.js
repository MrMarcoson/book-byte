import { Container } from 'react-bootstrap';
import NewBookForm from '../components/NewBookForm';
import NewCopyForm from '../components/NewCopyForm';
import NewTagForm from '../components/NewTagForm';

const AdminPanel = () => {
    return (
      <Container>
        <NewBookForm></NewBookForm>
        <NewCopyForm></NewCopyForm>
        <NewTagForm></NewTagForm>
      </Container>
    )
}

export default AdminPanel;