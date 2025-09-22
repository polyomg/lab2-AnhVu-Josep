package poly.edu.Java5_Lab2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import poly.edu.Java5_Lab2.model.Product;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    private List<Product> productList = new ArrayList<>();

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("products", productList);
        return "productForm";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product, Model model) {
        productList.add(product);
        model.addAttribute("product", new Product());
        model.addAttribute("products", productList);
        return "productForm";
    }

}
