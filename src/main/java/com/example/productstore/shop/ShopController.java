package com.example.productstore.shop;

import com.example.productstore.Product;
import com.example.productstore.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/shop")
public class ShopController {

    private final ProductService productService;
    private final CartCookieService cartCookieService;

    public ShopController(ProductService productService, CartCookieService cartCookieService) {
        this.productService = productService;
        this.cartCookieService = cartCookieService;
    }

    @GetMapping("/products")
    public String products(Model model, HttpServletRequest request) {
        model.addAttribute("products", productService.getAllProducts());

        int cartQty = cartCookieService.readCart(request)
                .values().stream().mapToInt(i -> i).sum();
        model.addAttribute("cartQty", cartQty);

        return "shop/products";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam("productId") int productId,
                            @RequestParam(name = "qty", defaultValue = "1") int qty,
                            HttpServletRequest request,
                            HttpServletResponse response) {

        Map<Integer, Integer> cart = cartCookieService.readCart(request);
        int current = cart.getOrDefault(productId, 0);
        int newQty = current + Math.max(qty, 1);

        cartCookieService.setItem(response, productId, newQty);
        return "redirect:/shop/products";
    }

    @GetMapping("/cart")
    public String cart(Model model, HttpServletRequest request) {

        Map<Integer, Integer> cart = cartCookieService.readCart(request);

        List<CartItemView> items = new ArrayList<>();
        double total = 0.0;

        for (var entry : cart.entrySet()) {
            int productId = entry.getKey();
            int qty = entry.getValue();

            Product p = productService.getProductById(productId);
            if (p == null) continue;

            double line = p.getPrice() * qty;
            total += line;

            items.add(new CartItemView(
                    productId,
                    p.getName(),
                    p.getPrice(),
                    qty,
                    line
            ));
        }

        model.addAttribute("items", items);
        model.addAttribute("total", total);

        return "shop/cart";
    }

    @PostMapping("/cart/inc")
    public String inc(@RequestParam("productId") int productId,
                      HttpServletRequest request,
                      HttpServletResponse response) {
        Map<Integer, Integer> cart = cartCookieService.readCart(request);
        int newQty = cart.getOrDefault(productId, 0) + 1;
        cartCookieService.setItem(response, productId, newQty);
        return "redirect:/shop/cart";
    }

    @PostMapping("/cart/dec")
    public String dec(@RequestParam("productId") int productId,
                      HttpServletRequest request,
                      HttpServletResponse response) {
        Map<Integer, Integer> cart = cartCookieService.readCart(request);
        int newQty = cart.getOrDefault(productId, 0) - 1;
        if (newQty <= 0) cartCookieService.removeItem(response, productId);
        else cartCookieService.setItem(response, productId, newQty);
        return "redirect:/shop/cart";
    }

    @PostMapping("/cart/remove")
    public String remove(@RequestParam("productId") int productId,
                         HttpServletResponse response) {
        cartCookieService.removeItem(response, productId);
        return "redirect:/shop/cart";
    }
}
