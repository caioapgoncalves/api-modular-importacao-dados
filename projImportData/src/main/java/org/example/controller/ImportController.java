package org.example.controller;

import org.example.model.ImportUser;
import org.example.model.Usuario;
import org.example.service.ImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/import")
public class ImportController {

    @Autowired
    private ImportService importService;

    @PostMapping
    public Usuario importar(@RequestBody ImportUser dto) {
        return importService.importar(dto);
    }
}
