package org.example;

import edu.eam.ingesoft.fundamentos.transporte.logica.TarifaTransporte;

import java.text.DecimalFormat;

/**
 * Clase principal para ejecutar el sistema de tarifas desde la consola
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SISTEMA DE TARIFAS DE TRANSPORTE    ");
        System.out.println("         RÁPIDO DEL NORTE              ");
        System.out.println("========================================\n");

        DecimalFormat formatter = new DecimalFormat("###,###");

        // Situación 1: Viaje de 350 km en bus de lujo
        System.out.println("SITUACIÓN 1: Viaje de 350 km en bus de lujo");
        System.out.println("--------------------------------------------");
        TarifaTransporte tarifa1 = new TarifaTransporte(
                "Juan Pérez", 350, "lujo", 15, "regular");

        imprimirResultados(tarifa1, formatter);

        // Situación 2: Viaje de 80 km con pasajero estudiante
        System.out.println("\nSITUACIÓN 2: Viaje de 80 km con pasajero estudiante");
        System.out.println("-----------------------------------------------------");
        TarifaTransporte tarifa2 = new TarifaTransporte(
                "María González", 80, "normal", 10, "estudiante");

        imprimirResultados(tarifa2, formatter);

        // Situación 3: Viaje de 200 km con equipaje de 25 kg
        System.out.println("\nSITUACIÓN 3: Viaje de 200 km con equipaje de 25 kg");
        System.out.println("----------------------------------------------------");
        TarifaTransporte tarifa3 = new TarifaTransporte(
                "Carlos Rodríguez", 200, "normal", 25, "regular");

        imprimirResultados(tarifa3, formatter);

        // Situación 4: Viaje de 450 km en minivan
        System.out.println("\nSITUACIÓN 4: Viaje de 450 km en minivan");
        System.out.println("-----------------------------------------");
        TarifaTransporte tarifa4 = new TarifaTransporte(
                "Ana Martínez", 450, "minivan", 18, "regular");

        imprimirResultados(tarifa4, formatter);

        // Situación 5: Viaje de 50 km con pasajero tercera edad
        System.out.println("\nSITUACIÓN 5: Viaje de 50 km con pasajero tercera edad");
        System.out.println("-------------------------------------------------------");
        TarifaTransporte tarifa5 = new TarifaTransporte(
                "Pedro López", 50, "normal", 5, "tercera_edad");

        imprimirResultados(tarifa5, formatter);

        // Generar una factura de ejemplo
        System.out.println("\n========================================");
        System.out.println("         FACTURA DE EJEMPLO             ");
        System.out.println("========================================\n");
        System.out.println(tarifa1.generarFactura());

        System.out.println("\n========================================");
        System.out.println("    FIN DE LA DEMOSTRACIÓN             ");
        System.out.println("========================================");
    }

    /**
     * Imprime los resultados del cálculo de tarifa
     * @param tarifa Instancia de TarifaTransporte
     * @param formatter Formateador de números
     */
    private static void imprimirResultados(TarifaTransporte tarifa, DecimalFormat formatter) {
        System.out.println("Pasajero: " + tarifa.getNombrePasajero());
        System.out.println("Distancia: " + tarifa.getDistancia() + " km");
        System.out.println("Tipo de bus: " + tarifa.getTipoBus());
        System.out.println("Peso del equipaje: " + tarifa.getPesoEquipaje() + " kg");
        System.out.println("Tipo de cliente: " + tarifa.getTipoCliente());
        System.out.println("Clasificación de ruta: " + tarifa.clasificarRuta());

        double precioBase = tarifa.calcularPrecioBase();
        double ajuste = tarifa.calcularAjuste();
        double valorFinal = tarifa.calcularValorFinal();

        System.out.println("Precio base: $" + formatter.format(precioBase));

        if (ajuste > 0) {
            System.out.println("Ajuste: +$" + formatter.format(ajuste) + " (incremento)");
        } else if (ajuste < 0) {
            System.out.println("Ajuste: -$" + formatter.format(Math.abs(ajuste)) + " (descuento)");
        } else {
            System.out.println("Ajuste: Sin ajustes");
        }

        System.out.println("VALOR FINAL: $" + formatter.format(valorFinal));
        System.out.println("--------------------------------------------");
    }
}