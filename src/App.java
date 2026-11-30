import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.*;

public class App {
    public static Color pixelColor = new Color(255,255,0);
    public static int size = 16;
    public static int penSize = 1;
    public static penType type = penType.Pen;
    public static ArrayList<ArrayList<Color>> art = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame();
        JSlider colorSlider = new JSlider();
        JSlider brightnessSlider = new JSlider();
        JSlider saturationSlider = new JSlider();
        JLabel hueLabel = new JLabel("H");
        JLabel saturationLabel = new JLabel("S");
        JLabel brightnessLabel = new JLabel("V");
        JTextField sizeField = new JTextField("16");
        JLabel sizeError = new JLabel("Invalid input");
        JLabel sizeLabel = new JLabel("Size:");
        JButton penButton = new JButton("Eraser");
        JLabel penSizeLabel = new JLabel("Pen size: ");
        JTextField penSizeField = new JTextField("1");
        JLabel penSizeError = new JLabel("Invalid input");
        JPanel panel = new JPanel() {
            @Override 
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(255,255,255));
                g.fillRect(0, 0, 512, 512);
                for (int i = 0; i < art.size(); i++) {
                    for (int j = 0; j < art.get(i).size(); j++) {
                        if (art.get(i).get(j) != null) {
                            g.setColor(art.get(i).get(j));
                            g.fillRect(i*512/size,j*512/size,512/size,512/size);
                        }
                    }
                }
            }
        };
        JPanel color = new JPanel() {
            @Override 
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                double red = 0;
                double blue = 0;
                double green = 0;
                double colorValue = colorSlider.getValue();
                double brightnessValue = brightnessSlider.getValue();
                double saturationValue = saturationSlider.getValue();
                if (colorValue <= 16) {
                    red = 255;
                    green = colorValue/16*255;
                } else if (colorValue <= 33) {
                    red = (16-(colorValue-17))/16*255;
                    green = 255;
                } else if (colorValue <= 50) {
                    blue = (colorValue-34)/16*255;
                    green = 255;
                } else if (colorValue <= 66) {
                    green = (16-(colorValue-50))/16*255;
                    blue = 255;
                } else if (colorValue <= 83) {
                    blue = 255;
                    red = (colorValue-67)/16*255;
                } else if (colorValue <= 100) {
                    blue = (16-(colorValue-84))/16*255;
                    red = 255;
                }
                red+=saturationValue/100*(255-red);
                green+=saturationValue/100*(255-green);
                blue+=saturationValue/100*(255-blue);
                red*=brightnessValue/100;
                green*=brightnessValue/100;
                blue*=brightnessValue/100;
                pixelColor = new Color((int) red,(int) green,(int) blue);
                g.setColor(pixelColor);
                g.fillRect(0, 0, 256, 130);
            }
        }; 

        for (int i = 0; i < 16; i++) {        
            ArrayList<Color> list = new ArrayList<>();
            for (int j = 0; j < 16; j++) {
                list.add(null);
            }
            art.add(list);
        }

        panel.setSize(513, 512);
        panel.setLocation(0, 0);

        color.setSize(256,130);
        color.setLocation(512,0);

        colorSlider.setSize(200,20);
        colorSlider.setLocation(540,140);
        colorSlider.setValue(0);

        brightnessSlider.setSize(200,20);
        brightnessSlider.setLocation(540,170);
        brightnessSlider.setValue(100);

        saturationSlider.setSize(200,20);
        saturationSlider.setLocation(540,200);
        saturationSlider.setValue(0);

        hueLabel.setSize(15,20);
        hueLabel.setLocation(520, 140);

        saturationLabel.setSize(15,20);
        saturationLabel.setLocation(520, 200);

        brightnessLabel.setSize(15,20);
        brightnessLabel.setLocation(520, 170);

        sizeLabel.setSize(30,20);
        sizeLabel.setLocation(520,250);

        sizeField.setSize(40,20);
        sizeField.setLocation(555,250);

        sizeError.setSize(140,20);
        sizeError.setLocation(600,250);
        sizeError.setForeground(new Color(200,0,0));
        sizeError.setVisible(false);

        penButton.setSize(50,20);
        penButton.setLocation(520,280);
        penButton.setMargin(new Insets(0, 0, 0, 0));

        penSizeLabel.setSize(60,20);
        penSizeLabel.setLocation(575,280);

        penSizeField.setSize(30,20);
        penSizeField.setLocation(630,280);
        
        penSizeError.setSize(80,20);
        penSizeError.setLocation(665,280);
        penSizeError.setForeground(new Color(200,0,0));
        penSizeError.setVisible(false);

        frame.setLayout(null);
        frame.add(panel);
        frame.add(color);
        frame.add(colorSlider);
        frame.add(brightnessSlider);
        frame.add(saturationSlider);
        frame.add(saturationLabel);
        frame.add(hueLabel);
        frame.add(brightnessLabel);
        frame.add(sizeLabel);
        frame.add(sizeField);
        frame.add(sizeError);
        frame.add(penButton);
        frame.add(penSizeError);
        frame.add(penSizeLabel);
        frame.add(penSizeField);
        frame.setSize(768, 549);
        frame.setVisible(true);

        colorSlider.addChangeListener((ChangeEvent e) -> {
            color.repaint();
        });
        brightnessSlider.addChangeListener((ChangeEvent e) -> {
            color.repaint();
        });
        saturationSlider.addChangeListener((ChangeEvent e) -> {
            color.repaint();
        });
        sizeField.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void changedUpdate(DocumentEvent e) {}

            @Override
            public void insertUpdate(DocumentEvent e) {
                sizeField.addKeyListener(new KeyListener() {

                    @Override
                    public void keyPressed(KeyEvent event) {
                        if (event.getKeyCode()==KeyEvent.VK_ENTER) {
                            textChanged();
                        }
                    }

                    @Override
                    public void keyReleased(KeyEvent event) {}

                    @Override
                    public void keyTyped(KeyEvent event) {} 
                });
            }

            @Override
            public void removeUpdate(DocumentEvent e) {}

            private void textChanged() {
                String text = sizeField.getText();
                try {
                    int number = Integer.parseInt(text);
                    System.out.println(number);
                    if (isPowerOfTwo(number) && number <= 512) {
                        sizeError.setVisible(false);
                        size = number;
                        if (art.size() < size) {
                            for (int i = 0; i < art.size(); i++) {
                                while (art.get(i).size() < size) {
                                    art.get(i).add(null);
                                }
                            }
                            while (art.size() < size) {
                                ArrayList<Color> list = new ArrayList<>();
                                for (int i = 0; i < size; i++) {
                                    list.add(null);
                                }
                                art.add(list);
                            }
                        } else if (art.size() > size) {
                            for (int i = 0; i < art.size(); i++) {
                                while (art.get(i).size()>size) {
                                    art.get(i).removeLast();
                                }
                            }
                            while (art.size() > size) {
                                art.removeLast();
                            }
                        }
                    } else {
                        sizeError.setVisible(true);
                    }
                } catch (NumberFormatException ex) {
                    sizeError.setVisible(true);
                }
                panel.repaint();
            }
        });
        penSizeField.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void changedUpdate(DocumentEvent e) {}

            @Override
            public void insertUpdate(DocumentEvent e) {
                penSizeField.addKeyListener(new KeyListener() {

                    @Override
                    public void keyPressed(KeyEvent event) {
                        if (event.getKeyCode()==KeyEvent.VK_ENTER) {
                            textChanged();
                        }
                    }

                    @Override
                    public void keyReleased(KeyEvent event) {}

                    @Override
                    public void keyTyped(KeyEvent event) {} 
                });
            }

            @Override
            public void removeUpdate(DocumentEvent e) {}

            private void textChanged() {
                String text = penSizeField.getText();
                try {
                    penSize = Integer.parseInt(text);
                    penSizeError.setVisible(false);
                } catch (NumberFormatException ex) {
                    penSizeError.setVisible(true);
                }
            }
        });
        panel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX()/(512/size);
                int y = e.getY()/(512/size);
                ArrayList<Color> list = art.get(x);
                if (type == penType.Pen) {
                    list.set(y,pixelColor);
                } else if (type == penType.Eraser) {
                    list.set(y,null);
                }
                panel.repaint();
            }

            @Override
            public void mouseEntered(MouseEvent e) {}

            @Override
            public void mouseExited(MouseEvent e) {}

            @Override
            public void mousePressed(MouseEvent e) {}

            @Override
            public void mouseReleased(MouseEvent e) {}
            
        });
        penButton.addActionListener((ActionEvent e) -> {
            if (type == penType.Eraser) {
                type = penType.Pen;
                penButton.setText("Eraser");
            } else if (type == penType.Pen) {
                type = penType.Eraser;
                penButton.setText("Pen");
            }
        });
    }
    public static boolean isPowerOfTwo(int num) {
        double number = num;
        while (!(number <= 1)) {
            number/=2;
        }
        return (number==1);
    }
}
