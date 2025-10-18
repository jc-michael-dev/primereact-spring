import './App.css';
import { BrowserRouter, Route, Routes } from 'react-router-dom';
import { Distribucion } from './components/Distribucion';
import { TablaEmpleado } from './components/Empleados';

function App() {

  return (
    <BrowserRouter>
      <Distribucion>
        <TablaEmpleado />
      </Distribucion>
    </BrowserRouter>
  );
}

export default App;
