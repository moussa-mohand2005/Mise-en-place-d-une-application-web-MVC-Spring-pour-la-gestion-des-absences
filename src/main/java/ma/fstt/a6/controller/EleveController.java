package ma.fstt.a6.controller;

import ma.fstt.a6.model.Eleve;
import ma.fstt.a6.service.ClasseService;
import ma.fstt.a6.service.EleveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/eleves")
public class EleveController {
    
    @Autowired
    private EleveService eleveService;
    
    @Autowired
    private ClasseService classeService;
    
    @GetMapping
    public String listEleves(Model model) {
        List<Eleve> eleves = eleveService.getAllEleves();
        model.addAttribute("eleves", eleves);
        return "eleves/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("classes", classeService.getAllClasses());
        return "eleves/form";
    }
    
    @PostMapping("/save")
    public String saveEleve(@ModelAttribute Eleve eleve, 
                           @RequestParam(required = false) Long classeId,
                           RedirectAttributes redirectAttributes) {
        if (classeId != null) {
            var classe = classeService.getClasseById(classeId);
            if (classe.isPresent()) {
                eleve.setClasse(classe.get());
            }
        }
        eleveService.saveEleve(eleve);
        redirectAttributes.addFlashAttribute("message", "Élève enregistré avec succès!");
        return "redirect:/eleves";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var eleve = eleveService.getEleveById(id);
        if (eleve.isPresent()) {
            model.addAttribute("eleve", eleve.get());
            model.addAttribute("classes", classeService.getAllClasses());
            return "eleves/form";
        }
        redirectAttributes.addFlashAttribute("error", "Élève non trouvé!");
        return "redirect:/eleves";
    }
    
    @PostMapping("/update/{id}")
    public String updateEleve(@PathVariable Long id, 
                            @ModelAttribute Eleve eleve,
                            @RequestParam(required = false) Long classeId,
                            RedirectAttributes redirectAttributes) {
        try {
            if (classeId != null) {
                var classe = classeService.getClasseById(classeId);
                if (classe.isPresent()) {
                    eleve.setClasse(classe.get());
                }
            }
            eleveService.updateEleve(id, eleve);
            redirectAttributes.addFlashAttribute("message", "Élève mis à jour avec succès!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/eleves";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            eleveService.deleteEleve(id);
            redirectAttributes.addFlashAttribute("message", "Élève supprimé avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/eleves";
    }
    
    @GetMapping("/{id}")
    public String viewEleve(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var eleve = eleveService.getEleveById(id);
        if (eleve.isPresent()) {
            model.addAttribute("eleve", eleve.get());
            return "eleves/view";
        }
        redirectAttributes.addFlashAttribute("error", "Élève non trouvé!");
        return "redirect:/eleves";
    }
    
    @GetMapping("/classe/{idClasse}")
    public String getElevesByClasse(@PathVariable Long idClasse, Model model) {
        List<Eleve> eleves = eleveService.getElevesByClasse(idClasse);
        model.addAttribute("eleves", eleves);
        return "eleves/list";
    }
}

