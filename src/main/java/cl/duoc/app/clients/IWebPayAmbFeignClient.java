package cl.duoc.app.clients;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "svc-webpay-amb", url = "http://localhost:8080")
public interface IWebPayAmbFeignClient {

    @PostMapping("/init-transaction")
    InitTransactionResponse initTransacion(@RequestBody InitTransaction initTransaction);
}
