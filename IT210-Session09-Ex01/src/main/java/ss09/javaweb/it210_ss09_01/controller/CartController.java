package ss09.javaweb.it210_ss09_01.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {
    @GetMapping("/add-to-cart")
    public String addToCart(HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add("Product A");

        session.setAttribute("cart", cart);

        return "redirect:/checkout";
    }
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        model.addAttribute("cart", cart);

        return "checkout";
    }
}
