package com.ebac.modulo44.feign.telefono;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import com.ebac.modulo44.dto.Usuario;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@Slf4j
class FeignServiceTelefonoTest {

    public static FeignServiceTelefono feignService;

    @BeforeAll
    static void setUp() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.ebac.modulo44.feign.telefono");
        context.refresh();

        FeignApiClientTelefono feignApiClientTelefono = (FeignApiClientTelefono) context.getBean("feignApiClientTelefono");
        String apiUrl = (String) context.getBean("apiUrl");

        feignService = new FeignServiceTelefono(feignApiClientTelefono, apiUrl);
    }

    @Test
    public void testGetTelefono() {
        feignService.getTelefono().getResponseEntity().getBody().forEach(System.out::println);
    }

    @Test
    public void testGetTelefonoById() {
        Telefono telefono = feignService.getTelefonoById(8).getResponseEntity().getBody();
        log.info("Usuario: {}", telefono);
    }

    @Test
    public void testCreateTelefono() {
        Telefono telefono = Telefono.builder()
                .tipoTelefono("casa")
                .lada(52)
                .numero("1234567")
                .usuario(Usuario.builder()
                        .idUsuario(2)
                        .build())
                .build();


        ResponseWrapper<Telefono> responseWrapper = feignService.createTelefono(telefono);
        log.info("Telefono creado: {}", responseWrapper.getResponseEntity().getBody());
    }

    @Test
    public void testUpdateTelefono() {
        Telefono telefono = Telefono.builder()
                .tipoTelefono("celular")
                .lada(52)
                .numero("7654321")
                .build();
        Telefono telefonoActualizado = feignService.updateTelefono(8, telefono).getResponseEntity().getBody();
        log.info("Telefono actualizado: {}", telefonoActualizado);
    }

    @Test
    public void testDeleteTelefono() {
        int id = 7;
        feignService.deleteTelefono(id);
        log.info("Telfono con id {} fue eliminado", id);
    }

}