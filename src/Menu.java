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

        setLayout(new GridLayout(3, 3));
        setBackground(new Color(8,86,0));

        JPanel menu = new JPanel();

        menu.setLayout(new GridLayout(5, 1, 0, 10));
        menu.setBackground(new Color(62,43,0));

        JLabel title = new JLabel("The Handalist");

        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Times New Roman", Font.BOLD, 32));

        startButton = new JButton("Rozpocznij grę");

        JButton trainingButton = new JButton("Tryb treningowy");

        settingsButton = new JButton("Ustawienia");

        exitButton = new JButton("Wyjdź");

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);

        startButton.setFont(buttonFont);
        trainingButton.setFont(buttonFont);
        settingsButton.setFont(buttonFont);
        exitButton.setFont(buttonFont);

        menu.add(title);
        menu.add(startButton);
        menu.add(trainingButton);
        menu.add(settingsButton);
        menu.add(exitButton);

        for (int i = 0; i < 9; i++)
        {
            if (i == 4)
            {
                add(menu);
            }
            else
            {
                add(new JLabel(""));
            }
        }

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
