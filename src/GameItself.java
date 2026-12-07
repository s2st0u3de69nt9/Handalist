import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameItself extends JPanel implements ActionListener
{
    private GameWindow window;
    private JButton backButton;

    //interfejs rozgrywki
    public GameItself(GameWindow window)
    {
        this.window = window;

        setLayout(new BorderLayout());
        setBackground(new Color(8,86,0));

        JLabel title = new JLabel("Rozgrywka");

        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 32));

        backButton = new JButton("Powrót do menu");

        backButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        backButton.setPreferredSize(new Dimension(250, 45));

        JPanel bottomPanel = new JPanel();

        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 80));
        bottomPanel.setBackground(new Color(8,86,0));

        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);

        backButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        //obsługa przycisku powrotu do menu
        if (e.getSource() == backButton)
        {
            window.showMenu();
        }
    }
}