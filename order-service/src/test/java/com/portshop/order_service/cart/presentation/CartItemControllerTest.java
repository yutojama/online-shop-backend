package com.portshop.order_service.cart.presentation;

import com.portshop.order_service.cart.application.port.in.AddCartItemUseCase;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import com.portshop.order_service.cart.presentation.controller.CartItemController;
import com.portshop.order_service.cart.presentation.dto.request.AddCartItemRequestDTO;
import com.portshop.order_service.cart.presentation.mapper.CartPresentationMapper;
import com.portshop.order_service.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.security.oauth2.server.resource.autoconfigure.OAuth2ResourceServerAutoConfiguration;
import org.springframework.boot.security.oauth2.server.resource.autoconfigure.web.OAuth2ResourceServerWebSecurityAutoConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = CartItemController.class,
        excludeAutoConfiguration = {
                OAuth2ResourceServerAutoConfiguration.class,
                OAuth2ResourceServerWebSecurityAutoConfiguration.class
        },
        excludeFilters = @ComponentScan.Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = SecurityConfig.class
        )
)
@ActiveProfiles("test")
@AutoConfigureMockMvc(addFilters = false)
@Import(CartPresentationMapper.class)
public class CartItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AddCartItemUseCase addCartItemUseCase;

    @Test
    void shouldAddItemToCart() throws Exception {

        // Arrange
        UUID itemId = UUID.randomUUID();
        UUID cartId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();

        Integer quantity = 2;

        AddCartItemRequestDTO request = new AddCartItemRequestDTO(itemId, quantity);

        CartItem cartItem = CartItem.builder()
                .id(UUID.randomUUID())
                .itemId(itemId)
                .productId(UUID.randomUUID())
                .productName("T-Shirt")
                .quantity(2)
                .availableQuantity(10)
                .unitPrice(new BigDecimal("25.00"))
                .build();

        Cart cart = Cart.builder()
                .id(cartId)
                .userId(userId)
                .cartItems(new ArrayList<>(List.of(cartItem)))
                .build();

        when(addCartItemUseCase.addCartItem(itemId, quantity))
                .thenReturn(cart);

        // Act and Assert
        mockMvc.perform(post("/test/v1/carts/me/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(cartId.toString()))
                .andExpect(jsonPath("$.userId").value(userId.toString()))
                .andExpect(jsonPath("$.cartItems.length()").value(1))
                .andExpect(jsonPath("$.cartItems[0].itemId").value(itemId.toString()))
                .andExpect(jsonPath("$.cartItems[0].quantity").value(quantity));

        verify(addCartItemUseCase, times(1)).addCartItem(itemId, quantity);

    }

}
