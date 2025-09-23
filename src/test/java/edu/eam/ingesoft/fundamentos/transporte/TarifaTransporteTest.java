package edu.eam.ingesoft.fundamentos.transporte;

import edu.eam.ingesoft.fundamentos.transporte.logica.TarifaTransporte;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para TarifaTransporte
 */
public class TarifaTransporteTest {

    private TarifaTransporte tarifa;

    @BeforeEach
    void setUp() {
        // Inicialización antes de cada test
        tarifa = new TarifaTransporte("Juan Pérez", 150, "normal", 15, "regular");
    }

    @Test
    @DisplayName("Test 1: Clasificación de ruta corta (menos de 100 km)")
    void testClasificacionRutaCorta() {
        tarifa.setDistancia(80);
        assertEquals("Ruta corta", tarifa.clasificarRuta(),
                "Una distancia de 80 km debe clasificarse como 'Ruta corta'");
    }

    @Test
    @DisplayName("Test 2: Clasificación de ruta media (100-300 km)")
    void testClasificacionRutaMedia() {
        tarifa.setDistancia(200);
        assertEquals("Ruta media", tarifa.clasificarRuta(),
                "Una distancia de 200 km debe clasificarse como 'Ruta media'");
    }

    @Test
    @DisplayName("Test 3: Clasificación de ruta larga (más de 300 km)")
    void testClasificacionRutaLarga() {
        tarifa.setDistancia(350);
        assertEquals("Ruta larga", tarifa.clasificarRuta(),
                "Una distancia de 350 km debe clasificarse como 'Ruta larga'");
    }

    @Test
    @DisplayName("Test 4: Precio base para ruta corta")
    void testPrecioBaseRutaCorta() {
        tarifa.setDistancia(50);
        assertEquals(15000, tarifa.calcularPrecioBase(), 0.01,
                "El precio base para ruta corta debe ser $15.000");
    }

    @Test
    @DisplayName("Test 5: Precio base para ruta media")
    void testPrecioBaseRutaMedia() {
        tarifa.setDistancia(150);
        assertEquals(30000, tarifa.calcularPrecioBase(), 0.01,
                "El precio base para ruta media debe ser $30.000");
    }

    @Test
    @DisplayName("Test 6: Precio base para ruta larga")
    void testPrecioBaseRutaLarga() {
        tarifa.setDistancia(400);
        assertEquals(50000, tarifa.calcularPrecioBase(), 0.01,
                "El precio base para ruta larga debe ser $50.000");
    }

    @Test
    @DisplayName("Test 7: Ajuste para ruta larga en bus de lujo (+20%)")
    void testAjusteRutaLargaBusLujo() {
        tarifa.setDistancia(350);
        tarifa.setTipoBus("lujo");
        tarifa.setTipoCliente("regular");
        assertEquals(10000, tarifa.calcularAjuste(), 0.01,
                "Bus de lujo en ruta larga debe tener incremento del 20% ($10.000)");
    }

    @Test
    @DisplayName("Test 8: Ajuste para ruta larga en minivan (-15%)")
    void testAjusteRutaLargaMinivan() {
        tarifa.setDistancia(350);
        tarifa.setTipoBus("minivan");
        tarifa.setTipoCliente("regular");
        assertEquals(-7500, tarifa.calcularAjuste(), 0.01,
                "Minivan en ruta larga debe tener descuento del 15% ($7.500)");
    }

    @Test
    @DisplayName("Test 9: Ajuste para ruta corta con estudiante (-10%)")
    void testAjusteRutaCortaEstudiante() {
        tarifa.setDistancia(80);
        tarifa.setTipoBus("normal");
        tarifa.setTipoCliente("estudiante");
        assertEquals(-1500, tarifa.calcularAjuste(), 0.01,
                "Estudiante en ruta corta debe tener descuento del 10% ($1.500)");
    }

    @Test
    @DisplayName("Test 10: Ajuste para ruta corta con tercera edad (-10%)")
    void testAjusteRutaCortaTerceraEdad() {
        tarifa.setDistancia(80);
        tarifa.setTipoBus("normal");
        tarifa.setTipoCliente("tercera_edad");
        assertEquals(-1500, tarifa.calcularAjuste(), 0.01,
                "Tercera edad en ruta corta debe tener descuento del 10% ($1.500)");
    }

    @Test
    @DisplayName("Test 11: Ajuste para ruta media con equipaje pesado (+$5000)")
    void testAjusteRutaMediaEquipajePesado() {
        tarifa.setDistancia(200);
        tarifa.setTipoBus("normal");
        tarifa.setPesoEquipaje(25);
        tarifa.setTipoCliente("regular");
        assertEquals(5000, tarifa.calcularAjuste(), 0.01,
                "Equipaje mayor a 20 kg en ruta media debe tener incremento de $5.000");
    }

    @Test
    @DisplayName("Test 12: Sin ajuste para ruta media con equipaje liviano")
    void testSinAjusteRutaMediaEquipajeLiviano() {
        tarifa.setDistancia(200);
        tarifa.setTipoBus("normal");
        tarifa.setPesoEquipaje(15);
        tarifa.setTipoCliente("regular");
        assertEquals(0, tarifa.calcularAjuste(), 0.01,
                "Equipaje menor o igual a 20 kg en ruta media no debe tener ajuste");
    }

