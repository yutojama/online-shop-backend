package com.portshop.order_service.cart.infrastructure.security.adapter;

import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.infrastructure.security.exception.UnauthenticatedUserException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Adapter responsible for retrieving the currently authenticated user's ID
 * from the Spring Security context.
 *
 * <p>Uses the authenticated principal's name (Keycloak subject) and
 * converts it into a UUID.</p>
 */
@Component
public class CurrentUserAdapter implements CurrentUserPort {

    /**
     * Retrieves the UUID of the currently authenticated user.
     *
     * @return the authenticated user's UUID
     * @throws UnauthenticatedUserException if no authenticated user is available
     */
    @Override
    public UUID getCurrentUserId() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthenticatedUserException();
        }

        return UUID.fromString(authentication.getName());
    }
}
