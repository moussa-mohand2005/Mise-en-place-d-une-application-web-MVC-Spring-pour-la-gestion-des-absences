package ma.fstt.a6.controller;

import ma.fstt.a6.model.Absence;
import ma.fstt.a6.service.AbsenceService;
import ma.fstt.a6.service.EleveService;
import ma.fstt.a6.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/absences")
public class AbsenceController {
    
    @Autowired
    private AbsenceService absenceService;
    
    @Autowired
    private EleveService eleveService;
    
    @Autowired
    private SeanceService seanceService;
    
    @GetMapping
    public String listAbsences(Model model) {
        List<Absence> absences = absenceService.getAllAbsences();
        model.addAttribute("absences", absences);
        return "absences/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("absence", new Absence());
        model.addAttribute("eleves", eleveService.getAllEleves());
        model.addAttribute("seances", seanceService.getAllSeances());
        return "absences/form";
    }
    
    @PostMapping("/save")
    public String saveAbsence(@ModelAttribute Absence absence,
                            @RequestParam(required = false) Long eleveId,
                            @RequestParam(required = false) Long seanceId,
                            RedirectAttributes redirectAttributes) {
        if (eleveId != null) {
            var eleve = eleveService.getEleveById(eleveId);
            if (eleve.isPresent()) {
                absence.setEleve(eleve.get());
            }
        }
        if (seanceId != null) {
            var seance = seanceService.getSeanceById(seanceId);
            if (seance.isPresent()) {
                absence.setSeance(seance.get());
            }
        }
        absenceService.saveAbsence(absence);
        redirectAttributes.addFlashAttribute("message", "Absence enregistrée avec succès!");
        return "redirect:/absences";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var absence = absenceService.getAbsenceById(id);
        if (absence.isPresent()) {
            model.addAttribute("absence", absence.get());
            model.addAttribute("eleves", eleveService.getAllEleves());
            model.addAttribute("seances", seanceService.getAllSeances());
            return "absences/form";
        }
        redirectAttributes.addFlashAttribute("error", "Absence non trouvée!");
        return "redirect:/absences";
    }
    
    @PostMapping("/update/{id}")
    public String updateAbsence(@PathVariable Long id,
                               @ModelAttribute Absence absence,
                               @RequestParam(required = false) Long eleveId,
                               @RequestParam(required = false) Long seanceId,
                               RedirectAttributes redirectAttributes) {
        try {
            if (eleveId != null) {
                var eleve = eleveService.getEleveById(eleveId);
                if (eleve.isPresent()) {
                    absence.setEleve(eleve.get());
                }
            }
            if (seanceId != null) {
                var seance = seanceService.getSeanceById(seanceId);
                if (seance.isPresent()) {
                    absence.setSeance(seance.get());
                }
            }
            absenceService.updateAbsence(id, absence);
            redirectAttributes.addFlashAttribute("message", "Absence mise à jour avec succès!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/absences";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteAbsence(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            absenceService.deleteAbsence(id);
            redirectAttributes.addFlashAttribute("message", "Absence supprimée avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/absences";
    }
    
    @GetMapping("/{id}")
    public String viewAbsence(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var absence = absenceService.getAbsenceById(id);
        if (absence.isPresent()) {
            model.addAttribute("absence", absence.get());
            return "absences/view";
        }
        redirectAttributes.addFlashAttribute("error", "Absence non trouvée!");
        return "redirect:/absences";
    }
    
    @GetMapping("/eleve/{idEleve}")
    public String getAbsencesByEleve(@PathVariable Long idEleve, Model model) {
        List<Absence> absences = absenceService.getAbsencesByEleve(idEleve);
        model.addAttribute("absences", absences);
        return "absences/list";
    }
    
    @GetMapping("/justifiees/{justifiee}")
    public String getAbsencesByJustifiee(@PathVariable Boolean justifiee, Model model) {
        List<Absence> absences = absenceService.getAbsencesByJustifiee(justifiee);
        model.addAttribute("absences", absences);
        return "absences/list";
    }
}

