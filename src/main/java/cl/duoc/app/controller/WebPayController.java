package cl.duoc.app.controller;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.service.WebPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*; // Importa todo para no tener errores

import java.util.List;

@RestController
@CrossOrigin("*")
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @PostMapping("/bs/init-transaction")
    public InitTransactionResponse initTransacion(@RequestBody InitTransaction initTransaction){
        return webPayService.initTransaction(initTransaction);
    }


    @GetMapping("/bs/venta")
    public List<Object> listar() {
        return webPayService.listar();
    }

    @GetMapping("/bs/venta/{id}")
    public Object buscar(@PathVariable Long id) {
        return webPayService.buscar(id);
    }

    @PutMapping("/bs/venta")
    public Object actualizar(@RequestBody Object venta) {
        return webPayService.actualizar(venta);
    }

    @DeleteMapping("/bs/venta/{id}")
    public boolean eliminar(@PathVariable Long id) {
        return webPayService.borrar(id);
    }


    @PostMapping("/bs/registro-ventas")
    public Object guardarRegistro(@RequestBody Object registro) {
        return webPayService.guardarRegistro(registro);
    }

    @GetMapping("/bs/registro-ventas")
    public List<Object> listarRegistros() {
        return webPayService.listarRegistros();
    }

    @GetMapping("/bs/registro-ventas/{id}")
    public Object buscarRegistro(@PathVariable Long id) {
        return webPayService.buscarRegistro(id);
    }

    @DeleteMapping("/bs/registro-ventas/{id}")
    public boolean eliminarRegistro(@PathVariable Long id) {
        return webPayService.eliminarRegistro(id);
    }
}