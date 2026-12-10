import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PlayerCount extends JPanel implements ActionListener, AdjustmentListener
{
    private GameWindow gameWindow;
    private JScrollBar opponentCountBar;
    private JLabel opponentCountText;
    private JTextField playerNameField;
    private JButton newGameButton;
    private JButton backButton;

    //ilość graczy
    public PlayerCount(GameWindow gameWindow)
    {
        this.gameWindow = gameWindow;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8, 86, 0));

        JPanel selectionPanel = new JPanel();
        selectionPanel.setPreferredSize(new Dimension(460, 400));
        selectionPanel.setLayout(new GridLayout(7, 1, 0, 10));
        selectionPanel.setBackground(new Color(62, 43, 0));

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);

        JLabel title = new JLabel("Wybierz liczbę przeciwników");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Times New Roman", Font.BOLD, 28));

        JLabel playerNameText = new JLabel("Podaj swoją nazwę");
        playerNameText.setHorizontalAlignment(JLabel.CENTER);
        playerNameText.setForeground(Color.WHITE);
        playerNameText.setFont(new Font("Times New Roman", Font.BOLD, 20));

        playerNameField = new JTextField(20);
        playerNameField.setText("Gracz");
        playerNameField.setFont(buttonFont);
        playerNameField.setForeground(Color.WHITE);
        playerNameField.setBackground(new Color(35, 15, 10));
        playerNameField.setHorizontalAlignment(JTextField.CENTER);
        playerNameField.setCaretColor(Color.WHITE);

        //suwak od kontroli ilości przeciwników
        opponentCountBar = new JScrollBar(JScrollBar.HORIZONTAL, 3, 1, 1, 6);

        opponentCountText = new JLabel("Liczba przeciwników: " + opponentCountBar.getValue());
        opponentCountText.setHorizontalAlignment(JLabel.CENTER);
        opponentCountText.setForeground(Color.WHITE);
        opponentCountText.setFont(new Font("Times New Roman", Font.BOLD, 20));

        newGameButton = new JButton("Rozpocznij grę");
        backButton = new JButton("Powrót do menu");

        newGameButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        selectionPanel.add(title);
        selectionPanel.add(playerNameText);
        selectionPanel.add(playerNameField);
        selectionPanel.add(opponentCountText);
        selectionPanel.add(opponentCountBar);
        selectionPanel.add(newGameButton);
        selectionPanel.add(backButton);

        add(selectionPanel);

        opponentCountBar.addAdjustmentListener(this);

        newGameButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    //aktualizacja wartości w tekście suwaka
    public void adjustmentValueChanged(AdjustmentEvent barEvent)
    {
        opponentCountText.setText("Liczba przeciwników: " + opponentCountBar.getValue());
    }

    //obsługa przycisków
    public void actionPerformed(ActionEvent buttonEvent)
    {
        if (buttonEvent.getSource() == newGameButton)
        {
            String playerName = playerNameField.getText().trim();

            if (playerName.equals(""))
            {
                playerName = "Gracz";
            }

            gameWindow.showGame(opponentCountBar.getValue(), playerName);
        }

        if (buttonEvent.getSource() == backButton)
        {
            gameWindow.showMenu();
        }
    }
}
