package es.uah.acuario.escoparatodos.config.openApi;

import java.util.List;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Value("${es.uah.openapi.dev-url}")
    private String devUrl;

    @Value("${es.uah.openapi.prod-url}")
    private String prodUrl;

    @Bean
    public OpenAPI myOpenAPI() {
        Server devServer = new Server();
        devServer.setUrl(devUrl);
        devServer.setDescription("Url Servidor en entorno de Desarrollo");

        Server prodServer = new Server();
        prodServer.setUrl(prodUrl);
        prodServer.setDescription("Url Servidor en entorno de Producción");

        Contact contact = new Contact();
        contact.setEmail("escoparatodos@gmail.com");
        contact.setName("ESCO Para Todos");

        License gpl = new License().name("GPL License").url("https://choosealicense.com/licenses/gpl-3.0/");

        Info info = new Info()
                .title("ESCO Para Todos")
                .version("1.0")
                .contact(contact)
                .description("Esta API expone un servicio REST para la aplicación de ESCO Para Todos.")
                .license(gpl);

        return new OpenAPI().info(info).servers(List.of(devServer, prodServer));

    }
}