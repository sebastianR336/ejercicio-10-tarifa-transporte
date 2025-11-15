package edu.eam.ingesoft.fundamentos.transporte.logica;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Clase que representa el sistema de tarifas de transporte intermunicipal
 * para la empresa Rápido del Norte.
 */
public class TarifaTransporte {

    // Atributos privados
    private String nombrePasajero;
    private double distancia; // en kilómetros
    private String tipoBus; // "lujo", "normal", "minivan"
    private double pesoEquipaje; // en kilogramos
    private String tipoCliente; // "regular", "estudiante", "tercera_edad"

    /**
     * Constructor con parámetros
     * @param nombrePasajero Nombre del pasajero
     * @param distancia Distancia del viaje en kilómetros
     * @param tipoBus Tipo de bus (lujo/normal/minivan)
     * @param pesoEquipaje Peso del equipaje en kilogramos
     * @param tipoCliente Tipo de cliente (regular/estudiante/tercera_edad)
     */
    public TarifaTransporte(String nombrePasajero, double distancia, String tipoBus,
                            double pesoEquipaje, String tipoCliente) {
        this.nombrePasajero = nombrePasajero;
        this.distancia = distancia;
        this.tipoBus = tipoBus;
        this.pesoEquipaje = pesoEquipaje;
        this.tipoCliente = tipoCliente;
    }

    /**
     * Calcula el precio base según la distancia del viaje
     * @return Precio base del tiquete
     */
    public double calcularPrecioBase() {
        // TODO: Implementar lógica para calcular precio base
        // Ruta corta (< 100 km): $15.000
        // Ruta media (100-300 km): $30.000
        // Ruta larga (> 300 km): $50.000
        if ( distancia < 100 )
            return 15000;
        else if (distancia >=100 && distancia <= 300 )
            return 30000;
        else
            return 50000;
    }

    /**
     * Clasifica la ruta según la distancia
     * @return Clasificación de la ruta (corta/media/larga)
     */
    public String clasificarRuta() {
        // TODO: Implementar clasificación de ruta
        // Ruta corta: menos de 100 km
        // Ruta media: entre 100 y 300 km
        // Ruta larga: más de 300 km
        if ( distancia < 100 )
            return  "Ruta corta";
        else if (distancia >=100 && distancia <= 300 )
            return "Ruta media";
        else
            return "Ruta larga";

    }

    /**
     * Calcula el ajuste (descuento o incremento) según las reglas de negocio
     * @return Valor del ajuste a aplicar
     */
    public double calcularAjuste() {
        // TODO: Implementar cálculo de ajustes según reglas de negocio
        // Para rutas largas: considerar tipo de bus
        // Para rutas cortas: considerar tipo de cliente
        // Para rutas medias: considerar peso del equipaje
        double precioBase = calcularPrecioBase();

        switch (clasificarRuta()) {
            case "Ruta larga":
                switch (tipoBus) {
                    case "lujo":
                        return precioBase * 0.20;
                    case "minivan":
                        return -(precioBase * 0.15);
                    default:
                        return 0;
                }
            case "Ruta corta":
                if (tipoCliente == "estudiante" || tipoCliente == "tercera_edad")
                    return -(precioBase * 0.10);
                else
                    return 0;
            case "Ruta media":
                if (pesoEquipaje > 20)
                    return 5000;
                else
                    return 0;
            default:
                return 0;
        }
    }

    /**
     * Calcula el valor final del tiquete después de aplicar ajustes
     * @return Valor final a pagar
     */
    public double calcularValorFinal() {
        // TODO: Implementar cálculo del valor final
        // Valor final = Precio base  + Ajuste

        return calcularPrecioBase() + calcularAjuste();
    }

    /**
     * Genera una factura en formato texto con toda la información del viaje
     * @return String con la factura formateada
     */
    public String generarFactura() {
        // TODO: Implementar generación de factura
        // Debe incluir: datos del pasajero, ruta, distancia, tipo de bus,
        // equipaje, precio base, ajustes y valor final
        DecimalFormat formatter = new DecimalFormat("###,###");

        String factura;
        String saltoLinea = "\n";

        factura = "FACTURA DE VIAJE" + saltoLinea;
        factura = factura + saltoLinea;
        factura = factura + "Pasajero: " + nombrePasajero + saltoLinea;
        factura = factura + "Ruta: " + clasificarRuta() + saltoLinea;
        factura = factura + "Distancia: " + distancia + " km" + saltoLinea;
        factura = factura + "Tipo de bus: " + tipoBus + saltoLinea;
        factura = factura + "Equipaje: "  + pesoEquipaje +  " kg" + saltoLinea;
        factura = factura + saltoLinea;
        factura = factura + "Precio base: $" + formatter.format(calcularPrecioBase()) + saltoLinea;
        factura= factura + "Ajustes: $" + formatter.format(calcularAjuste()) + saltoLinea;
        factura = factura + saltoLinea;
        factura= factura + "Valor final a pagar: $" + formatter.format(calcularValorFinal());
        return factura;
    }

    // Getters y Setters
    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public void setNombrePasajero(String nombrePasajero) {
        this.nombrePasajero = nombrePasajero;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getTipoBus() {
        return tipoBus;
    }

    public void setTipoBus(String tipoBus) {
        this.tipoBus = tipoBus;
    }

    public double getPesoEquipaje() {
        return pesoEquipaje;
    }

    public void setPesoEquipaje(double pesoEquipaje) {
        this.pesoEquipaje = pesoEquipaje;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
}