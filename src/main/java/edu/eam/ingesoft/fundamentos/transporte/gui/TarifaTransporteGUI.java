package edu.eam.ingesoft.fundamentos.transporte.gui;

import edu.eam.ingesoft.fundamentos.transporte.logica.TarifaTransporte;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Interfaz gráfica para el sistema de tarifas de transporte intermunicipal
 */
public class TarifaTransporteGUI extends JFrame {

    // Colores corporativos
    private static final Color COLOR_PRINCIPAL = new Color(41, 128, 185);
    private static final Color COLOR_SECUNDARIO = new Color(52, 73, 94);
    private static final Color COLOR_EXITO = new Color(46, 204, 113);
    private static final Color COLOR_FONDO = new Color(236, 240, 241);

    // Componentes de la interfaz
    private JTextField txtNombrePasajero;
    private JTextField txtDistancia;
    private JTextField txtPesoEquipaje;
    private JComboBox<String> cmbTipoBus;
    private JComboBox<String> cmbTipoCliente;
    private JTextArea txtResultado;
    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnGenerarFactura;

    // Instancia de la lógica de negocio
    private TarifaTransporte tarifa;

    /**
     * Constructor de la interfaz gráfica
     */
    public TarifaTransporteGUI() {
        inicializarComponentes();
        configurarVentana();
    }

