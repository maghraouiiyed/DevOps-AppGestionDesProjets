package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mockStatic;

class BackendApplicationMainTest {

    @Test
    void mainDemarreSpring() {
        try (MockedStatic<SpringApplication> spring = mockStatic(SpringApplication.class)) {
            BackendApplication.main(new String[]{});
            spring.verify(() -> SpringApplication.run(eq(BackendApplication.class), any(String[].class)));
        }
    }
}
