package cl.duoc.app.service;

import cl.duoc.app.clients.IVentasDbFeignClient;
import cl.duoc.app.clients.IWebPayAmbFeignClient;
import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.model.Venta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List; // Importante para las listas

@Service
public class WebPayService {

    @Autowired
    IWebPayAmbFeignClient iWebPayAmbFeignClient;

    @Autowired
    IVentasDbFeignClient iVentasDbFeignClient;

    // --- 1. LÓGICA ORIGINAL (WEBPAY) ---
    public InitTransactionResponse initTransaction(InitTransaction initTransaction){
        InitTransactionResponse initTransactionResponse = iWebPayAmbFeignClient.initTransacion(initTransaction);

        Venta venta = new Venta();
        venta.setBuyOrder(initTransaction.getBuyOrder());
        venta.setSessionId(initTransaction.getSessionId());
        venta.setAmount(initTransaction.getAmount());
        venta.setReturnUrl(initTransaction.getReturnUrl());
        venta.setToken(initTransactionResponse.getToken());
        venta.setUrl(initTransactionResponse.getUrl());

        iVentasDbFeignClient.initTransacion(venta);

        return initTransactionResponse;
    }


    public List<Object> listar() {
        return iVentasDbFeignClient.listarVentasDb();
    }

    public Object buscar(Long id) {
        return iVentasDbFeignClient.buscarVentaDb(id);
    }

    public Object actualizar(Object venta) {
        return iVentasDbFeignClient.actualizarVentaDb(venta);
    }

    public boolean borrar(Long id) {
        return iVentasDbFeignClient.eliminarVentaDb(id);
    }


    public Object guardarRegistro(Object registro) {
        return iVentasDbFeignClient.guardarRegistro(registro);
    }

    public List<Object> listarRegistros() {
        return iVentasDbFeignClient.listarRegistros();
    }

    public Object buscarRegistro(Long id) {
        return iVentasDbFeignClient.buscarRegistro(id);
    }

    public boolean eliminarRegistro(Long id) {
        return iVentasDbFeignClient.eliminarRegistroDb(id);
    }
}