package com.puneet.productServ.services;

import com.puneet.productServ.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.puneet.productServ.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FakeStoreCategoryService implements ICategoryService {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    @Override
    public List<Category> getCategories() {
        //Please add your implementation here
        //return null;
        String url="https://fakestoreapi.com/products/categories";
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<String[]> response = restTemplate.getForEntity(url, String[].class);
       // Convert the String[] to List<String> and then map to List<Category>
       
       return Arrays.stream(response.getBody())
       .map(name -> new Category(name, new Random().nextLong())) // Assign random ID in the constructor of // Category
       .collect(Collectors.toList()); // Collect to a List<Category>
    }
}
