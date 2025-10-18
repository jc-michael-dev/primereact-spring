package com.springempcrud.controller.apiweb;

import com.springempcrud.dao.EmpleadoDAO;
import com.springempcrud.dto.EmpleadoDTO;
import com.springempcrud.exceptions.BadRequestException;
import com.springempcrud.exceptions.ResourceNotCreatedUpdatedException;
import com.springempcrud.exceptions.ResourceNotFoundException;
import com.springempcrud.fbo.EmpleadoForm;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/empleados")
@CrossOrigin(origins = "*")
public class EmpCrudController {
    private final EmpleadoDAO oServEmp;

    private static final Logger logger =
            LoggerFactory.getLogger(EmpCrudController.class);

    public EmpCrudController(EmpleadoDAO oServEmp) {
        this.oServEmp = oServEmp;
    }

    @CrossOrigin(origins = "*")
    @GetMapping(value="/{sCuenta}", produces={ "application/json"})
    public EntityModel<EmpleadoDTO> buscar(@PathVariable("sCuenta") String sCuenta){
        EmpleadoDTO oRet;
        oRet = oServEmp.buscar(sCuenta);
        if (oRet == null){
            throw new ResourceNotFoundException("empleado", sCuenta);
        }
        return EntityModel.of(oRet,
                linkTo(methodOn(EmpCrudController.class).buscar(sCuenta)).withSelfRel()
        );
    }

    @CrossOrigin(origins = "*")
    @GetMapping(produces={ "application/json"})
    @ResponseBody
    CollectionModel<EntityModel<EmpleadoDTO>> buscarTodos(){
        ArrayList<EmpleadoDTO> listaDeDao;
        List<EntityModel<EmpleadoDTO>> listaConUrls;

        listaDeDao = new ArrayList<>(oServEmp.buscarTodosEmp());
        if(listaDeDao.isEmpty()){
            throw new ResourceNotFoundException("empleado", "todos");
        }
        listaConUrls = listaDeDao.stream()
                .map(emp -> EntityModel.of(emp,
                        linkTo(methodOn(EmpCrudController.class).buscar(
                                emp.getsCuenta())
                        ).withSelfRel()
                )).collect(Collectors.toList());
        return CollectionModel.of(listaConUrls,
                linkTo(methodOn(EmpCrudController.class).buscarTodos()).withSelfRel());
    }

    @PostMapping(value="/p", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public EntityModel<EmpleadoDTO> agregar(@Valid EmpleadoForm oFrm){
        EmpleadoDTO oEmp =  new EmpleadoDTO(oFrm.getsCuenta(), oFrm.getsPassword(), oFrm.getsNombreCompleto(), oFrm.getnTipo());
        if (oEmp!=null){
            try{
                oEmp = oServEmp.insertar(oEmp);
            }catch (Exception e){
                logger.info(e.getMessage());
            }
        }
        if (oEmp == null){
            throw new ResourceNotCreatedUpdatedException("empleado",
                    " con nombre "+oFrm.getsNombreCompleto());
        }
        return EntityModel.of(oEmp,
                linkTo(methodOn(EmpCrudController.class)
                        .buscar(oEmp.getsCuenta())).withSelfRel()
        );
    }

    @PutMapping(value="/")
    public EntityModel<EmpleadoDTO> modificar(@Valid EmpleadoForm oFrm){
        EmpleadoDTO oEmp = null;
        if(oFrm.getsCuenta().isEmpty()){
            throw new BadRequestException("empleado");
        }else{
            oEmp =new EmpleadoDTO(oFrm.getsCuenta(), oFrm.getsPassword(), oFrm.getsNombreCompleto(), oFrm.getnTipo());
        }
        if (oEmp!=null){
            oEmp.setsCuenta(oFrm.getsCuenta());
            try{
                oEmp = oServEmp.modificar(oEmp);
            }catch (Exception e){
                logger.info(e.getMessage());
            }
        }
        if (oEmp == null){
            throw new ResourceNotCreatedUpdatedException("empleado",
                    " con nombre "+oFrm.getsNombreCompleto());
        }
        return EntityModel.of(oEmp,
                linkTo(methodOn(EmpCrudController.class)
                        .buscar(oEmp.getsCuenta())).withSelfRel()
        );
    }

    @DeleteMapping(value="/{sCuenta}")
    @ResponseBody
    public ResponseEntity<String> eliminar(
            @PathVariable("sCuenta") String sCuenta){
        ResponseEntity<String> objResp;
        EmpleadoDTO oEmp = null;
        int nAfectados = 0;
        if(sCuenta.isEmpty()){
            objResp = new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }else {
            oEmp = new EmpleadoDTO();
            if (oEmp!=null){
                oEmp.setsCuenta(sCuenta);
                try{
                    nAfectados = oServEmp.eliminar(oEmp);
                }catch (Exception e){
                    logger.info(e.getMessage());
                }
            }
            if (nAfectados>0)
                objResp = new ResponseEntity<>("Empleado eliminado",
                        HttpStatus.OK);
            else
                objResp = new ResponseEntity<>("No eliminado",
                        HttpStatus.NOT_ACCEPTABLE);
        }
        return objResp;
    }
}
