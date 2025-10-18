package com.springempcrud.dao;

import com.springempcrud.dto.EmpleadoDTO;
import com.springempcrud.jpa.model.EmpleadoBiblioteca;
import com.springempcrud.jpa.repositories.EmpleadoIRep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpleadoDAO {
    private EmpleadoIRep oEmpRepo;
    private static final Logger logger = LoggerFactory.getLogger(EmpleadoDAO.class);

    public EmpleadoDAO(EmpleadoIRep oEmpRepo) {
        this.oEmpRepo = oEmpRepo;
    }

    public List<EmpleadoDTO> buscarTodosEmp(){
        List<EmpleadoDTO> listaEmp = new ArrayList<>();
        EmpleadoDTO oEnt;
        for(EmpleadoBiblioteca e:oEmpRepo.findAll()){
            oEnt = new EmpleadoDTO(e.getsCuenta(), e.getsPassword(), e.getsNombreCompleto(), e.getnTipo());
            listaEmp.add(oEnt);
        }
        return listaEmp;
    }

    public EmpleadoDTO buscar(String sCuenta){
        EmpleadoDTO oRet = null;
        EmpleadoBiblioteca oEnt = null;
        if(oEmpRepo.findById(sCuenta).isPresent()){
            oEnt = oEmpRepo.findById(sCuenta).get();
            oRet = new EmpleadoDTO(sCuenta, oEnt.getsPassword(),oEnt.getsNombreCompleto(),oEnt.getnTipo());
        }
        return oRet;
    }

    public EmpleadoDTO insertar(EmpleadoDTO oEmp){
        EmpleadoBiblioteca oTemporal;
        try {
            oTemporal = this.oEmpRepo.save(
                    new EmpleadoBiblioteca(
                            oEmp.getsCuenta(),
                            oEmp.getsPassword(),
                            oEmp.getsNombreCompleto(),
                            oEmp.getnTipo()
                    )
            );
            if (!oTemporal.getsCuenta().isEmpty()) {
                oEmp.setsCuenta(oTemporal.getsCuenta());
            } else {
                oEmp = null;
            }
        }catch (Exception e){
            logger.info(e.getMessage());
            oEmp = null;
        }
        return oEmp;
    }

    public EmpleadoDTO modificar(EmpleadoDTO oEmp){
        EmpleadoBiblioteca oTemporal;
        try {
            oTemporal = oEmpRepo.findById(oEmp.getsCuenta()).get();
            oTemporal.setsPassword(oEmp.getsPassword());
            oTemporal.setsNombreCompleto(oEmp.getsNombreCompleto());
            oTemporal.setnTipo(oEmp.getnTipo());
            oTemporal = this.oEmpRepo.save(oTemporal);

            if (!oTemporal.getsCuenta().isEmpty()) {
                oEmp.setsCuenta(oTemporal.getsCuenta());
            } else {
                oEmp = null;
            }
        }catch (Exception e){
            logger.info(e.getMessage());
        }
        return oEmp;
    }

    public int eliminar(EmpleadoDTO oEmp){
        int nRet = -1;
        EmpleadoBiblioteca oTemporal;
        try{
            oTemporal = oEmpRepo.findById(oEmp.getsCuenta()).get();
            this.oEmpRepo.delete(oTemporal);
        }catch (Exception e){
            logger.info(e.getMessage());
        }
        return nRet;
    }

}
