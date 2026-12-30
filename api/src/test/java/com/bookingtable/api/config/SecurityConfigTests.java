package com.bookingtable.api.config;

import com.bookingtable.api.controller.customer.CustomerController;
import com.bookingtable.api.service.customer.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
@Import(SecurityConfig.class)
class SecurityConfigTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService customerService;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Test
    void registerIsPublic() throws Exception {
        when(customerService.RegisterCustomer(any())).thenReturn(true);

        mockMvc.perform(post("/api/v1/customer/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":"Ana","lastName":"Silva","email":"ana@example.com","phone":"11999999999"}
                                """))
                .andExpect(status().isCreated());
    }

    @Test
    void otherEndpointsStayLocked() throws Exception {
        mockMvc.perform(get("/api/v1/anything-else")).andExpect(status().isUnauthorized());
    }
}
