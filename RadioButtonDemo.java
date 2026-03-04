import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    ButtonGroup group;
    JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("RadioButtonDemo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1));

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        add(leftPanel, BorderLayout.WEST);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        String selectedPet = "";
        String imagePath = "";

        if (bird.isSelected()) {
            selectedPet = "Bird";
            imagePath = "images/bird.jpg";
        } else if (cat.isSelected()) {
            selectedPet = "Cat";
            imagePath = "images/cat.jpg";
        } else if (dog.isSelected()) {
            selectedPet = "Dog";
            imagePath = "images/dog.jpg";
        } else if (rabbit.isSelected()) {
            selectedPet = "Rabbit";
            imagePath = "images/rabbit.jpg";
        } else if (pig.isSelected()) {
            selectedPet = "Pig";
            imagePath = "images/pig.jpg";
        }

        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this, "You selected: " + selectedPet);
    }

    public static void main(String[] args) {
        new RadioButtonDemo().setVisible(true);
    }
}