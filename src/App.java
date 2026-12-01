import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.*;

public class App {
    public static ArrayList<ArrayList<Color>> art = new ArrayList<>();
    public static JPanel panel;
    public static Color pixelColor = new Color(255,255,0);
    public static penType type = penType.Pen;
    public static boolean mousePressed = false;
    public static boolean mouseInBounds = false;
    public static int size = 16;
    public static int penSize = 1;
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
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        panel = new JPanel() {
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
        
        save.setSize(40,20);
        save.setLocation(577,480);
        save.setMargin(new Insets(0, 0, 0, 0));

        load.setSize(40,20);
        load.setLocation(663,480);
        load.setMargin(new Insets(0, 0, 0, 0));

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
        frame.add(load);
        frame.add(save);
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
            public void mouseClicked(MouseEvent e) {}

            @Override
            public void mouseEntered(MouseEvent e) {
                mouseInBounds = true;
            }

            @Override
            public void mouseExited(MouseEvent e) {
                mouseInBounds = false;
            }

            @Override
            public void mousePressed(MouseEvent e) {
                mousePressed = true;
                mouseHeld(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                mousePressed = false;
            }
            
        }); 
        panel.addMouseMotionListener(new MouseMotionListener() {

            @Override
            public void mouseDragged(MouseEvent e) {
                if (mouseInBounds) {
                    mouseHeld(e);
                }
            }

            @Override
            public void mouseMoved(MouseEvent e) {}
            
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
        save.addActionListener((ActionEvent e) -> {
            save();
        });
        load.addActionListener((ActionEvent e) -> {
            load(new File("hello"));
        });
    }
    public static boolean isPowerOfTwo(int num) {
        double number = num;
        while (!(number <= 1)) {
            number/=2;
        }
        return (number==1);
    }
    public static void mouseHeld(MouseEvent e) {
        int x = e.getX()/(512/size);
        int y = e.getY()/(512/size);
        if (type == penType.Pen) {
            for (int i = 0; i < penSize; i++) {
                for (int j = 0; j < penSize; j++) {
                    if (x+i<art.size()&&y+j<art.get(x+i).size()) {
                        art.get(x+i).set(y+j,pixelColor);
                    }
                }
            }
        } else if (type == penType.Eraser) {
            for (int i = 0; i < penSize; i++) {
                for (int j = 0; j < penSize; j++) {
                    if (x+i<art.size()&&y+j<art.get(x+i).size()) {
                        art.get(x+i).set(y+j,null);
                    }
                }
            }
        }
        panel.repaint();
    }
    public static void save() {
        JFrame saveFrame = new JFrame();
        JLabel label = new JLabel("Name");
        JCheckBox png = new JCheckBox("png",true);
        JCheckBox txt = new JCheckBox("Loadable txt",false);
        JLabel impliedURL = new JLabel(".png");
        JTextField nameField = new JTextField();
        JButton save = new JButton("Save");

        label.setSize(40,20);
        label.setLocation(180,30);

        nameField.setSize(160,20);
        nameField.setLocation(120,60);

        impliedURL.setSize(30,20);
        impliedURL.setLocation(130,0);

        png.setSize(90,20);
        png.setLocation(120,100);

        txt.setSize(140,20);
        txt.setLocation(120,130);

        save.setSize(60,20);
        save.setLocation(170, 200);
        save.setMargin(new Insets(0, 0, 0, 0));

        saveFrame.setLayout(null);
        saveFrame.add(label);
        saveFrame.add(nameField);
        nameField.add(impliedURL);
        saveFrame.add(png);
        saveFrame.add(txt);
        saveFrame.add(save);
        saveFrame.setSize(400,300);
        saveFrame.setVisible(true);

        png.addItemListener((ItemEvent e) -> {
            if (!png.isSelected()) {
                txt.setSelected(true);
                impliedURL.setText(".txt");
            } else {
                txt.setSelected(false);
                impliedURL.setText(".png");
            }
        });
        txt.addItemListener((ItemEvent e) -> {
            if (!txt.isSelected()) {
                png.setSelected(true);
                impliedURL.setText(".png");
            } else {
                png.setSelected(false);
                impliedURL.setText(".txt");
            }
        });
        save.addActionListener((ActionEvent e) -> {
            if (png.isSelected()) {
                saveAsPNG(nameField.getText());
            } else if (txt.isSelected()) {
                saveAsTXT(nameField.getText());
            }
            saveFrame.setVisible(false);
        });
    }
    public static void saveAsPNG(String str) {
        BufferedImage img = new BufferedImage(512, 512, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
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
        File file = new File(str + ".png");
        try { 
            ImageIO.write(img,"PNG",file);
        } catch (IOException e) {
        }
    }
    public static void saveAsTXT(String str) {
        try {
            File file = new File(str + ".txt");
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(size+" ");
                for (int i = 0; i < size; i++) {
                    for (int j = 0; j < size; j++) {
                        if (art.get(i).get(j) == null) {
                            writer.write("n");
                        } else {
                            if (art.get(i).get(j).getRed() < 16) {
                                writer.write("0");
                            }
                            writer.write(Integer.toHexString(art.get(i).get(j).getRed()));
                            if (art.get(i).get(j).getGreen() < 16) {
                                writer.write("0");
                            }
                            writer.write(Integer.toHexString(art.get(i).get(j).getBlue()));
                            if (art.get(i).get(j).getBlue() < 16) {
                                writer.write("0");
                            }
                            writer.write(Integer.toHexString(art.get(i).get(j).getGreen()));
                        }
                    }
                }
            }
        } catch (IOException e) {
        }
    }
    public static void load(File file) {
        int number = 16;
        try (Scanner scanner = new Scanner(file)) {
            number = scanner.nextInt();
        } catch (FileNotFoundException e) {}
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
    }
 }
