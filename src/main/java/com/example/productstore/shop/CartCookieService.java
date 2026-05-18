package com.example.productstore.shop;

import jakarta.servlet.http.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CartCookieService {

    private static final String PREFIX = "cart_";
    private static final int MAX_AGE = 7 * 24 * 60 * 60;

    public Map<Integer, Integer> readCart(HttpServletRequest request) {
        Map<Integer, Integer> cart = new HashMap<>();
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return cart;

        for (Cookie c : cookies) {
            if (c.getName().startsWith(PREFIX)) {
                try {
                    int id = Integer.parseInt(c.getName().substring(PREFIX.length()));
                    int qty = Integer.parseInt(c.getValue());
                    if (qty > 0) cart.put(id, qty);
                } catch (NumberFormatException ignored) {}
            }
        }
        return cart;
    }

    public void setItem(HttpServletResponse response, int productId, int qty) {
        Cookie cookie = new Cookie(PREFIX + productId, String.valueOf(qty));
        cookie.setPath("/");
        cookie.setMaxAge(MAX_AGE);
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
    }

    public void removeItem(HttpServletResponse response, int productId) {
        Cookie cookie = new Cookie(PREFIX + productId, "");
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }
}