    /**
     * Configura las propiedades de la ventana principal
     */
    private void configurarVentana() {
        setTitle("🚍 Sistema de Tarifas - Rápido del Norte");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO);
    }

    /**
     * Inicializa todos los componentes de la interfaz
     */
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        // Panel superior con título
        JPanel panelTitulo = crearPanelTitulo();
        add(panelTitulo, BorderLayout.NORTH);

        // Panel central con formulario
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.CENTER);

        // Panel inferior con resultados
        JPanel panelResultados = crearPanelResultados();
        add(panelResultados, BorderLayout.SOUTH);
    }

    /**
     * Crea el panel del título
     */
    private JPanel crearPanelTitulo() {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_PRINCIPAL);
        panel.setBorder(new EmptyBorder(15, 0, 15, 0));

        JLabel lblTitulo = new JLabel("Sistema de Tarifas de Transporte Intermunicipal");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);

        panel.add(lblTitulo);
        return panel;
    }

    /**
     * Crea el panel del formulario
     */
    private JPanel crearPanelFormulario() {
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        panelPrincipal.setBackground(COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Título del formulario
        JLabel lblFormulario = new JLabel("Datos del Viaje");
        lblFormulario.setFont(new Font("Arial", Font.BOLD, 18));
        lblFormulario.setForeground(COLOR_SECUNDARIO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelPrincipal.add(lblFormulario, gbc);

        // Nombre del pasajero
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel lblNombre = crearEtiqueta("Nombre del Pasajero:");
        panelPrincipal.add(lblNombre, gbc);

        gbc.gridx = 1;
        txtNombrePasajero = crearCampoTexto();
        panelPrincipal.add(txtNombrePasajero, gbc);

        // Distancia
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel lblDistancia = crearEtiqueta("Distancia (km):");
        panelPrincipal.add(lblDistancia, gbc);

        gbc.gridx = 1;
        txtDistancia = crearCampoTexto();
        panelPrincipal.add(txtDistancia, gbc);

        // Tipo de bus
        gbc.gridy = 3;
        gbc.gridx = 0;
        JLabel lblTipoBus = crearEtiqueta("Tipo de Bus:");
        panelPrincipal.add(lblTipoBus, gbc);

        gbc.gridx = 1;
        cmbTipoBus = new JComboBox<>(new String[]{"normal", "lujo", "minivan"});
        cmbTipoBus.setPreferredSize(new Dimension(250, 35));
        cmbTipoBus.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPrincipal.add(cmbTipoBus, gbc);

        // Peso del equipaje
        gbc.gridy = 4;
        gbc.gridx = 0;
        JLabel lblPeso = crearEtiqueta("Peso del Equipaje (kg):");
        panelPrincipal.add(lblPeso, gbc);

        gbc.gridx = 1;
        txtPesoEquipaje = crearCampoTexto();
        panelPrincipal.add(txtPesoEquipaje, gbc);

        // Tipo de cliente
        gbc.gridy = 5;
        gbc.gridx = 0;
        JLabel lblTipoCliente = crearEtiqueta("Tipo de Cliente:");
        panelPrincipal.add(lblTipoCliente, gbc);

        gbc.gridx = 1;
        cmbTipoCliente = new JComboBox<>(new String[]{"regular", "estudiante", "tercera_edad"});
        cmbTipoCliente.setPreferredSize(new Dimension(250, 35));
        cmbTipoCliente.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPrincipal.add(cmbTipoCliente, gbc);

        // Panel de botones
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel panelBotones = crearPanelBotones();
        panelPrincipal.add(panelBotones, gbc);

        return panelPrincipal;
    }

    /**
     * Crea una etiqueta con estilo personalizado
     */
    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setForeground(COLOR_SECUNDARIO);
        return etiqueta;
    }

    /**
     * Crea un campo de texto con estilo personalizado
     */
    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(250, 35));
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return campo;
    }

    /**
     * Crea el panel de botones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(COLOR_FONDO);

        // Botón Calcular
        btnCalcular = crearBoton("Calcular Tarifa", COLOR_PRINCIPAL);
        btnCalcular.addActionListener(e -> calcularTarifa());
        panel.add(btnCalcular);

        // Botón Generar Factura
        btnGenerarFactura = crearBoton("Generar Factura", COLOR_EXITO);
        btnGenerarFactura.addActionListener(e -> generarFactura());
        btnGenerarFactura.setEnabled(false);
        panel.add(btnGenerarFactura);

        // Botón Limpiar
        btnLimpiar = crearBoton("Limpiar", COLOR_SECUNDARIO);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panel.add(btnLimpiar);

        return panel;
    }

    /**
     * Crea un botón con estilo personalizado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setPreferredSize(new Dimension(150, 40));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(color);
            }
        });

        return boton;
    }

    /**
     * Crea el panel de resultados
     */
    private JPanel crearPanelResultados() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(10, 30, 20, 30));

        TitledBorder bordeTitulo = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_SECUNDARIO, 2),
                "Resultados",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                COLOR_SECUNDARIO
        );
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 30, 20, 30),
                bordeTitulo
        ));

        txtResultado = new JTextArea(8, 40);
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.WHITE);
        txtResultado.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(txtResultado);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Calcula la tarifa del viaje
     */
    private void calcularTarifa() {
        try {
            // Validar datos de entrada
            if (!validarDatos()) {
                return;
            }

            // Obtener valores del formulario
            String nombre = txtNombrePasajero.getText().trim();
            double distancia = Double.parseDouble(txtDistancia.getText().trim());
            String tipoBus = (String) cmbTipoBus.getSelectedItem();
            double pesoEquipaje = Double.parseDouble(txtPesoEquipaje.getText().trim());
            String tipoCliente = (String) cmbTipoCliente.getSelectedItem();

            // Crear instancia de TarifaTransporte
            tarifa = new TarifaTransporte(nombre, distancia, tipoBus, pesoEquipaje, tipoCliente);

            // Calcular valores
            double precioBase = tarifa.calcularPrecioBase();
            String clasificacion = tarifa.clasificarRuta();
            double ajuste = tarifa.calcularAjuste();
            double valorFinal = tarifa.calcularValorFinal();

            // Mostrar resultados
            DecimalFormat formatter = new DecimalFormat("###,###");
            StringBuilder resultado = new StringBuilder();
            resultado.append("CÁLCULO DE TARIFA\n");
            resultado.append("=====================================\n\n");
            resultado.append("Clasificación de ruta: ").append(clasificacion).append("\n");
            resultado.append("Precio base: $").append(formatter.format(precioBase)).append("\n");

            if (ajuste > 0) {
                resultado.append("Ajuste: +$").append(formatter.format(ajuste));
                resultado.append(" (incremento aplicado)\n");
            } else if (ajuste < 0) {
                resultado.append("Ajuste: -$").append(formatter.format(Math.abs(ajuste)));
                resultado.append(" (descuento aplicado)\n");
            } else {
                resultado.append("Ajuste: Sin ajustes aplicados\n");
            }

            resultado.append("\nVALOR FINAL A PAGAR: $").append(formatter.format(valorFinal));

            txtResultado.setText(resultado.toString());
            txtResultado.setForeground(COLOR_SECUNDARIO);

            // Habilitar botón de factura
            btnGenerarFactura.setEnabled(true);

        } catch (NumberFormatException e) {
            mostrarError("Por favor ingrese valores numéricos válidos en Distancia y Peso del Equipaje");
        } catch (Exception e) {
            mostrarError("Error al calcular la tarifa: " + e.getMessage());
        }
    }

    /**
     * Genera la factura del viaje
     */
    private void generarFactura() {
        if (tarifa != null) {
            String factura = tarifa.generarFactura();
            txtResultado.setText(factura);
            txtResultado.setForeground(COLOR_SECUNDARIO);
        } else {
            mostrarError("Primero debe calcular la tarifa");
        }
    }

    /**
     * Limpia todos los campos del formulario
     */
    private void limpiarFormulario() {
        txtNombrePasajero.setText("");
        txtDistancia.setText("");
        txtPesoEquipaje.setText("");
        cmbTipoBus.setSelectedIndex(0);
        cmbTipoCliente.setSelectedIndex(0);
        txtResultado.setText("");
        btnGenerarFactura.setEnabled(false);
        tarifa = null;
        txtNombrePasajero.requestFocus();
    }

    /**
     * Valida los datos ingresados en el formulario
     */
    private boolean validarDatos() {
        // Validar nombre
        if (txtNombrePasajero.getText().trim().isEmpty()) {
            mostrarError("Por favor ingrese el nombre del pasajero");
            txtNombrePasajero.requestFocus();
            return false;
        }

        // Validar distancia
        if (txtDistancia.getText().trim().isEmpty()) {
            mostrarError("Por favor ingrese la distancia del viaje");
            txtDistancia.requestFocus();
            return false;
        }

        try {
            double distancia = Double.parseDouble(txtDistancia.getText().trim());
            if (distancia <= 0) {
                mostrarError("La distancia debe ser mayor a 0");
                txtDistancia.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarError("La distancia debe ser un número válido");
            txtDistancia.requestFocus();
            return false;
        }

        // Validar peso del equipaje
        if (txtPesoEquipaje.getText().trim().isEmpty()) {
            mostrarError("Por favor ingrese el peso del equipaje");
            txtPesoEquipaje.requestFocus();
            return false;
        }

        try {
            double peso = Double.parseDouble(txtPesoEquipaje.getText().trim());
            if (peso < 0) {
                mostrarError("El peso del equipaje no puede ser negativo");
                txtPesoEquipaje.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarError("El peso del equipaje debe ser un número válido");
            txtPesoEquipaje.requestFocus();
            return false;
        }

        return true;
    }

    /**
     * Muestra un mensaje de error
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Método principal para ejecutar la aplicación
     */
    public static void main(String[] args) {
        try {
            // Configurar el look and feel del sistema
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear y mostrar la interfaz
        SwingUtilities.invokeLater(() -> {
            TarifaTransporteGUI gui = new TarifaTransporteGUI();
            gui.setVisible(true);
        });
    }
}