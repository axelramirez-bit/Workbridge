package View.Login;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame
        implements ActionListener {

    // ==========================
    // COLORES WORKBRIDGE
    // ==========================
    private final Color AZUL_OSCURO
            = new Color(36, 58, 105);

    private final Color AZUL_CLARO
            = new Color(145, 180, 210);

    private final Color CREMA
            = new Color(212, 205, 197);

    // ==========================
    // COMPONENTES
    // ==========================
    private JTextField txtCorreo;
    private JPasswordField txtPassword;

    private JButton btnIngresar;
    private JButton btnCrearCuenta;

    private JLabel lblRecuperar;

    private JToggleButton btnTrabajador;
    private JToggleButton btnContratista;

    public LoginFrame() {

        configurarVentana();
        iniciarComponentes();
    }

    private void configurarVentana() {

        setTitle("WorkBridge");

        setSize(1400, 900);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setResizable(false);

        setLayout(new GridBagLayout());

        getContentPane().setBackground(
                AZUL_CLARO
        );
    }

    private void iniciarComponentes() {

        // ==========================
        // TARJETA PRINCIPAL
        // ==========================
        RoundedPanel card
                = new RoundedPanel(45);

        card.setBackground(
                Color.WHITE
        );

        card.setPreferredSize(
                new Dimension(1030, 720)
        );

        card.setLayout(
                new GridLayout(1, 2)
        );

        add(card);

        // ==========================
        // PANEL IZQUIERDO
        // ==========================
        JPanel panelLeft
                = new JPanel();

        panelLeft.setBackground(
                AZUL_OSCURO
        );
        
        panelLeft.setLayout(
                new BoxLayout(
                        panelLeft,
                        BoxLayout.Y_AXIS
                )
        );

        panelLeft.setBorder(
                new EmptyBorder(
                        70,
                        55,
                        60,
                        55
                )
        );

        JLabel lblTitulo
                = new JLabel(
                        "<html>"
                        + "Conectamos "
                        + "<font color='#5b88a5'>talento.</font><br>"
                        + "Generamos<br>"
                        + "Oportunidades."
                        + "</html>"
                );

        lblTitulo.setForeground(
                Color.WHITE
        );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        JLabel lblDescripcion
                = new JLabel(
                        "<html>"
                        + "La plataforma profesional de Guatemala<br>"
                        + "donde empresas líderes y el mejor<br>"
                        + "talento del país se encuentran,<br>"
                        + "conectan y crecen juntos."
                        + "</html>"
                );

        lblDescripcion.setForeground(
                CREMA
        );

        lblDescripcion.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        17
                )
        );

        JLabel lblStats
                = new JLabel(
                        "<html>"
                        + "<b>+8,400</b> Profesionales activos<br><br>"
                        + "<b>+1,200</b> Empresas registradas<br><br>"
                        + "<b>+3,500</b> Vacantes publicadas"
                        + "</html>"
                );

        lblStats.setForeground(
                Color.WHITE
        );

        lblStats.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        20
                )
        );

        panelLeft.add(lblTitulo);

        panelLeft.add(
                Box.createRigidArea(
                        new Dimension(0, 30)
                )
        );

        panelLeft.add(lblDescripcion);

        panelLeft.add(
                Box.createVerticalGlue()
        );

        panelLeft.add(lblStats);

        // ==========================
        // PANEL DERECHO
        // ==========================
        JPanel panelRight
                = new JPanel();

        panelRight.setBackground(
                Color.WHITE
        );

        panelRight.setLayout(
                new BoxLayout(
                        panelRight,
                        BoxLayout.Y_AXIS
                )
        );

        panelRight.setBorder(
                new EmptyBorder(
                        85,
                        85,
                        75,
                        85
                )
        );

        // ==========================
        // TITULO
        // ==========================
        JLabel lblBienvenido
                = new JLabel(
                        "Bienvenido de vuelta"
                );

        lblBienvenido.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        lblBienvenido.setForeground(
                AZUL_OSCURO
        );

        lblBienvenido.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel lblSub
                = new JLabel(
                        "Ingresa a tu cuenta para continuar"
                );

        lblSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        lblSub.setForeground(
                Color.GRAY
        );

        lblSub.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // ==========================
        // SELECTOR DE ROL
        // ==========================
        JPanel panelRol
                = new JPanel(
                        new GridLayout(
                                1,
                                2,
                                25,
                                0
                        )
                );

        panelRol.setMaximumSize(
                new Dimension(
                        370,
                        55
                )
        );

        panelRol.setBackground(
                Color.WHITE
        );

        btnTrabajador
                = new JToggleButton(
                        "Trabajador"
                );

        btnContratista
                = new JToggleButton(
                        "Contratista"
                );

        ButtonGroup grupo
                = new ButtonGroup();

        grupo.add(btnTrabajador);
        grupo.add(btnContratista);

        btnTrabajador.setSelected(true);

        estilizarRol(
                btnTrabajador,
                true
        );

        estilizarRol(
                btnContratista,
                false
        );

        btnTrabajador.addActionListener(e -> {

            estilizarRol(
                    btnTrabajador,
                    true
            );

            estilizarRol(
                    btnContratista,
                    false
            );
        });

        btnContratista.addActionListener(e -> {

            estilizarRol(
                    btnTrabajador,
                    false
            );

            estilizarRol(
                    btnContratista,
                    true
            );
        });

        panelRol.add(
                btnTrabajador
        );

        panelRol.add(
                btnContratista
        );

        panelRol.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // ==========================
        // CAMPOS
        // ==========================
        JLabel lblCorreo
                = new JLabel(
                        "Correo electrónico"
                );
        lblCorreo.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        lblCorreo.setPreferredSize(
                new Dimension(370, 20)
        );

        lblCorreo.setMaximumSize(
                new Dimension(370, 20)
        );

        lblCorreo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );
        lblCorreo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );
        lblCorreo.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblCorreo.setMaximumSize(
                new Dimension(370, 20)
        );

        lblCorreo.setPreferredSize(
                new Dimension(370, 20)
        );

        lblCorreo.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        txtCorreo = new JTextField();

        txtCorreo.setMaximumSize(
                new Dimension(370, 45)
        );

        txtCorreo.setPreferredSize(
                new Dimension(370, 45)
        );

        txtCorreo.setMinimumSize(
                new Dimension(370, 45)
        );


        txtCorreo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        220,
                                        220,
                                        220
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                10,
                                15,
                                10,
                                15
                        )
                )
        );

        JLabel lblPass
                = new JLabel(
                        "Contraseña"
                );
        lblPass.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        lblPass.setPreferredSize(
                new Dimension(370, 20)
        );

        lblPass.setMaximumSize(
                new Dimension(370, 20)
        );
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblPass.setMaximumSize(
                new Dimension(370, 20)
        );

        lblPass.setPreferredSize(
                new Dimension(370, 20)
        );

        lblPass.setHorizontalAlignment(
                SwingConstants.LEFT
        );
        lblPass.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

 
        txtPassword = new JPasswordField();

        txtPassword.setMaximumSize(
                new Dimension(370, 45)
        );

        txtPassword.setPreferredSize(
                new Dimension(370, 45)
        );

        txtPassword.setMinimumSize(
                new Dimension(370, 45)
        );

       
        txtPassword.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        220,
                                        220,
                                        220
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                10,
                                15,
                                10,
                                15
                        )
                )
        );

        // ==========================
        // RECUPERAR PASSWORD
        // ==========================
        lblRecuperar
                = new JLabel(
                        "¿Olvidaste tu contraseña?"
                );
        lblRecuperar.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        lblRecuperar.setPreferredSize(
                new Dimension(370, 20)
        );

        lblRecuperar.setMaximumSize(
                new Dimension(370, 20)
        );

        lblRecuperar.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        lblRecuperar.setMaximumSize(
                new Dimension(370, 20)
        );

        lblRecuperar.setPreferredSize(
                new Dimension(370, 20)
        );

        lblRecuperar.setHorizontalAlignment(
                SwingConstants.LEFT
);
        lblRecuperar.setForeground(
                new Color(
                        91,
                        136,
                        165
                )
        );

        lblRecuperar.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        

        lblRecuperar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        // ==========================
        // BOTONES
        // ==========================
        btnIngresar
                = new JButton(
                        "Ingresar"
                );

        btnIngresar.setMaximumSize(
                new Dimension(
                        370,
                        48
                )
        );

        btnIngresar.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        btnIngresar.setBackground(
                AZUL_OSCURO
        );

        btnIngresar.setForeground(
                Color.WHITE
        );

        btnIngresar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        btnIngresar.setFocusPainted(
                false
        );

        btnIngresar.addActionListener(
                this
        );

        btnCrearCuenta
                = new JButton(
                        "Crear cuenta nueva"
                );

        btnCrearCuenta.setMaximumSize(
                new Dimension(
                        370,
                        48
                )
        );

        btnCrearCuenta.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        btnCrearCuenta.setBackground(
                Color.WHITE
        );

        btnCrearCuenta.setForeground(
                AZUL_OSCURO
        );

        btnCrearCuenta.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        btnCrearCuenta.setBorder(
                BorderFactory.createLineBorder(
                        AZUL_OSCURO,
                        2
                )
        );

        btnCrearCuenta.setFocusPainted(
                false
        );

        btnCrearCuenta.addActionListener(
                this
        );

        // ==========================
        // TERMINOS Y PRIVACIDAD
        // ==========================
        JLabel lblLegal
                = new JLabel(
                        "<html><center>"
                        + "Al ingresar aceptas nuestros "
                        + "<font color='#5B88A5'>Términos de uso</font>"
                        + " y "
                        + "<font color='#5B88A5'>Política de privacidad</font>"
                        + ".</center></html>"
                );

        lblLegal.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        lblLegal.setForeground(
                Color.GRAY
        );

        lblLegal.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // ==========================
        // AGREGAR COMPONENTES
        // ==========================
        panelRight.add(lblBienvenido);
        panelRight.add(Box.createRigidArea(new Dimension(0, 8)));
        panelRight.add(lblSub);
        panelRight.add(Box.createRigidArea(new Dimension(0, 35)));
        panelRight.add(panelRol);
        panelRight.add(Box.createRigidArea(new Dimension(0, 30)));
        panelRight.add(lblCorreo);
        panelRight.add(Box.createRigidArea(new Dimension(0, 8)));
        panelRight.add(txtCorreo);
        panelRight.add(Box.createRigidArea(new Dimension(0, 22)));
        panelRight.add(lblPass);
        panelRight.add(Box.createRigidArea(new Dimension(0, 8)));
        panelRight.add(txtPassword);
        panelRight.add(Box.createRigidArea(new Dimension(0, 12)));
        panelRight.add(lblRecuperar);
        panelRight.add(Box.createRigidArea(new Dimension(0, 30)));
        panelRight.add(btnIngresar);
        panelRight.add(Box.createRigidArea(new Dimension(0, 20)));
        panelRight.add(btnCrearCuenta);
        panelRight.add(Box.createRigidArea(new Dimension(0, 25)));
        panelRight.add(lblLegal);

        // ==========================
        // UNIR PANELES
        // ==========================
        card.add(panelLeft);
        card.add(panelRight);
    }

    private void estilizarRol(
            JToggleButton boton,
            boolean activo
    ) {

        boton.setFocusPainted(false);

        boton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        boton.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        15
                )
        );

        if (activo) {

            boton.setBackground(
                    new Color(
                            245,
                            245,
                            245
                    )
            );

            boton.setForeground(
                    AZUL_OSCURO
            );

        } else {

            boton.setBackground(
                    new Color(
                            250,
                            250,
                            250
                    )
            );

            boton.setForeground(
                    Color.GRAY
            );
        }
    }

    @Override
    public void actionPerformed(
            ActionEvent e
    ) {

        if (e.getSource()
                == btnIngresar) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login"
            );
        }

        if (e.getSource()
                == btnCrearCuenta) {

            JOptionPane.showMessageDialog(
                    this,
                    "Abrir registro"
            );
        }
    }

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(() -> {

            new LoginFrame()
                    .setVisible(true);
        });
    }

    class RoundedPanel extends JPanel {

        private int radius;

        public RoundedPanel(int radius) {

            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2
                    = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Fondo redondeado
            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius
            );

            g2.dispose();

            // IMPORTANTE
            super.paintComponent(g);
        }
    }
    
}
