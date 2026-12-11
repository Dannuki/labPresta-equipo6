package com.labpresta.logica;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PrestamoServiceTest {

    @Test
    void inicializaPrestamoServiceCorrectamente() {
        PrestamoService service = new PrestamoService();
        assertNotNull(service);
    }
}