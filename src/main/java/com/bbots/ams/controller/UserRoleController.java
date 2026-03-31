package com.bbots.ams.controller;

import com.bbots.ams.model.UserRoleAssign;
import com.bbots.ams.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
@CrossOrigin(origins = "*")
public class UserRoleController {

    @Autowired
    private UserRoleService service;

    @GetMapping
    public List<UserRoleAssign> getAll() {
        return service.getAllAssignments();
    }

    @GetMapping("/{userScd}")
    public List<UserRoleAssign> getByUserId(@PathVariable String userScd) {
        return service.getAssignmentsByUserId(userScd);
    }

    @PostMapping
    public void assign(@RequestBody UserRoleAssign ura) {
        service.assignRole(ura);
    }

    @DeleteMapping("/{userScd}/{roleCd}")
    public void revoke(@PathVariable String userScd, @PathVariable Integer roleCd) {
        service.revokeRole(userScd, roleCd);
    }
}
