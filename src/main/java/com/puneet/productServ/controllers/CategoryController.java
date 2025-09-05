package com.puneet.productServ.controllers;

import com.puneet.productServ.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.puneet.productServ.models.Category;

@RestController
@RequestMapping("/products/categories")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    //Please add your API here.

    @GetMapping
    public List<Category> getAllCategories(){
        List<Category> categories = categoryService.getCategories();
        return categories;
    }

}
