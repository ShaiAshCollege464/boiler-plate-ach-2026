package com.college.controllers;


import com.college.entities.Product;
import com.college.utils.DbUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class GeneralController {

    @Autowired
    private DbUtils dbUtils;

    private List<Product> products = new ArrayList<>();

}
