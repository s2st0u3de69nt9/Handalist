import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PlayerCount extends JPanel implements ActionListener, AdjustmentListener
{
    private GameWindow window;
    private JScrollBar opponentBar;
    private JLabel countLabel;
    private JButton startButton;
    private JButton backButton;

    public PlayerCount(GameWindow window)
    {
        this.window = window;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8, 86, 0));

        JPanel selection = new JPanel();
        selection.setPreferredSize(new Dimension(460, 300));
        selection.setLayout(new GridLayout(5, 1, 0, 10));
        selection.setBackground(new Color(62, 43, 0));

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);

        JLabel title = new JLabel("Wybierz liczbę przeciwników");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Times New Roman", Font.BOLD, 28));

        //pasek ilości przeciwników
        opponentBar = new JScrollBar(JScrollBar.HORIZONTAL, 3, 1, 1, 6);

        countLabel = new JLabel("Liczba przeciwników: " + opponentBar.getValue());
        countLabel.setHorizontalAlignment(JLabel.CENTER);
        countLabel.setForeground(Color.WHITE);
        countLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));

        startButton = new JButton("Rozpocznij grę");
        backButton = new JButton("Powrót do menu");

        startButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        selection.add(title);
        selection.add(countLabel);
        selection.add(opponentBar);
        selection.add(startButton);
        selection.add(backButton);

        add(selection);

        opponentBar.addAdjustmentListener(this);

        startButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    //aktualizacja ilości graczy
    public void adjustmentValueChanged(AdjustmentEvent e)
    {
        countLabel.setText("Liczba przeciwników: " + opponentBar.getValue());
    }

    //obsługa przycisków
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == startButton)
        {
            window.showGame(opponentBar.getValue());
        }

        if (e.getSource() == backButton)
        {
            window.showMenu();
        }
    }
}
