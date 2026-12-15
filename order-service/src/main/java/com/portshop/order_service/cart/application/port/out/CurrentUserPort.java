package com.portshop.order_service.cart.application.port.out;

import java.util.UUID;

/**
 * Outbound port for retrieving information about the currently authenticated user.
 *
 * <p>Abstracts the application layer from authentication and security infrastructure.</p>
 */
public interface CurrentUserPort {

    /**
     * Retrieves the UUID of the currently authenticated user.
     *
     * @return the authenticated user's UUID
     */
    UUID getCurrentUserId();

}
