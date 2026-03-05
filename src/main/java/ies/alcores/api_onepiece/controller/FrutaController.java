package ies.alcores.api_onepiece.controller;

import ies.alcores.api_onepiece.model.Fruta;
import ies.alcores.api_onepiece.service.FrutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fruta")
public class FrutaController {

    @Autowired
    private FrutaService frutaService;

    // LISTAR TODAS (Nueva)
    @GetMapping("/listar")
    public List<Fruta> listar() {
        return frutaService.listarTodas();
    }

    // 1. SELECT Rango 1-5
    @GetMapping("/rango")
    public List<Fruta> querySelect1() { return frutaService.getRango(); }

    // 2. SELECT por Tipo
    @GetMapping("/tipo/{t}")
    public List<Fruta> querySelect2(@PathVariable String t) { return frutaService.getPorTipo(t); }

    // 3. SELECT por Color
    @GetMapping("/color/{c}")
    public List<Fruta> querySelect3(@PathVariable String c) { return frutaService.getPorColor(c); }

    // 4. INSERT INTO nativo
    @PostMapping("/nuevo")
    public ResponseEntity<String> queryInsert(@RequestBody Fruta fruta) {
        frutaService.insertar(fruta);
        return ResponseEntity.status(201).body("Fruta insertada mediante SQL nativo");
    }

    // 5. DELETE nativo
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> queryDelete(@PathVariable Long id) {
        frutaService.borrar(id);
        return ResponseEntity.ok("Fruta eliminada mediante SQL nativo");
    }
}