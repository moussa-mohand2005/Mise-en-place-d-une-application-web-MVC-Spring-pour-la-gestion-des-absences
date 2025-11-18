package ma.fstt.a6.controller;

import ma.fstt.a6.model.Enseignant;
import ma.fstt.a6.service.EnseignantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/enseignants")
public class EnseignantController {
    
    @Autowired
    private EnseignantService enseignantService;
    
    @GetMapping
    public String listEnseignants(Model model) {
        List<Enseignant> enseignants = enseignantService.getAllEnseignants();
        model.addAttribute("enseignants", enseignants);
        return "enseignants/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("enseignant", new Enseignant());
        return "enseignants/form";
    }
    
    @PostMapping("/save")
    public String saveEnseignant(@ModelAttribute Enseignant enseignant, RedirectAttributes redirectAttributes) {
        enseignantService.saveEnseignant(enseignant);
        redirectAttributes.addFlashAttribute("message", "Enseignant enregistré avec succès!");
        return "redirect:/enseignants";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var enseignant = enseignantService.getEnseignantById(id);
        if (enseignant.isPresent()) {
            model.addAttribute("enseignant", enseignant.get());
            return "enseignants/form";
        }
        redirectAttributes.addFlashAttribute("error", "Enseignant non trouvé!");
        return "redirect:/enseignants";
    }
    
    @PostMapping("/update/{id}")
    public String updateEnseignant(@PathVariable Long id, @ModelAttribute Enseignant enseignant, RedirectAttributes redirectAttributes) {
        try {
            enseignantService.updateEnseignant(id, enseignant);
            redirectAttributes.addFlashAttribute("message", "Enseignant mis à jour avec succès!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/enseignants";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEnseignant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            enseignantService.deleteEnseignant(id);
            redirectAttributes.addFlashAttribute("message", "Enseignant supprimé avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/enseignants";
    }
    
    @GetMapping("/{id}")
    public String viewEnseignant(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var enseignant = enseignantService.getEnseignantById(id);
        if (enseignant.isPresent()) {
            model.addAttribute("enseignant", enseignant.get());
            return "enseignants/view";
        }
        redirectAttributes.addFlashAttribute("error", "Enseignant non trouvé!");
        return "redirect:/enseignants";
    }
}

