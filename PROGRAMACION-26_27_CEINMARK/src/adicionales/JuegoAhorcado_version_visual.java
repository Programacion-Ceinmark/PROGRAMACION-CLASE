package adicionales;

import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class JuegoAhorcado_version_visual extends JFrame {

    // --- LÓGICA DEL JUEGO ---
    private final String[] BANCO_FRASES = {
        "sebastian, donde está el wrapped de pollo que te pidio joaco el pasado jueves en el aula en la hora de sistemas informaticos mienstras estabas currando en el burger king aqui tu eres el king"
    };
    private char[] secreta;
    private char[] progreso;
    private int fallos;
    private final int MAX_FALLOS = 10; // 4 partes de la estructura + 6 del muñeco
    private boolean juegoTerminado;

    // --- COMPONENTES VISUALES ---
    private PanelDibujo panelDibujo;
    private JLabel lblPalabra;
    private JLabel lblEstado;
    private JButton btnReiniciar;
    private JButton btnPantallaCompleta;
    private Map<Character, JButton> botonesTeclado = new HashMap<>();

    // --- CONTROL DE PANTALLA COMPLETA ---
    private boolean esPantallaCompleta = false;
    private Rectangle limitesVentanaAnteriores;

    public JuegoAhorcado_version_visual() {
        setTitle("Juego del Ahorcado - Edición Frases e Interactiva");
        setSize(950, 650);
        setMinimumSize(new Dimension(720, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 244, 248));

        inicializarComponentes();
        iniciarNuevaPartida();
        configurarTecladoYRedimension();
    }

    private void inicializarComponentes() {
        // 1. Panel Superior: Estado y botones
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 0));
        panelSuperior.setBackground(new Color(30, 41, 59));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        lblEstado = new JLabel("¡Adivina la frase secreta!");
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblEstado.setForeground(Color.WHITE);

        JPanel panelBotonesSuperiores = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotonesSuperiores.setOpaque(false);

        btnPantallaCompleta = new JButton("Pantalla Completa (F11)");
        btnPantallaCompleta.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnPantallaCompleta.setBackground(new Color(71, 85, 105));
        btnPantallaCompleta.setForeground(Color.WHITE);
        btnPantallaCompleta.setFocusPainted(false);
        btnPantallaCompleta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnPantallaCompleta.addActionListener(e -> {
            Sonido.reproducirClic();
            alternarPantallaCompleta();
        });

        btnReiniciar = new JButton("Nueva Frase");
        btnReiniciar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnReiniciar.setBackground(new Color(59, 130, 246));
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.setFocusPainted(false);
        btnReiniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReiniciar.addActionListener(e -> {
            Sonido.reproducirClic();
            iniciarNuevaPartida();
        });

        panelBotonesSuperiores.add(btnPantallaCompleta);
        panelBotonesSuperiores.add(btnReiniciar);

        panelSuperior.add(lblEstado, BorderLayout.WEST);
        panelSuperior.add(panelBotonesSuperiores, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // 2. Panel Central: Dibujo (38%) a la izquierda y Frase (62%) a la derecha
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(new Color(240, 244, 248));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        panelDibujo = new PanelDibujo();
        gbc.gridx = 0;
        gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 15);
        panelCentral.add(panelDibujo, gbc);

        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBackground(Color.WHITE);
        panelDerecho.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 2),
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        lblPalabra = new JLabel("", SwingConstants.CENTER);
        lblPalabra.setFont(new Font("Monospaced", Font.BOLD, 28));
        lblPalabra.setForeground(new Color(15, 23, 42));
        panelDerecho.add(lblPalabra, BorderLayout.CENTER);

        gbc.gridx = 1;
        gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 0, 0);
        panelCentral.add(panelDerecho, gbc);

        add(panelCentral, BorderLayout.CENTER);

        // 3. Panel Inferior: Teclado virtual (A - Z)
        JPanel panelTeclado = new JPanel(new GridLayout(3, 9, 8, 8));
        panelTeclado.setBackground(new Color(240, 244, 248));
        panelTeclado.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        panelTeclado.setPreferredSize(new Dimension(0, 175));

        String alfabeto = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
        for (char c : alfabeto.toCharArray()) {
            JButton btn = new JButton(String.valueOf(c));
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> procesarIntento(c));
            botonesTeclado.put(c, btn);
            panelTeclado.add(btn);
        }

        add(panelTeclado, BorderLayout.SOUTH);
    }

    private void alternarPantallaCompleta() {
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        dispose();

        if (!esPantallaCompleta) {
            limitesVentanaAnteriores = getBounds();
            setUndecorated(true);
            setVisible(true);
            if (gd.isFullScreenSupported()) {
                gd.setFullScreenWindow(this);
            } else {
                setExtendedState(JFrame.MAXIMIZED_BOTH);
            }
            btnPantallaCompleta.setText("Salir Pantalla Completa (F11)");
            esPantallaCompleta = true;
        } else {
            if (gd.getFullScreenWindow() == this) {
                gd.setFullScreenWindow(null);
            }
            setUndecorated(false);
            setBounds(limitesVentanaAnteriores);
            setVisible(true);
            btnPantallaCompleta.setText("Pantalla Completa (F11)");
            esPantallaCompleta = false;
        }
        ajustarFuentesSegunTamano();
        requestFocusInWindow();
    }

    private void ajustarFuentesSegunTamano() {
        int ancho = getWidth();
        int longitudFrase = (secreta != null) ? secreta.length : 20;

        int divisorFrase = (longitudFrase > 35) ? 38 : (longitudFrase > 20 ? 30 : 24);
        int tamPalabra = Math.max(20, ancho / divisorFrase);
        int tamTecla = Math.max(16, ancho / 48);
        int tamEstado = Math.max(15, ancho / 52);

        lblPalabra.setFont(new Font("Monospaced", Font.BOLD, tamPalabra));
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, tamEstado));
        for (JButton btn : botonesTeclado.values()) {
            btn.setFont(new Font("SansSerif", Font.BOLD, tamTecla));
        }
        actualizarTextoProgreso();
    }

    private void iniciarNuevaPartida() {
        String elegida = BANCO_FRASES[new Random().nextInt(BANCO_FRASES.length)].toUpperCase();
        secreta = elegida.toCharArray();
        progreso = new char[secreta.length];

        for (int i = 0; i < progreso.length; i++) {
            if (Character.isLetter(secreta[i])) {
                progreso[i] = '_';
            } else {
                progreso[i] = secreta[i];
            }
        }

        fallos = 0;
        juegoTerminado = false;

        lblEstado.setText("Fallos: 0 / " + MAX_FALLOS + " — ¡Adivina la frase!");
        lblEstado.setForeground(Color.WHITE);
        ajustarFuentesSegunTamano();
        panelDibujo.repaint();

        for (JButton btn : botonesTeclado.values()) {
            btn.setEnabled(true);
            btn.setBackground(Color.WHITE);
            btn.setForeground(Color.BLACK);
        }
        this.requestFocusInWindow();
    }

    private void procesarIntento(char letra) {
        if (juegoTerminado) return;

        JButton btn = botonesTeclado.get(letra);
        if (btn == null || !btn.isEnabled()) return;

        btn.setEnabled(false);

        if (comprobarLetra(secreta, progreso, letra)) {
            btn.setBackground(new Color(34, 197, 94));
            actualizarTextoProgreso();

            if (estaCompleto(progreso)) {
                juegoTerminado = true;
                lblEstado.setText("¡HAS GANADO! Frase completada con " + fallos + " fallos.");
                lblEstado.setForeground(new Color(74, 222, 128));
                desactivarTeclado();
                Sonido.reproducirVictoria();
            } else {
                lblEstado.setText("¡ACIERTO! Fallos: " + fallos + " / " + MAX_FALLOS);
                Sonido.reproducirAcierto();
            }
        } else {
            fallos++;
            btn.setBackground(new Color(239, 68, 68));
            panelDibujo.repaint();

            if (fallos >= MAX_FALLOS) {
                juegoTerminado = true;
                lblPalabra.setText(formatearFraseHTML(secreta));
                lblEstado.setText("¡HAS PERDIDO! Se completó el ahorcado.");
                lblEstado.setForeground(new Color(248, 113, 113));
                desactivarTeclado();
                Sonido.reproducirDerrota();
            } else {
                lblEstado.setText("¡LETRA INCORRECTA! Fallos: " + fallos + " / " + MAX_FALLOS);
                Sonido.reproducirFallo();
            }
        }
        this.requestFocusInWindow();
    }

    public static boolean estaCompleto(char[] p) {
        for (char c : p) {
            if (c == '_') return false;
        }
        return true;
    }

    public static boolean comprobarLetra(char[] s, char[] p, char letraIntroducida) {
        boolean acierto = false;
        for (int i = 0; i < s.length; i++) {
            if (normalizarVocal(s[i]) == letraIntroducida) {
                p[i] = s[i];
                acierto = true;
            }
        }
        return acierto;
    }

    private static char normalizarVocal(char c) {
        switch (c) {
            case 'Á': return 'A';
            case 'É': return 'E';
            case 'Í': return 'I';
            case 'Ó': return 'O';
            case 'Ú': return 'U';
            default: return c;
        }
    }

    private void actualizarTextoProgreso() {
        if (progreso != null) {
            lblPalabra.setText(formatearFraseHTML(juegoTerminado && fallos >= MAX_FALLOS ? secreta : progreso));
        }
    }

    private String formatearFraseHTML(char[] array) {
        String[] palabras = new String(array).split(" ");
        StringBuilder html = new StringBuilder("<html><div style='text-align: center; line-height: 1.6;'>");

        for (int w = 0; w < palabras.length; w++) {
            html.append("<span style='white-space: nowrap;'>");
            char[] letras = palabras[w].toCharArray();
            for (int i = 0; i < letras.length; i++) {
                html.append(letras[i]);
                if (i < letras.length - 1) {
                    html.append("&nbsp;");
                }
            }
            html.append("</span>");

            if (w < palabras.length - 1) {
                html.append("&nbsp;&nbsp;&nbsp;&nbsp; ");
            }
        }

        html.append("</div></html>");
        return html.toString();
    }

    private void desactivarTeclado() {
        for (JButton btn : botonesTeclado.values()) {
            btn.setEnabled(false);
        }
    }

    private void configurarTecladoYRedimension() {
        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char tecla = normalizarVocal(Character.toUpperCase(e.getKeyChar()));
                if (botonesTeclado.containsKey(tecla)) {
                    procesarIntento(tecla);
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_F11) {
                    alternarPantallaCompleta();
                } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE && esPantallaCompleta) {
                    alternarPantallaCompleta();
                }
            }
        });

        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ajustarFuentesSegunTamano();
            }
        });
    }

    // --- LIENZO ESCALABLE: 10 PASOS PROGRESIVOS (ESTRUCTURA + MUÑECO) ---
    private class PanelDibujo extends JPanel {
        public PanelDibujo() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 2));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            double escalaX = getWidth() / 300.0;
            double escalaY = getHeight() / 300.0;
            double escala = Math.min(escalaX, escalaY);

            int offsetX = (int) ((getWidth() - 300 * escala) / 2);
            int offsetY = (int) ((getHeight() - 300 * escala) / 2);

            g2.translate(offsetX, offsetY);
            g2.scale(escala, escala);
            g2.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            // --- ESTRUCTURA DE LA HORCA (Fallos 1 al 4) ---
            g2.setColor(new Color(71, 85, 105));
            if (fallos >= 1) g2.drawLine(45, 260, 175, 260);  // 1. Base
            if (fallos >= 2) g2.drawLine(90, 260, 90, 40);    // 2. Poste vertical
            if (fallos >= 3) {
                g2.drawLine(90, 40, 200, 40);                 // 3. Travesaño superior
                g2.drawLine(90, 75, 125, 40);                 //    Escuadra de refuerzo
            }
            if (fallos >= 4) {
                g2.setColor(new Color(180, 130, 70));         // Color cuerda
                g2.drawLine(200, 40, 200, 75);                // 4. Cuerda
            }

            // --- MUÑECO AHORCADO (Fallos 5 al 10) ---
            g2.setColor(new Color(220, 38, 38));
            if (fallos >= 5) g2.drawOval(175, 75, 50, 50);     // 5. Cabeza
            if (fallos >= 6) g2.drawLine(200, 125, 200, 195);  // 6. Tronco
            if (fallos >= 7) g2.drawLine(200, 140, 165, 175);  // 7. Brazo izquierdo
            if (fallos >= 8) g2.drawLine(200, 140, 235, 175);  // 8. Brazo derecho
            if (fallos >= 9) g2.drawLine(200, 195, 170, 240);  // 9. Pierna izquierda
            if (fallos >= 10) {
                g2.drawLine(200, 195, 230, 240);               // 10. Pierna derecha
                // Ojos en X al completar los 10 fallos
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawLine(188, 92, 196, 100);
                g2.drawLine(196, 92, 188, 100);
                g2.drawLine(204, 92, 212, 100);
                g2.drawLine(212, 92, 204, 100);
            }
        }
    }

    // --- MOTOR DE EFECTOS DE SONIDO SINTETIZADOS ---
    private static class Sonido {
        public static void reproducirClic() {
            tocarNotas(new int[]{800}, 40);
        }

        public static void reproducirAcierto() {
            tocarNotas(new int[]{523, 659, 784}, 70);
        }

        public static void reproducirFallo() {
            tocarNotas(new int[]{220, 165}, 120);
        }

        public static void reproducirVictoria() {
            tocarNotas(new int[]{523, 659, 784, 1046, 784, 1046}, 110);
        }

        public static void reproducirDerrota() {
            tocarNotas(new int[]{300, 270, 240, 180}, 180);
        }

        private static void tocarNotas(int[] frecuencias, int duracionMs) {
            new Thread(() -> {
                try {
                    float sampleRate = 44100;
                    AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
                    SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
                    sdl.open(af);
                    sdl.start();

                    for (int freq : frecuencias) {
                        int numSamples = (int) ((duracionMs / 1000.0) * sampleRate);
                        byte[] buf = new byte[numSamples];
                        for (int i = 0; i < numSamples; i++) {
                            double angle = i / (sampleRate / freq) * 2.0 * Math.PI;
                            double volumen = Math.min(1.0, (numSamples - i) / (sampleRate * 0.02));
                            buf[i] = (byte) (Math.sin(angle) * 80 * volumen);
                        }
                        sdl.write(buf, 0, buf.length);
                    }
                    sdl.drain();
                    sdl.close();
                } catch (Exception ignored) {}
            }).start();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JuegoAhorcado_version_visual ventana = new JuegoAhorcado_version_visual();
            ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
            ventana.setVisible(true);
        });
    }
}