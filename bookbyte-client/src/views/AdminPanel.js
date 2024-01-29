import { Container } from 'react-bootstrap';
import NewBookForm from '../components/NewBookForm';
import NewTagForm from '../components/NewTagForm';
import AdminBooks from '../components/AdminBooks';

const AdminPanel = () => {
    return (
      <Container>
        <AdminBooks></AdminBooks>
        <NewBookForm></NewBookForm>
        <NewTagForm></NewTagForm>
      </Container>
    )
}

export default AdminPanel;