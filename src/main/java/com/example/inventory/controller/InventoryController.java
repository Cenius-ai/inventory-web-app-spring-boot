package com.example.inventory.controller;

import com.example.inventory.model.Item;
import com.example.inventory.repository.ItemRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class InventoryController {

    private final ItemRepository itemRepository;

    public InventoryController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Item> items = itemRepository.findAll();
        model.addAttribute("items", items);
        model.addAttribute("totalItems", items.size());

        int totalStock = items.stream().mapToInt(Item::getQuantity).sum();
        model.addAttribute("totalStock", totalStock);

        long lowStockCount = items.stream().filter(i -> i.getQuantity() < 10).count();
        model.addAttribute("lowStockCount", lowStockCount);

        return "dashboard";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        if (!model.containsAttribute("item")) {
            model.addAttribute("item", new Item());
        }
        return "add-item";
    }

    @PostMapping("/add")
    public String addItem(@Valid @ModelAttribute("item") Item item,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.item", bindingResult);
            redirectAttributes.addFlashAttribute("item", item);
            return "redirect:/add";
        }

        itemRepository.save(item);
        redirectAttributes.addFlashAttribute("successMessage",
                "Item \"" + item.getName() + "\" added successfully.");
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        Optional<Item> optionalItem = itemRepository.findById(id);

        if (optionalItem.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Item with ID " + id + " not found.");
            return "redirect:/";
        }

        if (!model.containsAttribute("item")) {
            model.addAttribute("item", optionalItem.get());
        }
        return "edit-item";
    }

    @PostMapping("/edit/{id}")
    public String editItem(@PathVariable Long id,
                           @Valid @ModelAttribute("item") Item updatedItem,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.item", bindingResult);
            redirectAttributes.addFlashAttribute("item", updatedItem);
            return "redirect:/edit/" + id;
        }

        Optional<Item> optionalItem = itemRepository.findById(id);
        if (optionalItem.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Item with ID " + id + " not found.");
            return "redirect:/";
        }

        Item existing = optionalItem.get();
        existing.setName(updatedItem.getName());
        existing.setQuantity(updatedItem.getQuantity());
        itemRepository.save(existing);

        redirectAttributes.addFlashAttribute("successMessage",
                "Item \"" + existing.getName() + "\" updated successfully.");
        return "redirect:/";
    }
}
