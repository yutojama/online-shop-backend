package com.portshop.order_service.cart.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.client.RestClient;

@Configuration
public class ProductClientConfig {

    @Bean
    public RestClient productRestClient(
            @Value("${app.product-service.url}") String productServiceUrl
    ) {
        return RestClient.builder()
                .baseUrl(productServiceUrl)
                .requestInterceptor((request, body, execution) -> {

                    Authentication authentication =
                            SecurityContextHolder.getContext().getAuthentication();

                    if (!(authentication instanceof JwtAuthenticationToken jwtAuth)) {
                        throw new IllegalStateException("No authenticated JWT found");
                    }

                    // Add jwt token on outbound request
                    request.getHeaders().setBearerAuth(
                            jwtAuth.getToken().getTokenValue()
                    );

                    return execution.execute(request, body);
                })
                .build();
    }

}
