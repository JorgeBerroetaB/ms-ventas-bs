package cl.duoc.app.clients;

import cl.duoc.app.model.Venta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "svc-ventas-db", url = "http://localhost:8383")
public interface IVentasDbFeignClient {

    @PostMapping("/db/venta")
    Venta initTransacion(@RequestBody Venta venta);
    @DeleteMapping("/db/venta/{id}")
    boolean eliminarVentaDb(@PathVariable("id") Long id);

    @org.springframework.web.bind.annotation.GetMapping("/db/venta")
    java.util.List<Object> listarVentasDb();
    @org.springframework.web.bind.annotation.GetMapping("/db/venta/{id}")
    Object buscarVentaDb(@PathVariable("id") Long id);
    @org.springframework.web.bind.annotation.PutMapping("/db/venta")
    Object actualizarVentaDb(@RequestBody Object venta);


    @PostMapping("/db/registro-ventas")
    Object guardarRegistro(@RequestBody Object registro);


    @org.springframework.web.bind.annotation.GetMapping("/db/registro-ventas")
    java.util.List<Object> listarRegistros();

    @org.springframework.web.bind.annotation.GetMapping("/db/registro-ventas/{id}")
    Object buscarRegistro(@PathVariable("id") Long id);

    @DeleteMapping("/db/registro-ventas/{id}")
    boolean eliminarRegistroDb(@PathVariable("id") Long id);
}

