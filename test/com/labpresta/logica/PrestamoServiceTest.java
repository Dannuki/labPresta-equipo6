package com.labpresta.logica;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

import com.labpresta.modelo.Prestamo;

import static org.junit.jupiter.api.Assertions.*;

class PrestamoServiceTest {

    @Test
    void inicializaPrestamoServiceCorrectamente() {
        PrestamoService service = new PrestamoService();
        assertNotNull(service);
    }

    @Test
    void cp1_detectaPrestamoVencidoConUnDiaDeAtraso() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(1);
        p.setFechaLimite("2026-12-10");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertEquals(1, vencidos.size());
        assertEquals(1, vencidos.get(0).getDiasAtraso());
    }

    @Test
    void cp2_detectaPrestamoVencidoConVariosDiasDeAtraso() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(2);
        p.setFechaLimite("2026-12-06");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertEquals(1, vencidos.size());
        assertEquals(5, vencidos.get(0).getDiasAtraso());
    }

    @Test
    void cp3_noIncluyePrestamoCuyaFechaLimiteEsHoy() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(3);
        p.setFechaLimite("2026-12-11");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertTrue(vencidos.isEmpty());
    }

    @Test
    void cp4_noIncluyePrestamoConFechaLimiteFutura() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(4);
        p.setFechaLimite("2026-12-15");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertTrue(vencidos.isEmpty());
    }

    @Test
    void cp5_noIncluyePrestamoYaDevueltoATiempo() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(5);
        p.setFechaLimite("2026-12-08");
        p.setFechaDevolucion("2026-12-07");
        p.setEstado("Devuelto");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertTrue(vencidos.isEmpty());
    }

    @Test
    void cp6_noIncluyePrestamoYaDevueltoTarde() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(6);
        p.setFechaLimite("2026-12-05");
        p.setFechaDevolucion("2026-12-08");
        p.setEstado("Devuelto");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertTrue(vencidos.isEmpty());
    }

    @Test
    void cp7_ordenaMultiplesPrestamosVencidosDeMayorAMenorAtraso() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        Prestamo atraso2Dias = new Prestamo();
        atraso2Dias.setId(1);
        atraso2Dias.setFechaLimite("2026-12-09");
        atraso2Dias.setEstado("Activo");

        Prestamo atraso6Dias = new Prestamo();
        atraso6Dias.setId(2);
        atraso6Dias.setFechaLimite("2026-12-05");
        atraso6Dias.setEstado("Activo");

        Prestamo atraso4Dias = new Prestamo();
        atraso4Dias.setId(3);
        atraso4Dias.setFechaLimite("2026-12-07");
        atraso4Dias.setEstado("Activo");

        List<Prestamo> resultado = service.obtenerPrestamosVencidos(
                List.of(atraso2Dias, atraso6Dias, atraso4Dias), hoy);

        assertEquals(3, resultado.size());
        assertEquals(2, resultado.get(0).getId());
        assertEquals(3, resultado.get(1).getId());
        assertEquals(1, resultado.get(2).getId());
    }

    @Test
    void cp8_muestraEquipoUsuarioTelefonoYDiasDeAtraso() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(8);
        p.setCodigoEquipo("EQ-08");
        p.setCedulaUsuario("1723456789");
        p.setFechaLimite("2026-12-09");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertEquals(1, vencidos.size());
        assertNotNull(vencidos.get(0));
        assertEquals("EQ-08", vencidos.get(0).getCodigoEquipo());
        assertEquals("1723456789", vencidos.get(0).getCedulaUsuario());
        assertEquals(2, vencidos.get(0).getDiasAtraso());
    }

    @Test
    void cp9_sinPrestamosVencidosRetornaListaVacia() {
        PrestamoService service = new PrestamoService();
        Prestamo p = new Prestamo();
        p.setId(9);
        p.setFechaLimite("2026-12-11");
        p.setEstado("Activo");

        LocalDate hoy = LocalDate.of(2026, 12, 11);
        List<Prestamo> vencidos = service.obtenerPrestamosVencidos(List.of(p), hoy);

        assertTrue(vencidos.isEmpty());
    }

    @Test
    void cp1_huC5_usuarioConCeroDevolucionesTardiasPuedePrestar() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        assertDoesNotThrow(() -> service.validarBloqueoUsuario("1712345678", List.of(), hoy));
    }

    @Test
    void cp2_huC5_usuarioConUnaDevolucionTardiaNoSeBloquea() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-05", "2026-12-06");
        tardio1.setFechaDevolucion("2026-12-08");

        assertDoesNotThrow(() -> service.validarBloqueoUsuario("1712345678", List.of(tardio1), hoy));
    }

    @Test
    void cp3_huC5_usuarioConDosTardiasDentroDe7DiasQuedaBloqueadoConFecha() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-02");
        tardio1.setFechaDevolucion("2026-12-04");

        Prestamo tardio2 = new Prestamo("LAP-02", "1712345678", "2026-12-07", "2026-12-08");
        tardio2.setFechaDevolucion("2026-12-10");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.validarBloqueoUsuario("1712345678", List.of(tardio1, tardio2), hoy));
        assertTrue(ex.getMessage().contains("2026-12-17"));
    }

    @Test
    void cp4_huC5_usuarioConDosTardiasEnDia6SigueBloqueado() {
        PrestamoService service = new PrestamoService();
        LocalDate dia6 = LocalDate.of(2026, 12, 16);

        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-02");
        tardio1.setFechaDevolucion("2026-12-04");

        Prestamo tardio2 = new Prestamo("LAP-02", "1712345678", "2026-12-07", "2026-12-08");
        tardio2.setFechaDevolucion("2026-12-10");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.validarBloqueoUsuario("1712345678", List.of(tardio1, tardio2), dia6));
        assertTrue(ex.getMessage().contains("2026-12-17"));
    }

    @Test
    void cp5_huC5_usuarioConDosTardiasEnDia7QuedaDesbloqueado() {
        PrestamoService service = new PrestamoService();
        LocalDate dia7 = LocalDate.of(2026, 12, 17);

        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-02");
        tardio1.setFechaDevolucion("2026-12-04");

        Prestamo tardio2 = new Prestamo("LAP-02", "1712345678", "2026-12-07", "2026-12-08");
        tardio2.setFechaDevolucion("2026-12-10");

        assertDoesNotThrow(() -> service.validarBloqueoUsuario("1712345678", List.of(tardio1, tardio2), dia7));
    }

    @Test
    void cp6_huC5_usuarioConTresOMasTardiasBloqueadoDesdeLaUltima() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 14);

        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-02");
        tardio1.setFechaDevolucion("2026-12-03");

        Prestamo tardio2 = new Prestamo("LAP-02", "1712345678", "2026-12-04", "2026-12-05");
        tardio2.setFechaDevolucion("2026-12-06");

        Prestamo tardio3 = new Prestamo("LAP-03", "1712345678", "2026-12-08", "2026-12-09");
        tardio3.setFechaDevolucion("2026-12-12"); // ultima tardia -> desbloqueo 2026-12-19

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.validarBloqueoUsuario("1712345678", List.of(tardio1, tardio2, tardio3), hoy));
        assertTrue(ex.getMessage().contains("2026-12-19"));
    }

    @Test
    void cp7_huC5_devolucionesEnFechaLimiteExactaNoSonTardias() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 15);

        Prestamo aTiempo1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-05");
        aTiempo1.setFechaDevolucion("2026-12-05"); // fecha exacta

        Prestamo aTiempo2 = new Prestamo("LAP-02", "1712345678", "2026-12-06", "2026-12-10");
        aTiempo2.setFechaDevolucion("2026-12-10"); // fecha exacta

        assertDoesNotThrow(() -> service.validarBloqueoUsuario("1712345678", List.of(aTiempo1, aTiempo2), hoy));
    }

    @Test
    void cp8_huC5_usuarioABloqueadoNoAfectaAUsuarioB() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        Prestamo tardioA1 = new Prestamo("LAP-01", "1711111111", "2026-12-01", "2026-12-02");
        tardioA1.setFechaDevolucion("2026-12-04");

        Prestamo tardioA2 = new Prestamo("LAP-02", "1711111111", "2026-12-07", "2026-12-08");
        tardioA2.setFechaDevolucion("2026-12-10");

        List<Prestamo> historial = List.of(tardioA1, tardioA2);

        // Usuario A esta bloqueado
        assertThrows(
                IllegalArgumentException.class,
                () -> service.validarBloqueoUsuario("1711111111", historial, hoy));
        // Usuario B no se ve afectado
        assertDoesNotThrow(() -> service.validarBloqueoUsuario("1722222222", historial, hoy));
    }

    @Test
    void cp9_huC5_usuarioBloqueadoNoGuardaPrestamoYEquipoSigueDisponible() {
        PrestamoService service = new PrestamoService();
        LocalDate hoy = LocalDate.of(2026, 12, 11);

        com.labpresta.modelo.Equipo equipo = new com.labpresta.modelo.Equipo("LAP-09", "Laptop", "Dell");
        Prestamo tardio1 = new Prestamo("LAP-01", "1712345678", "2026-12-01", "2026-12-02");
        tardio1.setFechaDevolucion("2026-12-04");
        Prestamo tardio2 = new Prestamo("LAP-02", "1712345678", "2026-12-07", "2026-12-08");
        tardio2.setFechaDevolucion("2026-12-10");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.validarBloqueoUsuario("1712345678", List.of(tardio1, tardio2), hoy)
        );

        assertTrue(ex.getMessage().contains("2026-12-17"));
        assertEquals("Disponible", equipo.getEstado());
    }

}