    @Test
    @DisplayName("Test 13: Valor final situación 1 (350 km, bus lujo)")
    void testValorFinalSituacion1() {
        tarifa.setDistancia(350);
        tarifa.setTipoBus("lujo");
        tarifa.setPesoEquipaje(15);
        tarifa.setTipoCliente("regular");
        assertEquals(60000, tarifa.calcularValorFinal(), 0.01,
                "Viaje de 350 km en bus de lujo debe costar $60.000");
    }

    @Test
    @DisplayName("Test 14: Valor final situación 2 (80 km, estudiante)")
    void testValorFinalSituacion2() {
        tarifa.setDistancia(80);
        tarifa.setTipoBus("normal");
        tarifa.setPesoEquipaje(10);
        tarifa.setTipoCliente("estudiante");
        assertEquals(13500, tarifa.calcularValorFinal(), 0.01,
                "Viaje de 80 km para estudiante debe costar $13.500");
    }

    @Test
    @DisplayName("Test 15: Valor final situación 3 (200 km, equipaje 25 kg)")
    void testValorFinalSituacion3() {
        tarifa.setDistancia(200);
        tarifa.setTipoBus("normal");
        tarifa.setPesoEquipaje(25);
        tarifa.setTipoCliente("regular");
        assertEquals(35000, tarifa.calcularValorFinal(), 0.01,
                "Viaje de 200 km con equipaje de 25 kg debe costar $35.000");
    }

    @Test
    @DisplayName("Test 16: Generar factura contiene información correcta")
    void testGenerarFactura() {
        tarifa.setNombrePasajero("María González");
        tarifa.setDistancia(150);
        tarifa.setTipoBus("normal");
        tarifa.setPesoEquipaje(10);
        tarifa.setTipoCliente("regular");

        String factura = tarifa.generarFactura();

        assertNotNull(factura, "La factura no debe ser null");
        assertTrue(factura.contains("FACTURA DE VIAJE"),
                "La factura debe contener el título 'FACTURA DE VIAJE'");
        assertTrue(factura.contains("María González"),
                "La factura debe contener el nombre del pasajero");
        assertTrue(factura.contains("Ruta media"),
                "La factura debe contener la clasificación de ruta");
        assertTrue(factura.contains("150"),
                "La factura debe contener la distancia");
        assertTrue(factura.contains("normal"),
                "La factura debe contener el tipo de bus");
        assertTrue(factura.contains("10"),
                "La factura debe contener el peso del equipaje");
    }

    @Test
    @DisplayName("Test 17: Caso límite - Distancia exacta 100 km")
    void testCasoLimite100km() {
        tarifa.setDistancia(100);
        assertEquals("Ruta media", tarifa.clasificarRuta(),
                "Una distancia de exactamente 100 km debe ser 'Ruta media'");
        assertEquals(30000, tarifa.calcularPrecioBase(), 0.01,
                "El precio base para 100 km debe ser $30.000");
    }

    @Test
    @DisplayName("Test 18: Caso límite - Distancia exacta 300 km")
    void testCasoLimite300km() {
        tarifa.setDistancia(300);
        assertEquals("Ruta media", tarifa.clasificarRuta(),
                "Una distancia de exactamente 300 km debe ser 'Ruta media'");
        assertEquals(30000, tarifa.calcularPrecioBase(), 0.01,
                "El precio base para 300 km debe ser $30.000");
    }

    @Test
    @DisplayName("Test 19: Caso límite - Peso equipaje exacto 20 kg")
    void testCasoLimitePeso20kg() {
        tarifa.setDistancia(200);
        tarifa.setPesoEquipaje(20);
        tarifa.setTipoBus("normal");
        tarifa.setTipoCliente("regular");
        assertEquals(0, tarifa.calcularAjuste(), 0.01,
                "Un peso de exactamente 20 kg no debe tener incremento");
    }

    @Test
    @DisplayName("Test 20: Verificar getters y setters")
    void testGettersSetters() {
        TarifaTransporte nuevaTarifa = new TarifaTransporte(
                "Pedro Martínez", 250, "lujo", 18, "estudiante");

        assertEquals("Pedro Martínez", nuevaTarifa.getNombrePasajero());
        assertEquals(250, nuevaTarifa.getDistancia(), 0.01);
        assertEquals("lujo", nuevaTarifa.getTipoBus());
        assertEquals(18, nuevaTarifa.getPesoEquipaje(), 0.01);
        assertEquals("estudiante", nuevaTarifa.getTipoCliente());

        nuevaTarifa.setNombrePasajero("Ana López");
        nuevaTarifa.setDistancia(100);
        nuevaTarifa.setTipoBus("minivan");
        nuevaTarifa.setPesoEquipaje(30);
        nuevaTarifa.setTipoCliente("tercera_edad");

        assertEquals("Ana López", nuevaTarifa.getNombrePasajero());
        assertEquals(100, nuevaTarifa.getDistancia(), 0.01);
        assertEquals("minivan", nuevaTarifa.getTipoBus());
        assertEquals(30, nuevaTarifa.getPesoEquipaje(), 0.01);
        assertEquals("tercera_edad", nuevaTarifa.getTipoCliente());
    }
}