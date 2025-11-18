package ma.fstt.a6.controller;

import ma.fstt.a6.model.Classe;
import ma.fstt.a6.service.ClasseService;
import ma.fstt.a6.service.EnseignantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/classes")
public class ClasseController {
    
    @Autowired
    private ClasseService classeService;
    
    @Autowired
    private EnseignantService enseignantService;
    
    @GetMapping
    public String listClasses(Model model) {
        List<Classe> classes = classeService.getAllClasses();
        model.addAttribute("classes", classes);
        return "classes/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("classe", new Classe());
        model.addAttribute("enseignants", enseignantService.getAllEnseignants());
        return "classes/form";
    }
    
    @PostMapping("/save")
    public String saveClasse(@ModelAttribute Classe classe,
                            @RequestParam(required = false) Long enseignantId,
                            RedirectAttributes redirectAttributes) {
        if (enseignantId != null) {
            var enseignant = enseignantService.getEnseignantById(enseignantId);
            if (enseignant.isPresent()) {
                classe.setEnseignant(enseignant.get());
            }
        }
        classeService.saveClasse(classe);
        redirectAttributes.addFlashAttribute("message", "Classe enregistrée avec succès!");
        return "redirect:/classes";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var classe = classeService.getClasseById(id);
        if (classe.isPresent()) {
            model.addAttribute("classe", classe.get());
            model.addAttribute("enseignants", enseignantService.getAllEnseignants());
            return "classes/form";
        }
        redirectAttributes.addFlashAttribute("error", "Classe non trouvée!");
        return "redirect:/classes";
    }
    
    @PostMapping("/update/{id}")
    public String updateClasse(@PathVariable Long id,
                               @ModelAttribute Classe classe,
                               @RequestParam(required = false) Long enseignantId,
                               RedirectAttributes redirectAttributes) {
        try {
            if (enseignantId != null) {
                var enseignant = enseignantService.getEnseignantById(enseignantId);
                if (enseignant.isPresent()) {
                    classe.setEnseignant(enseignant.get());
                }
            }
            classeService.updateClasse(id, classe);
            redirectAttributes.addFlashAttribute("message", "Classe mise à jour avec succès!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/classes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteClasse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            classeService.deleteClasse(id);
            redirectAttributes.addFlashAttribute("message", "Classe supprimée avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/classes";
    }
    
    @GetMapping("/{id}")
    public String viewClasse(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var classe = classeService.getClasseById(id);
        if (classe.isPresent()) {
            model.addAttribute("classe", classe.get());
            return "classes/view";
        }
        redirectAttributes.addFlashAttribute("error", "Classe non trouvée!");
        return "redirect:/classes";
    }
}

