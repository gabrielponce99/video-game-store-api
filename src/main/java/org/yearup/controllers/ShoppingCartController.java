package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ProductService;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;
    private final ProductService productService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService, ProductService productService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
        this.productService = productService;
    }

    @GetMapping("")
    public ShoppingCart getCart(Principal principal) {
        int userId = getUserId(principal);
        return shoppingCartService.getByUserId(userId);
    }

    @PostMapping("products/{id}")
    public ResponseEntity<ShoppingCart> addProduct(Principal principal, @PathVariable int id) {
        if (productService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        int userId = getUserId(principal);
        ShoppingCart cart = shoppingCartService.addProduct(userId, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("products/{id}")
    public ShoppingCart updateQuantity(Principal principal, @PathVariable int id, @RequestBody ShoppingCartItem item) {
        if (item.getQuantity() < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        int userId = getUserId(principal);
        return shoppingCartService.updateQuantity(userId, id, item.getQuantity());
    }

    @DeleteMapping("")
    public ShoppingCart clearCart(Principal principal) {
        int userId = getUserId(principal);
        return shoppingCartService.clearCart(userId);
    }

    private int getUserId(Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        return user.getId();
    }
}
