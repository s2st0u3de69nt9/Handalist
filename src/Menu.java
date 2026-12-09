import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Menu extends JPanel implements ActionListener
{
    //przyciski menu
    private JButton exitButton;
    private JButton startButton;
    private JButton settingsButton;

    //referencja okna gry
    private GameWindow window;

    //layout i elementy menu glownego
    public Menu(GameWindow window)
    {
        this.window = window;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8,86,0));

        JPanel menu = new JPanel();

        menu.setPreferredSize(new Dimension(460, 400));
        menu.setLayout(new GridLayout(6, 1, 0, 10));
        menu.setBackground(new Color(62,43,0));

        JLabel theLabel = new JLabel("The");
        theLabel.setHorizontalAlignment(JLabel.CENTER);
        theLabel.setForeground(Color.WHITE);
        theLabel.setFont(new Font("Times New Roman", Font.BOLD, 25));

        JLabel handalistLabel = new JLabel("Handalist");
        handalistLabel.setHorizontalAlignment(JLabel.CENTER);
        handalistLabel.setForeground(Color.WHITE);
        handalistLabel.setFont(new Font("Times New Roman", Font.BOLD, 48));

        startButton = new JButton("Rozpocznij grę");

        JButton trainingButton = new JButton("Tryb treningowy");

        settingsButton = new JButton("Ustawienia");

        exitButton = new JButton("Wyjdź");

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);

        startButton.setFont(buttonFont);
        trainingButton.setFont(buttonFont);
        settingsButton.setFont(buttonFont);
        exitButton.setFont(buttonFont);

        menu.add(theLabel);
        menu.add(handalistLabel);
        menu.add(startButton);
        menu.add(trainingButton);
        menu.add(settingsButton);
        menu.add(exitButton);

        add(menu);

        //przypisanie zdarzeń do przycisku
        exitButton.addActionListener(this);
        startButton.addActionListener(this);
        settingsButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == exitButton)
        {
            System.exit(0);
        }

        if (e.getSource() == startButton)
        {
            window.showPlayerCount();
        }

        if (e.getSource() == settingsButton)
        {
            window.showSettings();
        }
    }
}
