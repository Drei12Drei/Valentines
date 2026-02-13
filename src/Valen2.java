import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.File;
import javax.sound.sampled.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class Valen2 {
    
    static final String RECIPIENT_NAME = "Anica"; 
    static final String YOUR_NAME = "Andrei";
  

    static Font dreamingFont = new Font("Georgia", Font.ITALIC, 24);
    static final int FINAL_STAGE = 28; 

    public static void main(String[] args) {
        System.setProperty("sun.java2d.noddraw", "true");
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> showWindow(0));
    }

    private static void playChime() {
        try {
            File soundFile = new File("chime.wav");
            if (soundFile.exists()) {
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);
                clip.start();
            }
        } catch (Exception e) { }
    }

    public static void showWindow(int stage) {
        JFrame frame = new JFrame();
        frame.setSize(750, 480);
        frame.setUndecorated(true);
        frame.setBackground(new Color(0, 0, 0, 0));
        frame.setOpacity(0.0f);

        Color bgColor = (stage % 2 != 0) ? new Color(255, 240, 245) : new Color(255, 225, 235);
        if (stage == 0) bgColor = new Color(255, 192, 203);

        AnimationPanel contentPane = new AnimationPanel(bgColor, new Color(219, 112, 147), stage == 0);
        contentPane.setLayout(null);
        frame.setContentPane(contentPane);

        if (stage == 0) {
            JButton heartBtn = new JButton("❤");
            heartBtn.setFont(new Font("Serif", Font.BOLD, 45));
            heartBtn.setBounds(335, 190, 80, 80);
            heartBtn.setContentAreaFilled(false);
            heartBtn.setBorderPainted(false);
            heartBtn.setFocusPainted(false);
            heartBtn.setForeground(new Color(220, 20, 60));
            heartBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            Timer beat = new Timer(50, e -> {
                double scale = 1.0 + 0.15 * Math.sin(System.currentTimeMillis() / 150.0);
                heartBtn.setFont(new Font("Serif", Font.BOLD, (int)(45 * scale)));
            });
            beat.start();

            heartBtn.addActionListener(e -> {
                beat.stop();
                heartBtn.setVisible(false);
                playChime();
                contentPane.startOpeningAnimation(() -> fadeOutAndNext(frame, 0));
            });
            contentPane.add(heartBtn);
        } else {
            JTextPane textPane = new JTextPane();
            textPane.setText(getMessage(stage));
            textPane.setEditable(false);
            textPane.setOpaque(false);
            textPane.setFont(dreamingFont);
            textPane.setForeground(new Color(70, 70, 70));
            StyledDocument doc = textPane.getStyledDocument();
            SimpleAttributeSet center = new SimpleAttributeSet();
            StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
            doc.setParagraphAttributes(0, doc.getLength(), center, false);
            textPane.setBounds(100, 140, 550, 180);
            contentPane.add(textPane);

            JButton nextBtn = new JButton(stage < FINAL_STAGE - 1 ? "Next ♡" : "Close ♡");
            nextBtn.setBounds(315, 360, 120, 45);
            nextBtn.setBackground(new Color(219, 112, 147));
            nextBtn.setForeground(Color.WHITE);
            nextBtn.setFocusPainted(false);
            nextBtn.setBorder(BorderFactory.createEmptyBorder());
            nextBtn.addActionListener(e -> {
                playChime();
                if (stage < FINAL_STAGE - 1) fadeOutAndNext(frame, stage);
                else slowFadeOutAndExit(frame);
            });
            contentPane.add(nextBtn);
        }

        FrameDragListener dragListener = new FrameDragListener(frame);
        frame.addMouseListener(dragListener);
        frame.addMouseMotionListener(dragListener);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        fadeIn(frame);
    }

    private static void fadeIn(JFrame frame) {
        Timer timer = new Timer(30, null);
        timer.addActionListener(e -> {
            float op = frame.getOpacity();
            if (op < 0.97f) frame.setOpacity(op + 0.03f);
            else { frame.setOpacity(1.0f); ((Timer)e.getSource()).stop(); }
        });
        timer.start();
    }

    private static void fadeOutAndNext(JFrame frame, int stage) {
        Timer timer = new Timer(30, null);
        timer.addActionListener(e -> {
            float op = frame.getOpacity();
            if (op > 0.03f) frame.setOpacity(op - 0.03f);
            else {
                ((Timer)e.getSource()).stop();
                frame.dispose();
                showWindow(stage + 1);
            }
        });
        timer.start();
    }

    private static void slowFadeOutAndExit(JFrame frame) {
        Timer timer = new Timer(40, null);
        timer.addActionListener(e -> {
            float op = frame.getOpacity();
            if (op > 0.02f) frame.setOpacity(op - 0.02f);
            else System.exit(0);
        });
        timer.start();
    }

    private static String getMessage(int stage) {
        String[] messages = { "", 
            "Dear Anica, I have something to tell you.", 
            "In a world full of people, my eyes always find you.", 
            "You make the simplest of things somehow special.", 
            "I love the way you laugh and the way you see the world.",  
            "I'm so incredibly lucky to have met you in my life.", 
            "To show me how wonderful love is, how everything is beautiful if I just take it gently and slowly... You made me realize so much. ", 
            "You showed me everything softens with the simple trust in fate, and not everything should be forced.", 
            "You made me smile, you made my heart flutter. And the most obvious -- you made me fall in love with you.",
            "I never expected that I would fall for you.",
            "Me? A person who never cared?",
            "But I guess God really knows how to pull the strings of someone.",
            "You make me happy",
            "You make me smile",
            "You make everything worth the while.",
            "Shall I ever falter and waste a precious flower like you?",
            "Only a fool would.",
            "And I admit, I am the fool",
            "The fool who is willing to risk it all just to prove his love to a certain special someone",
            "Shall the moon show present in the next starry sky.",
            "You shall know the answer to what really is to come.",
            "For I am willing to dirty my hands",
            "To find even in the widest of the ocean",
            "Or to even allow my mind to always think about you.",
            "Anica, wether this proper valentines is a success or not",
            "I will love you.",
            "Always and forever.", 
            "Happy Valentine's Day!\n\n♡ With Love, Andrei ♡" 
        };
        return stage < messages.length ? messages[stage] : "♡";
    }

    static class AnimationPanel extends JPanel {
        private final List<BackgroundElement> elements = new CopyOnWriteArrayList<>();
        private final List<Sparkle> sparkles = new ArrayList<>();
        private final Random random = new Random();
        private final Color bgColor, accentColor;
        private final boolean isEnvelope;
        private int letterY = 480; 
        private boolean isOpening = false;

        public AnimationPanel(Color bg, Color accent, boolean isEnv) {
            this.bgColor = bg; this.accentColor = accent; this.isEnvelope = isEnv;
            setOpaque(false);
            for(int i = 0; i < 40; i++) sparkles.add(new Sparkle(750, 480));
            new Timer(20, e -> {
                if (random.nextInt(100) < 15) elements.add(spawnElement());
                elements.removeIf(el -> el.y < -60);
                for(BackgroundElement el : elements) el.update();
                for(Sparkle s : sparkles) s.update();
                repaint();
                Toolkit.getDefaultToolkit().sync();
            }).start();
        }

        public void startOpeningAnimation(Runnable onComplete) {
            isOpening = true;
            Timer slide = new Timer(15, null);
            slide.addActionListener(e -> {
                if (letterY > 40) {
                    letterY -= 10;
                } else {
                    ((Timer)e.getSource()).stop();
                    onComplete.run();
                }
            });
            slide.start();
        }

        private BackgroundElement spawnElement() {
            int choice = random.nextInt(3);
            if (choice == 0) return new Heart(750, 480, accentColor);
            if (choice == 1) return new Petal(750, 480);
            return new Bubble(750, 480);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setComposite(AlphaComposite.Clear);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setComposite(AlphaComposite.SrcOver);

            g2.setColor(bgColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40));

            if (isEnvelope) {
                if (isOpening) {
                    g2.setColor(Color.WHITE);
                    g2.fill(new RoundRectangle2D.Double(60, letterY, 630, 400, 20, 20));
                }
                g2.setColor(new Color(255, 105, 180, 220));
                Path2D body = new Path2D.Double();
                body.moveTo(0, 480); body.lineTo(0, 200); body.lineTo(375, 420);
                body.lineTo(750, 200); body.lineTo(750, 480); body.closePath();
                g2.fill(body);
                if (!isOpening) {
                    Path2D flap = new Path2D.Double();
                    flap.moveTo(0, 0); flap.lineTo(375, 230); flap.lineTo(750, 0);
                    g2.fill(flap);
                }
            }

            for (Sparkle s : sparkles) {
                g2.setColor(new Color(255, 255, 255, (int)s.opacity));
                g2.fillOval(s.x, s.y, s.size, s.size);
            }
            for (BackgroundElement el : elements) el.draw(g2);
            g2.dispose();
        }
    }

    abstract static class BackgroundElement {
        float x, y, size, speed, alpha;
        abstract void draw(Graphics2D g2);
        void update() { y -= speed; }
    }

    static class Heart extends BackgroundElement {
        Color color;
        public Heart(int w, int h, Color c) {
            Random r = new Random(); x = r.nextInt(w); y = h + 20; size = r.nextInt(12) + 10;
            speed = r.nextFloat() * 1.8f + 1.2f; alpha = r.nextInt(120) + 60; this.color = c;
        }
        void draw(Graphics2D g2) {
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)alpha));
            double r = size / 2.0;
            Path2D p = new Path2D.Double();
            p.moveTo(x, y + r); p.curveTo(x, y-r/2, x-r*2, y-r/2, x-r*2, y+r);
            p.curveTo(x-r*2, y+r*2, x, y+r*3, x, y+r*4);
            p.curveTo(x, y+r*3, x+r*2, y+r*2, x+r*2, y+r);
            p.curveTo(x+r*2, y-r/2, x, y-r/2, x, y+r); g2.fill(p);
        }
    }

    static class Petal extends BackgroundElement {
        float angle, rot;
        public Petal(int w, int h) {
            Random r = new Random(); x = r.nextInt(w); y = h + 20; size = r.nextInt(10) + 6;
            speed = r.nextFloat() * 1.5f + 1.0f; alpha = r.nextInt(130) + 80;
            angle = r.nextFloat() * 360; rot = r.nextFloat() * 3.0f + 1.0f;
        }
        void draw(Graphics2D g2) {
            g2.setColor(new Color(255, 192, 203, (int)alpha));
            AffineTransform old = g2.getTransform();
            g2.translate(x, y); g2.rotate(Math.toRadians(angle));
            g2.fillOval(0, 0, (int)size, (int)size * 2);
            g2.setTransform(old); angle += rot;
        }
    }

    static class Bubble extends BackgroundElement {
        float swayPoint;
        public Bubble(int w, int h) {
            Random r = new Random(); x = r.nextInt(w); y = h + 20; size = r.nextInt(18) + 6;
            speed = r.nextFloat() * 2.5f + 1.8f; alpha = r.nextInt(70) + 30; swayPoint = r.nextFloat() * 100;
        }
        void draw(Graphics2D g2) {
            x += (float)Math.sin(swayPoint) * 1.5f; swayPoint += 0.05;
            g2.setColor(new Color(255, 255, 255, (int)alpha));
            g2.setStroke(new BasicStroke(1.2f)); g2.drawOval((int)x, (int)y, (int)size, (int)size);
        }
    }

    static class Sparkle {
        int x, y, size; float opacity;
        public Sparkle(int w, int h) {
            Random r = new Random(); x = r.nextInt(w); y = r.nextInt(h);
            size = r.nextInt(3) + 1; opacity = r.nextInt(150) + 50;
        }
        void update() { opacity += (new Random().nextBoolean() ? 2 : -2); if(opacity > 200) opacity = 200; if(opacity < 50) opacity = 50; }
    }

    static class FrameDragListener extends MouseAdapter {
        private final JFrame frame; private Point mouseDownCompCoords = null;
        public FrameDragListener(JFrame frame) { this.frame = frame; }
        public void mousePressed(MouseEvent e) { mouseDownCompCoords = e.getPoint(); }
        public void mouseDragged(MouseEvent e) {
            Point currCoords = e.getLocationOnScreen();
            frame.setLocation(currCoords.x - mouseDownCompCoords.x, currCoords.y - mouseDownCompCoords.y);
        }
    }
}
