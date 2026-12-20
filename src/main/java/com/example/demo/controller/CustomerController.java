package com.example.demo.controller;

import com.example.demo.service.FavoriteService;
import com.example.demo.service.PropertyService;
import com.example.demo.service.PropertyTypeService;
import com.example.demo.service.ViewingRequestService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class CustomerController {

    /** Демо-клиент из data.sql (авторизация клиента не требуется). */
    private static final long DEMO_CUSTOMER_ID = 1L;

    private final PropertyService propertyService;
    private final PropertyTypeService typeService;
    private final FavoriteService favoriteService;
    private final ViewingRequestService viewingService;

    public CustomerController(PropertyService propertyService,
                              PropertyTypeService typeService,
                              FavoriteService favoriteService,
                              ViewingRequestService viewingService) {
        this.propertyService = propertyService;
        this.typeService = typeService;
        this.favoriteService = favoriteService;
        this.viewingService = viewingService;
    }

    @GetMapping("/")
    public String catalog(@RequestParam(required = false) String city,
                          @RequestParam(required = false) Long typeId,
                          @RequestParam(required = false) BigDecimal maxPrice,
                          Model model) {
        model.addAttribute("properties", propertyService.search(city, typeId, maxPrice));
        model.addAttribute("types", typeService.findAll());
        model.addAttribute("city", city);
        model.addAttribute("typeId", typeId);
        model.addAttribute("maxPrice", maxPrice);
        return "customer/index";
    }

    @GetMapping("/properties/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("property", propertyService.getById(id));
        return "customer/detail";
    }

    @GetMapping("/favorites")
    public String favorites(Model model) {
        model.addAttribute("properties", favoriteService.findByCustomer(DEMO_CUSTOMER_ID));
        return "customer/favorites";
    }

    @PostMapping("/favorites/{propertyId}")
    public String addFavorite(@PathVariable Long propertyId) {
        favoriteService.add(DEMO_CUSTOMER_ID, propertyId);
        return "redirect:/favorites";
    }

    @PostMapping("/favorites/{propertyId}/remove")
    public String removeFavorite(@PathVariable Long propertyId) {
        favoriteService.remove(DEMO_CUSTOMER_ID, propertyId);
        return "redirect:/favorites";
    }

    @GetMapping("/viewings")
    public String myViewings(Model model) {
        model.addAttribute("requests", viewingService.findByCustomer(DEMO_CUSTOMER_ID));
        return "customer/viewings";
    }

    @PostMapping("/viewings")
    public String requestViewing(@RequestParam Long propertyId,
                                 @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        viewingService.create(DEMO_CUSTOMER_ID, propertyId, date);
        return "redirect:/viewings";
    }
}
