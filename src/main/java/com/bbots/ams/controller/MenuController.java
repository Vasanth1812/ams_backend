package com.bbots.ams.controller;

import com.bbots.ams.model.Menu001;
import com.bbots.ams.model.Menu002;
import com.bbots.ams.model.Menu003;
import com.bbots.ams.model.Menu004;
import com.bbots.ams.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuService service;

    // --- Programs (MENU001) ---
    @GetMapping("/programs")
    public List<Menu001> getPrograms() {
        return service.getAllPrograms();
    }

    @PostMapping("/programs")
    public void createProgram(@RequestBody Menu001 m) {
        service.createProgram(m);
    }

    // --- Hierarchical Menu Fetch ---
    @GetMapping("/parent/{roleCd}")
    public List<Menu002> getParents(@PathVariable Integer roleCd) {
        return service.getParentMenus(roleCd);
    }

    @GetMapping("/sub/{roleCd}/{menuCode}")
    public List<Menu003> getSubs(@PathVariable Integer roleCd, @PathVariable Integer menuCode) {
        return service.getSubMenus(roleCd, menuCode);
    }

    @GetMapping("/links/{roleCd}/{menuCode}/{subCode}")
    public List<Menu004> getLinks(@PathVariable Integer roleCd, @PathVariable Integer menuCode, @PathVariable Integer subCode) {
        return service.getMenuLinks(roleCd, menuCode, subCode);
    }

    // --- Creation Endpoints ---
    @PostMapping("/parent")
    public void addParent(@RequestBody Menu002 m) {
        service.createParentMenu(m);
    }

    @PostMapping("/sub")
    public void addSub(@RequestBody Menu003 m) {
        service.createSubMenu(m);
    }

    @PostMapping("/link")
    public void addLink(@RequestBody Menu004 m) {
        service.createMenuLink(m);
    }
}
