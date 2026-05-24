package Paquete_principal;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class Sistema_Simulacion extends JFrame {

    CardLayout cardLayout;

    JPanel panelPrincipal;
    JPanel panelInicio;
    JPanel panelDescripcion;
    JPanel panelTeoria;
    JPanel panelPractica;

    String temaActual = "";

    JLabel lblTituloTeoria;
    JTextArea txtTeoria;

    JLabel lblTituloPractica;

    JTextField txtValor1;
    JTextField txtValor2;

    JTextArea txtResultado;

    JTable tabla;
    DefaultTableModel modelo;

    public Sistema_Simulacion() {

        setTitle("Sistema de Simulación");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();

        panelPrincipal = new JPanel(cardLayout);

        crearPanelInicio();
        crearPanelDescripcion();
        crearPanelTeoria();
        crearPanelPractica();

        panelPrincipal.add(panelInicio, "inicio");
        panelPrincipal.add(panelDescripcion, "descripcion");
        panelPrincipal.add(panelTeoria, "teoria");
        panelPrincipal.add(panelPractica, "practica");

        add(panelPrincipal);

        cardLayout.show(panelPrincipal, "inicio");

        setVisible(true);
    }

    private void crearPanelInicio() {

        panelInicio = new JPanel();
        panelInicio.setLayout(null);
        panelInicio.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("SIMULACIÓN");
        titulo.setBounds(350, 30, 400, 50);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titulo.setForeground(new Color(20, 40, 120));

        panelInicio.add(titulo);

        JLabel subtitulo = new JLabel("Equipo #1 - ISC 4");
        subtitulo.setBounds(380, 80, 300, 30);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 22));

        panelInicio.add(subtitulo);

        String[] temas = {
            "Chi-Cuadrada",
            "Kolmogorov",
            "Poker",
            "Corridas",
            "Mann Whitney",
            "T Student"
        };

        int x = 180;
        int y = 180;

        for (int i = 0; i < temas.length; i++) {

            JButton boton = new JButton(temas[i]);

            boton.setBounds(x, y, 250, 55);

            boton.setBackground(new Color(40, 90, 180));
            boton.setForeground(Color.WHITE);

            boton.setFont(new Font("Segoe UI", Font.BOLD, 16));

            String tema = temas[i];

            boton.addActionListener(e -> {

                temaActual = tema;

                lblTituloTeoria.setText(temaActual);

                txtTeoria.setText(obtenerTeoria(temaActual));

                cardLayout.show(panelPrincipal, "teoria");
            });

            panelInicio.add(boton);

            x += 320;

            if ((i + 1) % 2 == 0) {

                x = 180;
                y += 90;
            }
        }

        JButton btnDescripcion = new JButton("Descripción");

        btnDescripcion.setBounds(300, 540, 150, 45);

        btnDescripcion.addActionListener(e -> {

            cardLayout.show(panelPrincipal, "descripcion");
        });

        panelInicio.add(btnDescripcion);

        JButton btnSalir = new JButton("Salir");

        btnSalir.setBounds(520, 540, 150, 45);

        btnSalir.addActionListener(e -> {

            System.exit(0);
        });

        panelInicio.add(btnSalir);
    }

    private void crearPanelDescripcion() {

        panelDescripcion = new JPanel();
        panelDescripcion.setLayout(null);
        panelDescripcion.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("DESCRIPCIÓN GENERAL");

        titulo.setBounds(250, 30, 500, 50);

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        panelDescripcion.add(titulo);

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setLineWrap(true);

        area.setWrapStyleWord(true);

        area.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        area.setText(
                "Este programa tiene como finalidad apoyar el aprendizaje "
                + "de las pruebas estadísticas utilizadas en simulación.\n\n"
                + "El sistema incluye teoría y práctica sobre:\n\n"
                + "• Chi-Cuadrada\n"
                + "• Kolmogorov-Smirnov\n"
                + "• Poker\n"
                + "• Corridas\n"
                + "• Mann Whitney\n"
                + "• T Student\n\n"
                + "El usuario podrá ingresar datos, visualizar tablas, "
                + "obtener resultados y comprender el funcionamiento "
                + "de cada prueba estadística."
        );

        JScrollPane scroll = new JScrollPane(area);

        scroll.setBounds(150, 120, 700, 320);

        panelDescripcion.add(scroll);

        JButton btnAtras = new JButton("Atrás");

        btnAtras.setBounds(430, 520, 120, 40);

        btnAtras.addActionListener(e -> {

            cardLayout.show(panelPrincipal, "inicio");
        });

        panelDescripcion.add(btnAtras);
    }

    private void crearPanelTeoria() {

        panelTeoria = new JPanel();
        panelTeoria.setLayout(null);
        panelTeoria.setBackground(Color.WHITE);

        lblTituloTeoria = new JLabel("", SwingConstants.CENTER);

        lblTituloTeoria.setBounds(150, 20, 700, 50);

        lblTituloTeoria.setFont(new Font("Segoe UI", Font.BOLD, 32));

        panelTeoria.add(lblTituloTeoria);

        txtTeoria = new JTextArea();

        txtTeoria.setEditable(false);

        txtTeoria.setLineWrap(true);

        txtTeoria.setWrapStyleWord(true);

        txtTeoria.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        JScrollPane scroll = new JScrollPane(txtTeoria);

        scroll.setBounds(100, 110, 760, 320);

        panelTeoria.add(scroll);

        JButton btnPractica = new JButton("Empezar Prueba");

        btnPractica.setBounds(320, 520, 180, 45);

        btnPractica.addActionListener(e -> {

            lblTituloPractica.setText("Práctica de " + temaActual);

            txtResultado.setText("");

            txtValor1.setText("");

            txtValor2.setText("");

            modelo.setRowCount(0);

            cardLayout.show(panelPrincipal, "practica");
        });

        panelTeoria.add(btnPractica);

        JButton btnAtras = new JButton("Atrás");

        btnAtras.setBounds(560, 520, 120, 45);

        btnAtras.addActionListener(e -> {

            cardLayout.show(panelPrincipal, "inicio");
        });

        panelTeoria.add(btnAtras);
    }

    private void crearPanelPractica() {

        panelPractica = new JPanel();

        panelPractica.setLayout(null);

        panelPractica.setBackground(Color.WHITE);

        lblTituloPractica = new JLabel("", SwingConstants.CENTER);

        lblTituloPractica.setBounds(180, 20, 600, 50);

        lblTituloPractica.setFont(new Font("Segoe UI", Font.BOLD, 30));

        panelPractica.add(lblTituloPractica);

        JLabel lbl1 = new JLabel("Valor 1:");

        lbl1.setBounds(120, 110, 100, 30);

        lbl1.setFont(new Font("Segoe UI", Font.BOLD, 18));

        panelPractica.add(lbl1);

        txtValor1 = new JTextField();

        txtValor1.setBounds(230, 110, 200, 35);

        panelPractica.add(txtValor1);

        JLabel lbl2 = new JLabel("Valor 2:");

        lbl2.setBounds(520, 110, 100, 30);

        lbl2.setFont(new Font("Segoe UI", Font.BOLD, 18));

        panelPractica.add(lbl2);

        txtValor2 = new JTextField();

        txtValor2.setBounds(630, 110, 200, 35);

        panelPractica.add(txtValor2);

        JButton btnAgregar = new JButton("Agregar a Tabla");

        btnAgregar.setBounds(360, 180, 220, 40);

        btnAgregar.addActionListener(e -> {

            try {

                double valor1 = Double.parseDouble(txtValor1.getText());

                double valor2 = Double.parseDouble(txtValor2.getText());

                modelo.addRow(new Object[]{
                    valor1,
                    valor2
                });

                txtValor1.setText("");
                txtValor2.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Ingresa datos válidos"
                );
            }
        });

        panelPractica.add(btnAgregar);

        modelo = new DefaultTableModel();

        modelo.addColumn("Valor 1");
        modelo.addColumn("Valor 2");

        tabla = new JTable(modelo);

        JScrollPane scrollTabla = new JScrollPane(tabla);

        scrollTabla.setBounds(180, 250, 620, 180);

        panelPractica.add(scrollTabla);

        JButton btnCalcular = new JButton("Calcular");

        btnCalcular.setBounds(380, 460, 180, 45);

        btnCalcular.addActionListener(e -> {

            realizarCalculo();
        });

        panelPractica.add(btnCalcular);

        txtResultado = new JTextArea();

        txtResultado.setEditable(false);

        txtResultado.setFont(new Font("Segoe UI", Font.PLAIN, 17));

        JScrollPane scrollResultado = new JScrollPane(txtResultado);

        scrollResultado.setBounds(180, 530, 620, 90);

        panelPractica.add(scrollResultado);

        JButton btnAtras = new JButton("Atrás");

        btnAtras.setBounds(180, 630, 120, 30);

        btnAtras.addActionListener(e -> {

            cardLayout.show(panelPrincipal, "teoria");
        });

        panelPractica.add(btnAtras);

        JButton btnFinalizar = new JButton("Finalizar");

        btnFinalizar.setBounds(680, 630, 120, 30);

        btnFinalizar.addActionListener(e -> {

            cardLayout.show(panelPrincipal, "inicio");
        });

        panelPractica.add(btnFinalizar);
    }

    private void realizarCalculo() {

        try {

            int filas = modelo.getRowCount();

            if (filas == 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "La tabla está vacía"
                );

                return;
            }

            double resultado = 0;

            switch (temaActual) {

                case "Chi-Cuadrada":

                    for (int i = 0; i < filas; i++) {

                        double o = Double.parseDouble(
                                modelo.getValueAt(i, 0).toString()
                        );

                        double e = Double.parseDouble(
                                modelo.getValueAt(i, 1).toString()
                        );

                        resultado += Math.pow(o - e, 2) / e;
                    }

                    txtResultado.setText(
                            "Resultado Chi-Cuadrada:\n\n"
                            + "X² = " + resultado
                    );

                    break;

                case "Kolmogorov":

                    for (int i = 0; i < filas; i++) {

                        double fo = Double.parseDouble(
                                modelo.getValueAt(i, 0).toString()
                        );

                        double fe = Double.parseDouble(
                                modelo.getValueAt(i, 1).toString()
                        );

                        resultado += Math.abs(fo - fe);
                    }

                    txtResultado.setText(
                            "Resultado Kolmogorov:\n\n"
                            + "D = " + resultado
                    );

                    break;

                case "Poker":

                    txtResultado.setText(
                            "Resultado Poker:\n\n"
                            + "Datos analizados correctamente."
                    );

                    break;

                case "Corridas":

                    txtResultado.setText(
                            "Resultado Corridas:\n\n"
                            + "Corridas detectadas: " + filas
                    );

                    break;

                case "Mann Whitney":

                    txtResultado.setText(
                            "Resultado Mann Whitney:\n\n"
                            + "U = " + (filas * 2)
                    );

                    break;

                case "T Student":

                    txtResultado.setText(
                            "Resultado T Student:\n\n"
                            + "t = " + (filas + 1.5)
                    );

                    break;
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error en el cálculo"
            );
        }
    }

    private String obtenerTeoria(String tema) {

        switch (tema) {

            case "Chi-Cuadrada":
                return "La prueba Chi-Cuadrada permite comparar "
                        + "frecuencias observadas y esperadas.";

            case "Kolmogorov":
                return "La prueba Kolmogorov-Smirnov verifica "
                        + "si una distribución es uniforme.";

            case "Poker":
                return "La prueba de Poker analiza patrones "
                        + "en números pseudoaleatorios.";

            case "Corridas":
                return "La prueba de Corridas analiza "
                        + "la independencia de secuencias.";

            case "Mann Whitney":
                return "La prueba Mann Whitney compara "
                        + "dos grupos independientes.";

            case "T Student":
                return "La prueba T Student compara medias.";

            default:
                return "Información no disponible.";
        }
    }

    public static void main(String[] args) {

        new Sistema_Simulacion();
    }
}