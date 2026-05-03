package com.ejemplo.crudapp.controller;

import com.ejemplo.crudapp.model.Producto;
import com.ejemplo.crudapp.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // 🔥 TEST (para verificar que el backend responde)
    @GetMapping("/test")
    public String test() {
        return "FUNCIONA";
    }

    // 📄 LISTAR
    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    // ➕ CREAR
    @PostMapping
    public Producto crear(@RequestBody Producto p) {
        return service.guardar(p);
    }

    // 🔍 BUSCAR
    @GetMapping("/{id}")
    public Producto buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // ✏️ ACTUALIZAR
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto p) {
        p.setId(id);
        return service.guardar(p);
    }

    // ❌ ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}