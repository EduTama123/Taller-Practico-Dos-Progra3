package com.itsqmet.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexControler {

    //GET: visualizar o leer informacion - Read
    //POST: enviar o guardar informacion - Create - insert
    //PUT: modificar o actualizar informacion - update
    //DELETE: eliminar informacion - delete

    @GetMapping("/inicio")
    public String home() {
        return "index";
    }

}
