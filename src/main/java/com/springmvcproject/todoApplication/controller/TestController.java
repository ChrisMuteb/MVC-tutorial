package com.springmvcproject.todoApplication.controller;

import com.springmvcproject.todoApplication.entity.LocalSurveiller;
import com.springmvcproject.todoApplication.service.LocalSurveillerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.Optional;

@Controller
public class TestController {
    private final LocalSurveillerService localSurveillerService;

    public TestController(LocalSurveillerService localSurveillerService) {
        this.localSurveillerService = localSurveillerService;
    }

    @GetMapping("/testing")
    public String testMe(Model model){

//        LocalSurveiller localSurveiller = new LocalSurveiller("92", "026", "SPI", "Muteb", "Chris", "10-07-2026");
        Optional<LocalSurveiller> localSurveiller = localSurveillerService.findLocalSurveillerById(1L);
        LocalSurveiller local = new LocalSurveiller();

        if(localSurveiller.isPresent()){
            local = localSurveiller.get();
        }
        model.addAttribute("test", local);
        return "testing";
    }

    @GetMapping("/testing-input")
    public String editTest(Model model){
        Optional<LocalSurveiller> localSurveiller = localSurveillerService.findLocalSurveillerById(1L);
        LocalSurveiller local = new LocalSurveiller();

        if(localSurveiller.isPresent()){
            local = localSurveiller.get();
        }
        model.addAttribute("test", local);
        return "testing-input";
    }

    @PostMapping ("/testing-create")
    public String createdTest(@ModelAttribute LocalSurveiller localSurveiller){
        System.out.println("add service to save:" + localSurveiller);
        LocalSurveiller result = new LocalSurveiller(
                localSurveiller.getDepartement(), localSurveiller.getCommune(),
                localSurveiller.getSpi(), localSurveiller.getNom(), localSurveiller.getPrenom(), localSurveiller.getDate_de_decision()
        );
        result.setId(null);
        localSurveillerService.saveLocalSurveiller(result);
        return "redirect:/testing";
    }

    @PostMapping("/testing-update")
    public String updateTest(@ModelAttribute LocalSurveiller localSurveiller){
        System.out.println("add service to save:" + localSurveiller);
        LocalSurveiller local = localSurveillerService.findLocalSurveillerById(1L).get();
        local.setCommune(localSurveiller.getCommune());
        local.setDepartement(localSurveiller.getDepartement());
        local.setNom(localSurveiller.getNom());
        local.setPrenom(localSurveiller.getPrenom());
        localSurveillerService.saveLocalSurveiller(local);
        return "redirect:/testing";
    }
}
