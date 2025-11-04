package ventana;

import controlador.Controlador;
import modelo.Disparo;
import modelo.Nave;
import modelo.Tronera;
import modelo.Enemigo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class VentanaJuego extends JFrame implements KeyListener {

    private Controlador ctrl;
    private JuegoPanel panel;

    public VentanaJuego() {
        ctrl = Controlador.getInstancia();

        setTitle("Space Invaders (POO)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        panel = new JuegoPanel(ctrl);
        add(panel);

        addKeyListener(this);
        setVisible(true);
     // Timer que se ejecuta cada 50 ms (20 veces por segundo)
        Timer timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ctrl.actualizar();   // mover disparos hacia arriba
                panel.repaint();     // redibujar todo
            }
        });
        timer.start();

    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new VentanaJuego();
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) ctrl.moverNaveIzquierda();
        if (code == KeyEvent.VK_RIGHT) ctrl.moverNaveDerecha();
        if (code == KeyEvent.VK_SPACE) ctrl.disparar();
    }
}

// ----------------------------
// Panel donde realmente se dibuja
// ----------------------------
class JuegoPanel extends JPanel {
    private Controlador ctrl;

    public JuegoPanel(Controlador ctrl) {
        this.ctrl = ctrl;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Nave nave = ctrl.getNave();
        ArrayList<Disparo> disparos = ctrl.getDisparos();

        // dibujar fondo
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // dibujar nave
        g.setColor(Color.GREEN);
        g.fillRect(nave.getX(), nave.getY(), 50, 20);

        // dibujar disparos
        g.setColor(Color.RED);
        for (Disparo d : disparos)
            g.fillRect(d.getX(), d.getY(), 4, 10);

        /// dibujar enemigos
        g.setColor(Color.CYAN);
        for (Enemigo e : ctrl.getEnemigos()) {
            g.fillRect(e.getX(), e.getY(), e.getAncho(), e.getAlto());
        }

        // dibujar troneras
        for (Tronera t : ctrl.getTroneras()) {
            if (!t.estaDestruida()) {
                // Color según vida (verde si está sana, rojo si está dañada)
                int vidaPorcentaje = (int) t.getVida();
                Color colorTronera = new Color(vidaPorcentaje * 2, 255 - (vidaPorcentaje / 2), 0);
                g.setColor(colorTronera);
                g.fillRect(t.getX(), t.getY(), t.getAncho(), t.getAlto());
            }
}
        // texto
        g.setColor(Color.WHITE);
        g.drawString("← → para moverte | ESPACIO para disparar", 10, 20);
    }
}