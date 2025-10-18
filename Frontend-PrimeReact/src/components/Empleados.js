import { useState, useEffect } from 'react';

import { Button } from 'primereact/button';
import { Calendar } from 'primereact/calendar';
import { Checkbox } from 'primereact/checkbox';
import { ColorPicker } from 'primereact/colorpicker';
import { Dropdown } from 'primereact/dropdown';
import { FileUpload } from 'primereact/fileupload';
import { InputText } from 'primereact/inputtext';
import { InputTextarea } from 'primereact/inputtextarea';
import { Password } from 'primereact/password';
import { RadioButton } from 'primereact/radiobutton';
import { Slider } from 'primereact/slider';


const LineaTabla = ({ cuenta, contraseña, nombre, tipo }) => {
    return (
        <tr>
            <td>{cuenta}</td>
            <td>{contraseña}</td>
            <td>{nombre}</td>
            <td>{tipo}</td>
        </tr>
    );
}

const TablaEmpleado = () => {
    const [captura, setCaptura] = useState({
        cuenta: "",
        pass: "",
        nombre: "",
        tipo: 0,
    });
    const [enProceso, setEnProceso] = useState(true);
    const [lista, setLista] = useState([]);
    let listaItems = [];

    useEffect(() => {
        let bIgnora = false;

        async function buscarEmpleados() {
            let datos;
            try {
                datos = await (
                    await fetch(
                        "http://localhost:8888/SpringEmpCrud/empleados")
                ).json();
                if (!bIgnora) {
                    //Si está activo el efecto, pasa los datos
                    setLista(datos._embedded.empleadoDTOList);
                    setEnProceso(false);
                }
            } catch (error) {
                alert("Error al llamar al servidor");
                console.log(error);
            }
        }
        buscarEmpleados();


        return () => {
            bIgnora = true;
        };
    }, []);

    if (enProceso) {
        listaItems = [<tr key="-1"><td colSpan="2">...</td></tr>];
    } else {
        listaItems = lista.map((unElem) =>
            <LineaTabla key={unElem.id} cuenta={unElem.sCuenta} contraseña={unElem.sPassword} nombre={unElem.sNombreCompleto} tipo={unElem.nTipo} />
        );
    }

    const agregar = () => {
        fetch("http://localhost:8888/SpringEmpCrud/empleados/p", {
            method: "POST",
            body: 'sCuenta=' + captura.cuenta + '&sPassword=' + captura.pass + '&sNombreCompleto=' + captura.nombre + '&nTipo=' + captura.tipo,
            headers: { "Content-type": "application/x-www-form-urlencoded" },
        }).then((response) => response.json())
            .then((data) => {
                console.log(data);
            })
            .catch((err) => {
                console.log(err.message);
            });
            
        setCaptura({
            cuenta: "",
            pass: "",
            nombre: "",
            tipo: 0,
        })
        window.location.reload(false)

    }
    
    return (
        <div >
            <form onSubmit={e => e.preventDefault()}>
                <div class="mb-3">
                    <label htmlFor="txtNombre">Cuenta:</label>
                    <InputText type="text" id="txtNombre"
                        autoFocus required value={captura.cuenta}
                        onChange={e => setCaptura({ ...captura, cuenta: e.target.value })} />
                </div>

                <div class="mb-3">
                    <label htmlFor="txtPwd">Contrase&ntilde;a</label>
                    <Password id="txtPwd" autoFocus required
                        value={captura.pass}
                        onChange={e => setCaptura({ ...captura, pass: e.target.value })} />
                </div>

                <div class="mb-3">
                    <label htmlFor="txtNombre">Nombre:</label>
                    <InputText type="text" id="txtNombre"
                        autoFocus required value={captura.nombre}
                        onChange={e => setCaptura({ ...captura, nombre: e.target.value })} />
                </div>

                <div class="mb-3">
                    <label htmlFor="txtNum">Tipo:</label>
                    <InputText type="number" id="txtNum" min={1} max={3}
                        value={captura.tipo}
                        onChange={e => setCaptura({ ...captura, tipo: e.target.value })} />
                </div>
                <Button type="submit" label="ingresar"
                    icon="pi pi-check" onClick={e => agregar()} />
            </form>
            <table>
                <thead>
                    <tr>
                        <th>Cuenta</th>
                        <th>Contraseña</th>
                        <th>Nombre</th>
                        <th>Tipo</th>
                    </tr>
                </thead>
                <tbody>
                    {listaItems}
                </tbody>
            </table>
        </div>
    );
}

export { TablaEmpleado };