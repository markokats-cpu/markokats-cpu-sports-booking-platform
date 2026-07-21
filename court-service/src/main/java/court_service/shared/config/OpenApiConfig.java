package court_service.shared.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI courtServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Court Service API")
                        .description(
                                "API REST para administrar canchas deportivas"
                        )
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Marco")
                        )
                );
    }
}