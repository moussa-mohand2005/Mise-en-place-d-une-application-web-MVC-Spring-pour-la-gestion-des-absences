package ma.fstt.a6.controller;

import ma.fstt.a6.model.Seance;
import ma.fstt.a6.service.ClasseService;
import ma.fstt.a6.service.EnseignantService;
import ma.fstt.a6.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.Time;
import java.util.List;

@Controller
@RequestMapping("/seances")
public class SeanceController {
    
    @Autowired
    private SeanceService seanceService;
    
    @Autowired
    private ClasseService classeService;
    
    @Autowired
    private EnseignantService enseignantService;
    
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        // Convertir String vers Time pour heureDebut et heureFin
        binder.registerCustomEditor(Time.class, "heureDebut", new CustomTimeEditor());
        binder.registerCustomEditor(Time.class, "heureFin", new CustomTimeEditor());
    }
    
    // Classe interne pour convertir String vers Time
    private static class CustomTimeEditor extends java.beans.PropertyEditorSupport {
        @Override
        public void setAsText(String text) throws IllegalArgumentException {
            if (text == null || text.trim().isEmpty()) {
                setValue(null);
            } else {
                try {
                    // Format HH:mm (ex: 09:00, 12:15)
                    String[] parts = text.split(":");
                    int hours = Integer.parseInt(parts[0]);
                    int minutes = Integer.parseInt(parts[1]);
                    long milliseconds = (hours * 3600L + minutes * 60L) * 1000L;
                    Time time = new Time(milliseconds);
                    setValue(time);
                } catch (Exception e) {
                    throw new IllegalArgumentException("Format de temps invalide: " + text + ". Format attendu: HH:mm", e);
                }
            }
        }
        
        @Override
        public String getAsText() {
            Time time = (Time) getValue();
            if (time == null) {
                return "";
            }
            long totalSeconds = time.getTime() / 1000;
            int hours = (int) (totalSeconds / 3600);
            int minutes = (int) ((totalSeconds % 3600) / 60);
            return String.format("%02d:%02d", hours, minutes);
        }
    }
    
    @GetMapping
    public String listSeances(Model model) {
        List<Seance> seances = seanceService.getAllSeances();
        model.addAttribute("seances", seances);
        return "seances/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("seance", new Seance());
        model.addAttribute("classes", classeService.getAllClasses());
        model.addAttribute("enseignants", enseignantService.getAllEnseignants());
        return "seances/form";
    }
    
    @PostMapping("/save")
    public String saveSeance(@ModelAttribute Seance seance,
                            @RequestParam(required = false) Long classeId,
                            @RequestParam(required = false) Long enseignantId,
                            RedirectAttributes redirectAttributes) {
        if (classeId != null) {
            var classe = classeService.getClasseById(classeId);
            if (classe.isPresent()) {
                seance.setClasse(classe.get());
            }
        }
        if (enseignantId != null) {
            var enseignant = enseignantService.getEnseignantById(enseignantId);
            if (enseignant.isPresent()) {
                seance.setEnseignant(enseignant.get());
            }
        }
        seanceService.saveSeance(seance);
        redirectAttributes.addFlashAttribute("message", "Séance enregistrée avec succès!");
        return "redirect:/seances";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var seance = seanceService.getSeanceById(id);
        if (seance.isPresent()) {
            model.addAttribute("seance", seance.get());
            model.addAttribute("classes", classeService.getAllClasses());
            model.addAttribute("enseignants", enseignantService.getAllEnseignants());
            return "seances/form";
        }
        redirectAttributes.addFlashAttribute("error", "Séance non trouvée!");
        return "redirect:/seances";
    }
    
    @PostMapping("/update/{id}")
    public String updateSeance(@PathVariable Long id,
                              @ModelAttribute Seance seance,
                              @RequestParam(required = false) Long classeId,
                              @RequestParam(required = false) Long enseignantId,
                              RedirectAttributes redirectAttributes) {
        try {
            if (classeId != null) {
                var classe = classeService.getClasseById(classeId);
                if (classe.isPresent()) {
                    seance.setClasse(classe.get());
                }
            }
            if (enseignantId != null) {
                var enseignant = enseignantService.getEnseignantById(enseignantId);
                if (enseignant.isPresent()) {
                    seance.setEnseignant(enseignant.get());
                }
            }
            seanceService.updateSeance(id, seance);
            redirectAttributes.addFlashAttribute("message", "Séance mise à jour avec succès!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/seances";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteSeance(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            seanceService.deleteSeance(id);
            redirectAttributes.addFlashAttribute("message", "Séance supprimée avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/seances";
    }
    
    @GetMapping("/{id}")
    public String viewSeance(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var seance = seanceService.getSeanceById(id);
        if (seance.isPresent()) {
            model.addAttribute("seance", seance.get());
            return "seances/view";
        }
        redirectAttributes.addFlashAttribute("error", "Séance non trouvée!");
        return "redirect:/seances";
    }
}

