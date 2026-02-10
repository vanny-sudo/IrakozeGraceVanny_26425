package com.restaurant.controller;

import com.restaurant.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Restaurant Menu Management
 * Handles all menu item-related API endpoints
 */
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    // In-memory storage for menu items
    private List<MenuItem> menuItems = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data (8+ items across all categories)
    public MenuController() {
        // Appetizers
        menuItems.add(new MenuItem(nextId++, "Caesar Salad", "Fresh romaine lettuce with parmesan and croutons", 8.99, "Appetizer", true));
        menuItems.add(new MenuItem(nextId++, "Mozzarella Sticks", "Crispy fried mozzarella with marinara sauce", 7.99, "Appetizer", true));
        
        // Main Courses
        menuItems.add(new MenuItem(nextId++, "Grilled Salmon", "Atlantic salmon with lemon butter sauce", 22.99, "Main Course", true));
        menuItems.add(new MenuItem(nextId++, "Beef Steak", "8oz ribeye steak with garlic butter", 28.99, "Main Course", false));
        menuItems.add(new MenuItem(nextId++, "Chicken Alfredo", "Fettuccine pasta with creamy alfredo sauce", 16.99, "Main Course", true));
        
        // Desserts
        menuItems.add(new MenuItem(nextId++, "Chocolate Lava Cake", "Warm chocolate cake with vanilla ice cream", 9.99, "Dessert", true));
        menuItems.add(new MenuItem(nextId++, "Tiramisu", "Classic Italian dessert with coffee and mascarpone", 8.99, "Dessert", true));
        
        // Beverages
        menuItems.add(new MenuItem(nextId++, "Fresh Orange Juice", "Freshly squeezed orange juice", 4.99, "Beverage", true));
        menuItems.add(new MenuItem(nextId++, "Iced Coffee", "Cold brew coffee with ice", 3.99, "Beverage", false));
    }

    /**
     * GET /api/menu - Get all menu items
     * @return List of all menu items
     */
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItems);
    }

    /**
     * GET /api/menu/{id} - Get specific menu item by ID
     * @param id Menu item ID
     * @return Menu item or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> menuItem = menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
        
        return menuItem.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/menu/category/{category} - Get items by category
     * @param category Category name (Appetizer, Main Course, Dessert, Beverage)
     * @return List of menu items in the specified category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getMenuItemsByCategory(@PathVariable String category) {
        List<MenuItem> filteredItems = menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .toList();
        
        return ResponseEntity.ok(filteredItems);
    }

    /**
     * GET /api/menu/available?available=true - Get only available items
     * @param available Availability status (true/false)
     * @return List of menu items matching availability status
     */
    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableMenuItems(@RequestParam boolean available) {
        List<MenuItem> filteredItems = menuItems.stream()
                .filter(item -> item.isAvailable() == available)
                .toList();
        
        return ResponseEntity.ok(filteredItems);
    }

    /**
     * GET /api/menu/search?name={name} - Search menu items by name
     * @param name Name to search for (partial match)
     * @return List of matching menu items
     */
    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchMenuItemsByName(@RequestParam String name) {
        List<MenuItem> matchingItems = menuItems.stream()
                .filter(item -> item.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
        
        return ResponseEntity.ok(matchingItems);
    }

    /**
     * POST /api/menu - Add new menu item
     * @param menuItem Menu item object from request body
     * @return Created menu item with 201 status
     */
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem menuItem) {
        menuItem.setId(nextId++);
        menuItems.add(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItem);
    }

    /**
     * PUT /api/menu/{id}/availability - Toggle item availability
     * @param id Menu item ID
     * @return Updated menu item or 404 if not found
     */
    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        Optional<MenuItem> existingItem = menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
        
        if (existingItem.isPresent()) {
            MenuItem item = existingItem.get();
            item.setAvailable(!item.isAvailable());
            return ResponseEntity.ok(item);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/menu/{id} - Remove menu item
     * @param id Menu item ID to delete
     * @return 204 No Content if successful, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        boolean removed = menuItems.removeIf(item -> item.getId().equals(id));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}