package com.itsqmet.controlador;

import com.itsqmet.modelo.HistorialClinico;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/historialClinico")
public class RegistroControler {

    // LEER - Mostrar lista de historiales
    @GetMapping
    public String listaClinica(Model model) {
        // Aquí puedes agregar lógica para mostrar múltiples historiales
        // Por ahora, retornamos la vista básica
        return "pages/historiaClinica";
    }

    // GUARDAR - Mostrar formulario
    @GetMapping("/registroClinica")
    public String formularioClinico(Model model) {
        HistorialClinico historialClinico = new HistorialClinico();
        model.addAttribute("historialClinico", historialClinico);
        return "/pages/registroForm";
    }

    // PROCESAR - Guardar datos del formulario con validación
    @PostMapping("/enviarHistorial")
    public String guardarHistorial(@Valid @ModelAttribute HistorialClinico historialClinico,
                                   BindingResult bindingResult,
                                   Model model) {

        if(bindingResult.hasErrors()) {
            model.addAttribute("errores", bindingResult.getAllErrors());
            return "pages/registroForm";
        } else {
            model.addAttribute("historialClinico", historialClinico);
            return "pages/historiaClinica";
        }
    }
}