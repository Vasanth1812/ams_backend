package com.bbots.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bbots.model.Auth101Config;
import com.bbots.model.AuthRecord;
import com.bbots.service.AuthService;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService service;

    @GetMapping("/configs")
    public List<Auth101Config> getConfigs() {
        return service.getAllConfigs();
    }

    @PostMapping("/configs")
    public Auth101Config updateConfig(@RequestBody Auth101Config cfg) {
        return service.updateConfig(cfg);
    }

    @GetMapping("/queue")
    public List<AuthRecord> getQueue() {
        return service.getAuthQueue();
    }

    @PostMapping("/approve/{authSl}")
    public void approve(@PathVariable Long authSl, @RequestParam int level, @RequestParam String userId) {
        service.approve(authSl, level, userId);
    }

    @PostMapping("/reject/{authSl}")
    public void reject(@PathVariable Long authSl, @RequestParam int level, @RequestParam String userId) {
        service.reject(authSl, level, userId);
    }
}
