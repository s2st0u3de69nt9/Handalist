import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Menu extends JPanel implements ActionListener
{
    //przyciski menu
    private JButton exitButton;
    private JButton newGameButton;
    private JButton settingsButton;

    //referencja okna gry
    private GameWindow gameWindow;

    //layout i elementy menu glownego
    public Menu(GameWindow gameWindow)
    {
        this.gameWindow = gameWindow;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8, 86, 0));

        JPanel menuPanel = new JPanel();

        menuPanel.setPreferredSize(new Dimension(460, 400));
        menuPanel.setLayout(new GridLayout(6, 1, 0, 10));
        menuPanel.setBackground(new Color(62, 43, 0));

        JLabel theLabel = new JLabel("The");
        theLabel.setHorizontalAlignment(JLabel.CENTER);
        theLabel.setForeground(Color.WHITE);
        theLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));

        JLabel handalistLabel = new JLabel("Handalist");
        handalistLabel.setHorizontalAlignment(JLabel.CENTER);
        handalistLabel.setForeground(Color.WHITE);
        handalistLabel.setFont(new Font("Times New Roman", Font.BOLD, 48));

        newGameButton = new JButton("Rozpocznij grę");

        JButton trainingButton = new JButton("Tryb treningowy");

        settingsButton = new JButton("Ustawienia");

        exitButton = new JButton("Wyjdź");

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);

        newGameButton.setFont(buttonFont);
        trainingButton.setFont(buttonFont);
        settingsButton.setFont(buttonFont);
        exitButton.setFont(buttonFont);

        menuPanel.add(theLabel);
        menuPanel.add(handalistLabel);
        menuPanel.add(newGameButton);
        menuPanel.add(trainingButton);
        menuPanel.add(settingsButton);
        menuPanel.add(exitButton);

        add(menuPanel);

        //przypisanie zdarzeń do przycisku
        exitButton.addActionListener(this);
        newGameButton.addActionListener(this);
        settingsButton.addActionListener(this);
    }

    //obsługa menu
    public void actionPerformed(ActionEvent event)
    {
        if (event.getSource() == exitButton)
        {
            System.exit(0);
        }

        if (event.getSource() == newGameButton)
        {
            gameWindow.showPlayerCount();
        }

        if (event.getSource() == settingsButton)
        {
            gameWindow.showSettings();
        }
    }
}
