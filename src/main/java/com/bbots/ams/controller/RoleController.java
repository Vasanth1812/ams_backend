package com.bbots.ams.controller;

import com.bbots.ams.model.Role;
import com.bbots.ams.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "*")
public class RoleController {

    @Autowired
    private RoleService service;

    @GetMapping
    public List<Role> getAllRoles() {
        return service.getAllRoles();
    }

    @GetMapping("/{roleCd}")
    public Role getRole(@PathVariable Integer roleCd) {
        return service.getRoleById(roleCd);
    }

    @PostMapping
    public void createRole(@RequestBody Role role) {
        service.createRole(role);
    }

    @PutMapping
    public void updateRole(@RequestBody Role role) {
        service.updateRole(role);
    }

    @DeleteMapping("/{roleCd}")
    public void deleteRole(@PathVariable Integer roleCd) {
        service.deleteRole(roleCd);
    }
}
