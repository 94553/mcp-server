package com.team.server;

import org.springframework.web.bind.annotation.*;

@RestController
public class McpController {

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

    @GetMapping("/")
    public String home() {
        return "MCP Server is running!";
    }
}


