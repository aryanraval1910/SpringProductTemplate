package com.example.SpringBootMVC.controller;

import com.example.SpringBootMVC.model.Product;
import com.example.SpringBootMVC.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/getAllProducts")
    public ModelAndView findAllProducts(Model model) {

        log.debug("call: findAllProducts");
        ModelAndView mav = new ModelAndView();
        List<Product> products = productService.getProducts();
        model.addAttribute("products",products);
        mav.addObject(model);
        mav.setViewName("productpage");
        return mav;
    }

    @PostMapping("/addProduct")
    public void addProduct(Product product) {
        System.out.println(product);
    }
}
