package com.ebac.modulo44.feign.telefono;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class FeignServiceTelefono {

    public final FeignApiClientTelefono feignApiClient;
    public final String apiUrl;

    @Autowired
    public FeignServiceTelefono(FeignApiClientTelefono FeignApiClientTelefono, String apiUrl) {
        this.feignApiClient  = FeignApiClientTelefono;
        this.apiUrl = apiUrl;
    }

    public ResponseWrapper<List<Telefono>> getTelefono() {
        log.info("Obteniendo telefonos desde la api {}", apiUrl);
        return feignApiClient.getTelefonos();
    }

    public ResponseWrapper<Telefono> getTelefonoById(int id) {
        log.info("Obteniendo telefono con id {}", id);

        if (id <= 0) {
            log.error("El id {} no es valido", id);
            return null;
        }

        ResponseWrapper<Telefono> response = feignApiClient.getTelefonoById(id);

        if (response.getResponseEntity() == null || response.getResponseEntity().getBody() == null) {
            log.error("El body del usuario viene vacio");
        }
        return feignApiClient.getTelefonoById(id);
    }

    public ResponseWrapper<Telefono> createTelefono(Telefono telefono) {
        if (telefono.getNumero() == null || telefono.getNumero().isBlank()) {
            log.error("El numero de telefono del usuario esta vacio");
            return null;
        }

        log.info("Creando telefono {}", telefono);
        return feignApiClient.createTelefono(telefono);
    }

    public ResponseWrapper<Telefono> updateTelefono(int id, Telefono telefono) {
        log.info("Actualizando telefono con id: {}", id);
        return feignApiClient.updateTelefono(telefono, id);
    }

    public void deleteTelefono(int id) {
        log.info("Eliminando telefono con id {}", id);
        feignApiClient.deleteTelefono(id);
    }
}
