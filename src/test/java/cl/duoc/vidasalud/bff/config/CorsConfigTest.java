package cl.duoc.vidasalud.bff.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

class CorsConfigTest {

    @Test
    void usaLosOrigenesConfiguradosSinEspaciosNiVacios() {
        CorsConfig config = new CorsConfig(
                List.of(" https://front.example.com ", "", "http://localhost:4200"));

        CorsConfiguration cors = ((UrlBasedCorsConfigurationSource) config.corsConfigurationSource())
                .getCorsConfiguration(new MockHttpServletRequest("GET", "/api/bff/appointments"));

        assertThat(cors).isNotNull();
        assertThat(cors.getAllowedOrigins())
                .containsExactly("https://front.example.com", "http://localhost:4200");
        assertThat(cors.checkOrigin("https://front.example.com")).isEqualTo("https://front.example.com");
        assertThat(cors.checkOrigin("https://otro.example.com")).isNull();
    }
}
