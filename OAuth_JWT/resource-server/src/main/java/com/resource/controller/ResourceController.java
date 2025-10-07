package com.resource.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResourceController {

    @GetMapping("/api/public/hello")
    public String publicHello(){ return "hello public"; }

    @GetMapping("/api/user/hello")
    public String userHello(){ return "hello user"; }

    @GetMapping("/api/admin/hello")
    public String adminHello(){ return "hello admin"; }
}

