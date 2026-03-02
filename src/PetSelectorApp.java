import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetSelectorApp extends JFrame {

    private JRadioButton bird, cat, dog, rabbit, pig;
    private JLabel imageLabel;

    public PetSelectorApp() {

        setTitle("Pet Selector App");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel for radio buttons
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1));

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Button Group (VERY IMPORTANT)
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        radioPanel.add(bird);
        radioPanel.add(cat);
        radioPanel.add(dog);
        radioPanel.add(rabbit);
        radioPanel.add(pig);

        add(radioPanel, BorderLayout.WEST);

        // Image Label
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Action Listener
        ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (bird.isSelected()) {
                    showPet("Bird", "/images/bird.jpg");
                } 
                else if (cat.isSelected()) {
                    showPet("Cat", "/images/cat.jpg");
                } 
                else if (dog.isSelected()) {
                    showPet("Dog", "/images/dog.jpg");
                } 
                else if (rabbit.isSelected()) {
                    showPet("Rabbit", "/images/rabbit.jpg");
                } 
                else if (pig.isSelected()) {
                    showPet("Pig", "/images/pig.jpg");
                }
            }
        };

        bird.addActionListener(listener);
        cat.addActionListener(listener);
        dog.addActionListener(listener);
        rabbit.addActionListener(listener);
        pig.addActionListener(listener);
    }

    // Method to show image and message
    private void showPet(String name, String imagePath) {
        imageLabel.setIcon(new ImageIcon(getClass().getResource(imagePath)));
        JOptionPane.showMessageDialog(this, "You selected " + name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PetSelectorApp().setVisible(true);
        });
    }
}