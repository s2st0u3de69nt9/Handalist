import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Menu extends JPanel implements ActionListener
{
    private JButton exitButton;

    public Menu()
    {
        setLayout(new GridLayout(3, 3));
        setBackground(new Color(8,86,0));

        JPanel menu = new JPanel();

        menu.setLayout(new GridLayout(5, 1, 0, 10));
        menu.setBackground(new Color(62,43,0));

        JLabel title = new JLabel("The Handalist");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("TimesRoman", Font.BOLD, 32));

        JButton startButton = new JButton("Rozpocznij grę");

        JButton trainingButton = new JButton("Tryb treningowy");

        JButton settingsButton = new JButton("Ustawienia");

        exitButton = new JButton("Wyjdź");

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
        exitButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == exitButton)
        {
            System.exit(0);
        }
    }
}