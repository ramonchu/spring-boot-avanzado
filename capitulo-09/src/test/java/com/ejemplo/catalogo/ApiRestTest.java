// Añadido: prueba de los apartados 9.1 a 9.8 y 9.10.
package com.ejemplo.catalogo;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiRestTest {

    static final MediaType V2 = MediaType.parseMediaType("application/vnd.empresa.v2+json");

    @Autowired
    MockMvc mvc;

    @Test
    void crear_leer_y_eliminar() throws Exception {
        var uri = mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nombre\":\"Silla\",\"precio\":199.99}"))
            .andExpect(status().isCreated())
            .andReturn().getResponse().getHeader("Location");
        mvc.perform(get(uri)).andExpect(jsonPath("$.nombre").value("Silla"));
        mvc.perform(delete(uri)).andExpect(status().isNoContent());
        mvc.perform(get(uri)).andExpect(status().isNotFound())
            .andExpect(jsonPath("$.title").value("No encontrado"))
            .andExpect(jsonPath("$.codigo").value("R-001"));
    }

    @Test
    void validacion() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nombre\":\"\",\"precio\":-1}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errores.length()").value(2));
    }

    @Test
    void etags() throws Exception {
        mvc.perform(get("/api/etag/productos/1")).andExpect(header().string("ETag", "\"v0\""));
        mvc.perform(get("/api/etag/productos/1").header("If-None-Match", "\"v0\""))
            .andExpect(status().isNotModified());
        var etag = mvc.perform(get("/api/productos/1")).andReturn().getResponse()
            .getHeader("ETag");
        mvc.perform(get("/api/productos/1").header("If-None-Match", etag))
            .andExpect(status().isNotModified());
    }

    @Test
    void paginacion_y_orden() throws Exception {
        mvc.perform(get("/api/listado/productos?size=500"))
            .andExpect(jsonPath("$.size").value(100));
        mvc.perform(get("/api/productos?sort=precio,desc&sort=nombre"))
            .andExpect(jsonPath("$.size").value(20))
            .andExpect(jsonPath("$.first").value(true));
        mvc.perform(get("/api/productos?sort=version")).andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.detail").value("Campo no ordenable: version"));
    }

    @Test
    void versiones() throws Exception {
        mvc.perform(get("/api/productos/1")).andExpect(jsonPath("$.moneda").doesNotExist());
        mvc.perform(get("/api/productos/1").accept(V2))
            .andExpect(content().contentType(V2))
            .andExpect(jsonPath("$.moneda").value("EUR"));
        mvc.perform(get("/api/v1/productos/1"))
            .andExpect(header().string("Deprecation", "@1798761600"))
            .andExpect(header().exists("Sunset"));
    }

    @Test
    void hateoas() throws Exception {
        mvc.perform(get("/api/hateoas/productos/1")).andExpect(
            jsonPath("$._links.self.href").value("http://localhost/api/hateoas/productos/1"));
        mvc.perform(get("/api/hateoas/productos")).andExpect(jsonPath(
            "$._embedded.productoDtoList[0]._links.self.href").exists());
    }

    @Test
    void openapi() throws Exception {
        mvc.perform(get("/v3/api-docs"))
            .andExpect(jsonPath("$.info.title").value("API de Productos"))
            .andExpect(jsonPath("$.paths['/api/documentado/productos/{id}'].get.summary")
                .value("Obtener producto"))
            .andExpect(jsonPath("$..properties.nombre.example").value(
                hasItem("Silla ergonómica")));
    }

    @Test
    void a_la_peticion_101_responde_429() throws Exception {
        for (int i = 0; i < 100; i++) {
            mvc.perform(get("/api/productos/1").remoteAddress("10.0.0.9"))
                .andExpect(status().isOk());
        }
        mvc.perform(get("/api/productos/1").remoteAddress("10.0.0.9"))
            .andExpect(status().isTooManyRequests())
            .andExpect(header().string("Retry-After", "60"));
    }
}
