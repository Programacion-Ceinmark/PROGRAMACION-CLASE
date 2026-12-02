package sorteo3d;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.Random;

public class MenuVentana extends JFrame {
    private final SoundEngine soundEngine = new SoundEngine();
    private final Timer animTimer;
    private double animTime = 0;

    public MenuVentana() {
        setTitle("SORTEO 3D INTERACTIVO · DEL 1 AL 25");
        setSize(980, 660);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        MenuPanel mainPanel = new MenuPanel();
        setContentPane(mainPanel);

        animTimer = new Timer(16, e -> {
            animTime += 0.025;
            mainPanel.repaint();
        });
        animTimer.start();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                animTimer.stop();
                soundEngine.shutdown();
            }
        });
    }

    private void abrirDado() {
        soundEngine.playUiClick();
        animTimer.stop();
        dispose();
        SwingUtilities.invokeLater(() -> new Dado3DVentana(soundEngine).setVisible(true));
    }

    private void abrirRuleta() {
        soundEngine.playUiClick();
        animTimer.stop();
        dispose();
        SwingUtilities.invokeLater(() -> new Ruleta3DVentana(soundEngine).setVisible(true));
    }

    private class MenuPanel extends JPanel {
        private final double[][] stars = new double[75][4];
        private final Rectangle dadoRect = new Rectangle(95, 200, 360, 370);
        private final Rectangle ruletaRect = new Rectangle(525, 200, 360, 370);
        private boolean hoverDado = false;
        private boolean hoverRuleta = false;

        MenuPanel() {
            Random rnd = new Random();
            for (int i = 0; i < stars.length; i++) {
                stars[i][0] = rnd.nextDouble() * 980;
                stars[i][1] = rnd.nextDouble() * 660;
                stars[i][2] = 0.4 + rnd.nextDouble() * 1.4;
                stars[i][3] = 1.5 + rnd.nextDouble() * 3.0;
            }

            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    boolean hd = dadoRect.contains(e.getPoint());
                    boolean hr = ruletaRect.contains(e.getPoint());
                    hoverDado = hd;
                    hoverRuleta = hr;
                    setCursor((hd || hr) ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR) : Cursor.getDefaultCursor());
                }
            });

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (dadoRect.contains(e.getPoint())) {
                        abrirDado();
                    } else if (ruletaRect.contains(e.getPoint())) {
                        abrirRuleta();
                    }
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            // Fondo radial oscuro futurista-casino
            RadialGradientPaint bg = new RadialGradientPaint(
                    getWidth() / 2f, getHeight() * 0.35f, getWidth() * 0.75f,
                    new float[]{0f, 0.55f, 1f},
                    new Color[]{new Color(28, 22, 62), new Color(14, 12, 32), new Color(6, 6, 16)}
            );
            g2.setPaint(bg);
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Partículas doradas y cian flotantes
            for (double[] s : stars) {
                s[1] -= s[2] * 0.5;
                if (s[1] < -10) s[1] = getHeight() + 10;
                float alpha = (float) (0.3 + 0.5 * Math.abs(Math.sin(animTime + s[0])));
                g2.setColor(new Color(255, 215, 110, (int) (alpha * 180)));
                g2.fillOval((int) s[0], (int) s[1], (int) s[3], (int) s[3]);
            }

            // Título principal con resplandor
            String titulo = "GENERADOR 3D DE NÚMEROS (1 - 25)";
            g2.setFont(new Font("SansSerif", Font.BOLD, 38));
            FontMetrics fm = g2.getFontMetrics();
            int tx = (getWidth() - fm.stringWidth(titulo)) / 2;

            g2.setColor(new Color(255, 195, 0, 75));
            g2.drawString(titulo, tx + 2, 87);
            GradientPaint titleGrad = new GradientPaint(tx, 50, new Color(255, 245, 160), tx, 100, new Color(255, 175, 0));
            g2.setPaint(titleGrad);
            g2.drawString(titulo, tx, 85);

            String sub = "Elige tu experiencia interactiva en 3D con música épica y efectos de sonido";
            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            fm = g2.getFontMetrics();
            g2.setColor(new Color(185, 200, 235));
            g2.drawString(sub, (getWidth() - fm.stringWidth(sub)) / 2, 130);

            // Tarjeta 1: DADO 3D
            drawCard(g2, dadoRect, hoverDado,
                    "DADO 3D",
                    "Haz clic en el dado, mira cómo gira",
                    "con redoble de tambores y fanfarria",
                    new Color(0, 215, 255), new Color(20, 45, 95), true);

            // Tarjeta 2: RULETA 3D
            drawCard(g2, ruletaRect, hoverRuleta,
                    "RULETA 3D",
                    "Ruleta de casino del 1 al 25",
                    "con bola giratoria y sonido real",
                    new Color(255, 190, 40), new Color(85, 20, 40), false);

            g2.dispose();
        }

        private void drawCard(Graphics2D g2, Rectangle rect, boolean hover,
                              String title, String line1, String line2,
                              Color accent, Color darkFill, boolean isDice) {
            int lift = hover ? -10 : 0;
            int x = rect.x;
            int y = rect.y + lift;
            int w = rect.width;
            int h = rect.height;

            // Resplandor exterior
            if (hover) {
                g2.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 65));
                g2.fill(new RoundRectangle2D.Double(x - 10, y - 10, w + 20, h + 20, 34, 34));
            }

            // Fondo de la tarjeta
            GradientPaint cardBg = new GradientPaint(x, y, darkFill, x, y + h, new Color(15, 16, 30));
            g2.setPaint(cardBg);
            g2.fill(new RoundRectangle2D.Double(x, y, w, h, 26, 26));

            // Borde brillante
            g2.setStroke(new BasicStroke(hover ? 3.5f : 2.0f));
            g2.setColor(hover ? accent : new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 130));
            g2.draw(new RoundRectangle2D.Double(x, y, w, h, 26, 26));

            // Previsualización 3D animada
            if (isDice) {
                drawMini3DCube(g2, x + w / 2, y + 125, hover ? 56 : 48, accent);
            } else {
                drawMini3DRoulette(g2, x + w / 2, y + 125, hover ? 74 : 66);
            }

            // Textos de la tarjeta
            g2.setFont(new Font("SansSerif", Font.BOLD, 28));
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(Color.WHITE);
            g2.drawString(title, x + (w - fm.stringWidth(title)) / 2, y + 245);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
            fm = g2.getFontMetrics();
            g2.setColor(new Color(205, 215, 235));
            g2.drawString(line1, x + (w - fm.stringWidth(line1)) / 2, y + 278);
            g2.drawString(line2, x + (w - fm.stringWidth(line2)) / 2, y + 300);

            // Botón interno
            int bw = 180, bh = 38;
            int bx = x + (w - bw) / 2;
            int by = y + 318;
            g2.setColor(hover ? accent : new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 190));
            g2.fillRoundRect(bx, by, bw, bh, 19, 19);
            g2.setFont(new Font("SansSerif", Font.BOLD, 15));
            fm = g2.getFontMetrics();
            String btnText = "ENTRAR  ▶";
            g2.setColor(new Color(12, 14, 24));
            g2.drawString(btnText, bx + (bw - fm.stringWidth(btnText)) / 2, by + 24);
        }

        private void drawMini3DCube(Graphics2D g2, int cx, int cy, double size, Color accent) {
            double[][] v = {
                {-1, -1, -1}, {1, -1, -1}, {1, 1, -1}, {-1, 1, -1},
                {-1, -1, 1},  {1, -1, 1},  {1, 1, 1},  {-1, 1, 1}
            };
            int[][] edges = {
                {0,1},{1,2},{2,3},{3,0},{4,5},{5,6},{6,7},{7,4},{0,4},{1,5},{2,6},{3,7}
            };
            double ax = animTime * 0.9;
            double ay = animTime * 1.2;
            Point[] p = new Point[8];
            for (int i = 0; i < 8; i++) {
                double x = v[i][0], y = v[i][1], z = v[i][2];
                double y1 = y * Math.cos(ax) - z * Math.sin(ax);
                double z1 = y * Math.sin(ax) + z * Math.cos(ax);
                double x2 = x * Math.cos(ay) + z1 * Math.sin(ay);
                double z2 = -x * Math.sin(ay) + z1 * Math.cos(ay);
                double f = 4.0 / (4.0 + z2);
                p[i] = new Point((int) (cx + x2 * size * f), (int) (cy - y1 * size * f));
            }
            g2.setStroke(new BasicStroke(2.6f));
            g2.setColor(accent);
            for (int[] e : edges) {
                g2.drawLine(p[e[0]].x, p[e[0]].y, p[e[1]].x, p[e[1]].y);
            }
            g2.setFont(new Font("SansSerif", Font.BOLD, 22));
            g2.setColor(Color.WHITE);
            g2.drawString("25", cx - 13, cy + 8);
        }

        private void drawMini3DRoulette(Graphics2D g2, int cx, int cy, double r) {
            int sectors = 12;
            double tilt = 0.68;
            // Base 3D
            g2.setColor(new Color(145, 95, 25));
            g2.fillOval((int) (cx - r - 6), (int) (cy - r * tilt + 4), (int) ((r + 6) * 2), (int) ((r + 6) * 2 * tilt));
            // Sectores giratorios
            for (int i = 0; i < sectors; i++) {
                double a1 = animTime * 1.3 + i * (2 * Math.PI / sectors);
                double a2 = a1 + (2 * Math.PI / sectors);
                int[] xs = {cx, (int) (cx + r * Math.cos(a1)), (int) (cx + r * Math.cos(a2))};
                int[] ys = {cy, (int) (cy + r * Math.sin(a1) * tilt), (int) (cy + r * Math.sin(a2) * tilt)};
                g2.setColor(i == 0 ? new Color(25, 180, 90) : (i % 2 == 0 ? new Color(210, 35, 50) : new Color(30, 32, 42)));
                g2.fillPolygon(xs, ys, 3);
            }
            g2.setColor(new Color(255, 210, 75));
            g2.setStroke(new BasicStroke(3f));
            g2.drawOval((int) (cx - r), (int) (cy - r * tilt), (int) (r * 2), (int) (r * 2 * tilt));
            g2.fillOval(cx - 12, cy - 8, 24, 16);
        }
    }
}