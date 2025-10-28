package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("formInfo", new FormInfo());
        return "formView";
    }
    

    @PostMapping("/myForm/submit")
    public String showFormSubmit(FormInfo formInfo,Model model) {
        int resultado = formInfo.getNum1() + formInfo.getNum2();
        model.addAttribute("resultado", resultado);
        return "formSubmitView";
    }
    
}


// APUNTES
// el @Scope("session") se añade en el service
// un service es la logica de negocio, vemos lo que pide el cliente, metodos