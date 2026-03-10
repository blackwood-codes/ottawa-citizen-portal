package com.silas.portal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.silas.portal.model.Claim;
import com.silas.portal.repository.ClaimRepository;

@Controller
public class PortalController {
	
	@Autowired
    private ClaimRepository repo;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("claim", new Claim());
     // Fetch all claims from the database and add to model
        model.addAttribute("claims", repo.findAll());
        return "index";
    }

 
    @PostMapping("/submit")
    public String saveClaim(@ModelAttribute Claim claim, RedirectAttributes redirectAttributes) {
        repo.save(claim);
        // Add a flash attribute
        redirectAttributes.addFlashAttribute("successMessage", "Claim submitted successfully!");
        return "redirect:/"; // Redirects to the GET "/" method
    }
}
