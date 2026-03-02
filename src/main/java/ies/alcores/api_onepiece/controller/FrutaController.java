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

    // 1. INSERT: Crear una nueva fruta
    @PostMapping
    public ResponseEntity<Fruta> crear(@RequestBody Fruta fruta) {
        return ResponseEntity.status(201).body(frutaService.save(fruta));
    }

    // 2. DELETE: Borrar fruta (los personajes que la tenían pasarán a NULL)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        frutaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 3. CONSULTA 1: Tu query personalizada (IDs entre 1 y 5)
    @GetMapping("/rango")
    public ResponseEntity<List<Fruta>> buscarRango() {
        return ResponseEntity.ok(frutaService.findIdBetween1and5());
    }

    // 4. CONSULTA 2: Buscar por tipo (Ej: /api/fruta/tipo/Logia)
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Fruta>> buscarPorTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(frutaService.findByTipo(tipo));
    }

    // 5. CONSULTA 3: Buscar por nombre que contenga texto (Ej: /api/fruta/nombre?q=Gomu)
    @GetMapping("/nombre")
    public ResponseEntity<List<Fruta>> buscarPorNombre(@RequestParam(name = "q") String nombre) {
        return ResponseEntity.ok(frutaService.findByNombre(nombre));
    }

    @GetMapping("")
    public ResponseEntity<List<Fruta>> findAll(){
        return ResponseEntity.ok(this.frutaService.findAll());
    }
}