
import { Link } from 'react-router-dom';
import React from 'react';

const Distribucion = ({ children }) =>
	<div className="App">
		<link
			rel="stylesheet"
			href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
			integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
			crossOrigin="anonymous"
		/>
		<nav className="navbar navbar-expand-lg navbar-light bg-light">
			<div className="container-fluid">
				<a className="navbar-brand" href="#">Formulario react</a>
				<div className="collapse navbar-collapse" id="navbarNav">
					<ul className="navbar-nav">
						<li className="nav-item">
							<Link to="/" className="nav-link" >Inicio</Link>
						</li>
						<li className="nav-item">
							<Link to="/" className="nav-link" >Opc</Link>
						</li>
					</ul>
				</div>
			</div>
		</nav>
		<div className="container min-vh-100 d-flex justify-content-center">
			{children}
		</div>
		<footer id="main-footer" className="d-flex flex-wrap justify-content-between align-items-center py-3 my-4 border-top">
			<div className="col-md-4 d-flex align-items-center">
				<span className="text-muted">
					Responsable del ejercicio: Michael Jimenez Ceron. Instituto Tecnol&oacute;gico de Orizaba.
				</span>
			</div>
		</footer>
	</div>
	;

export { Distribucion };
