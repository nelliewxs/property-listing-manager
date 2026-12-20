package com.example.demo.controller;

import com.example.demo.model.Agent;
import com.example.demo.model.Property;
import com.example.demo.model.PropertyStatus;
import com.example.demo.model.PropertyType;
import com.example.demo.service.AgentService;
import com.example.demo.service.PropertyService;
import com.example.demo.service.PropertyTypeService;
import com.example.demo.service.ViewingRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final PropertyService propertyService;
    private final PropertyTypeService typeService;
    private final AgentService agentService;
    private final ViewingRequestService viewingService;

    public AdminController(PropertyService propertyService,
                           PropertyTypeService typeService,
                           AgentService agentService,
                           ViewingRequestService viewingService) {
        this.propertyService = propertyService;
        this.typeService = typeService;
        this.agentService = agentService;
        this.viewingService = viewingService;
    }

    @GetMapping
    public String home() {
        return "redirect:/admin/properties";
    }

    // ---------- Properties ----------

    @GetMapping("/properties")
    public String properties(Model model) {
        model.addAttribute("properties", propertyService.findAll());
        return "admin/properties";
    }

    @GetMapping("/properties/new")
    public String newForm(Model model) {
        model.addAttribute("property", new Property());
        fillFormLists(model);
        return "admin/property-form";
    }

    @PostMapping("/properties")
    public String create(@RequestParam String title,
                         @RequestParam String address,
                         @RequestParam String city,
                         @RequestParam BigDecimal price,
                         @RequestParam double area,
                         @RequestParam int rooms,
                         @RequestParam Long typeId,
                         @RequestParam Long agentId) {
        propertyService.create(build(null, title, address, city, price, area, rooms, typeId, agentId, null));
        return "redirect:/admin/properties";
    }

    @GetMapping("/properties/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("property", propertyService.getById(id));
        fillFormLists(model);
        return "admin/property-form";
    }

    @PostMapping("/properties/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String address,
                         @RequestParam String city,
                         @RequestParam BigDecimal price,
                         @RequestParam double area,
                         @RequestParam int rooms,
                         @RequestParam Long typeId,
                         @RequestParam Long agentId,
                         @RequestParam PropertyStatus status) {
        propertyService.update(build(id, title, address, city, price, area, rooms, typeId, agentId, status));
        return "redirect:/admin/properties";
    }

    @PostMapping("/properties/{id}/delete")
    public String delete(@PathVariable Long id) {
        propertyService.delete(id);
        return "redirect:/admin/properties";
    }

    // ---------- Viewing requests ----------

    @GetMapping("/viewings")
    public String viewings(Model model) {
        model.addAttribute("requests", viewingService.findAll());
        return "admin/viewings";
    }

    @PostMapping("/viewings/{id}/approve")
    public String approve(@PathVariable Long id) {
        viewingService.approve(id);
        return "redirect:/admin/viewings";
    }

    @PostMapping("/viewings/{id}/reject")
    public String reject(@PathVariable Long id) {
        viewingService.reject(id);
        return "redirect:/admin/viewings";
    }

    // ---------- Agents ----------

    @GetMapping("/agents")
    public String agents(Model model) {
        model.addAttribute("agents", agentService.findAll());
        return "admin/agents";
    }

    @PostMapping("/agents")
    public String addAgent(@RequestParam String fullName, @RequestParam String phone) {
        agentService.create(fullName, phone);
        return "redirect:/admin/agents";
    }

    @PostMapping("/agents/{id}/delete")
    public String deleteAgent(@PathVariable Long id) {
        agentService.delete(id);
        return "redirect:/admin/agents";
    }

    // ---------- Property types ----------

    @GetMapping("/types")
    public String types(Model model) {
        model.addAttribute("types", typeService.findAll());
        return "admin/types";
    }

    @PostMapping("/types")
    public String addType(@RequestParam String name) {
        typeService.create(name);
        return "redirect:/admin/types";
    }

    @PostMapping("/types/{id}/delete")
    public String deleteType(@PathVariable Long id) {
        typeService.delete(id);
        return "redirect:/admin/types";
    }

    // ---------- helpers ----------

    private void fillFormLists(Model model) {
        model.addAttribute("types", typeService.findAll());
        model.addAttribute("agents", agentService.findAll());
        model.addAttribute("statuses", PropertyStatus.values());
    }

    private Property build(Long id, String title, String address, String city, BigDecimal price,
                           double area, int rooms, Long typeId, Long agentId, PropertyStatus status) {
        Property p = new Property();
        p.setId(id);
        p.setTitle(title);
        p.setAddress(address);
        p.setCity(city);
        p.setPrice(price);
        p.setArea(area);
        p.setRooms(rooms);
        p.setStatus(status);
        p.setType(new PropertyType(typeId, null));
        p.setAgent(new Agent(agentId, null, null));
        return p;
    }
}
