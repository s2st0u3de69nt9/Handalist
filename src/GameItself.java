import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameItself extends JPanel implements ActionListener
{
    private GameWindow window;
    private JButton backButton;

    private Deck deck;
    private Player[] players;

    private JLabel[] opponentNames = new JLabel[5];
    private JLabel[] opponentPoints = new JLabel[5];
    private JLabel[] opponentCards = new JLabel[5];

    private JLabel playerPoints;
    private JLabel firstCard;
    private JLabel secondCard;
    private JLabel message;

    //interfejs rozgrywki
    public GameItself(GameWindow window)
    {
        this.window = window;

        setLayout(new BorderLayout());
        setBackground(new Color(8, 86, 0));

        JPanel table = new JPanel();
        table.setLayout(new BorderLayout());
        table.setBackground(new Color(8, 86, 0));

        JPanel[] seats = new JPanel[5];

        for (int i = 0; i < seats.length; i++)
        {
            seats[i] = new JPanel();
            seats[i].setLayout(new GridLayout(3, 1));
            seats[i].setBackground(new Color(8, 86, 0));

            opponentNames[i] = createLabel("", 18);
            opponentPoints[i] = createLabel("", 18);
            opponentCards[i] = createLabel("", 20);

            seats[i].add(opponentNames[i]);
            seats[i].add(opponentPoints[i]);
            seats[i].add(opponentCards[i]);
        }

        JPanel top = new JPanel();
        top.setLayout(new GridLayout(1, 3));
        top.setPreferredSize(new Dimension(0, 130));

        top.add(seats[1]);
        top.add(seats[0]);
        top.add(seats[2]);

        table.add(top, BorderLayout.NORTH);

        seats[3].setPreferredSize(new Dimension(170, 0));
        seats[4].setPreferredSize(new Dimension(170, 0));

        table.add(seats[3], BorderLayout.WEST);
        table.add(seats[4], BorderLayout.EAST);

        JPanel middle = new JPanel();
        middle.setLayout(new GridLayout(3, 1));
        middle.setBackground(new Color(62, 43, 0));

        middle.add(createLabel("Pula: 0 pkt", 22));
        middle.add(createLabel("Karty wspólne", 22));
        middle.add(createLabel("[ ? ]  [ ? ]  [ ? ]  [ ? ]  [ ? ]", 22));

        table.add(middle, BorderLayout.CENTER);

        add(table, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setLayout(new GridLayout(3, 1, 0, 10));
        bottom.setBackground(new Color(62, 43, 0));

        playerPoints = createLabel("", 22);

        bottom.add(playerPoints);

        JPanel hand = new JPanel();
        hand.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        hand.setBackground(new Color(62, 43, 0));

        firstCard = createLabel("", 20);
        secondCard = createLabel("", 20);

        hand.add(firstCard);
        hand.add(secondCard);

        bottom.add(hand);

        JPanel controls = new JPanel();
        controls.setLayout(new FlowLayout());
        controls.setBackground(new Color(62, 43, 0));

        backButton = new JButton("Powrót do menu");

        backButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        backButton.setPreferredSize(new Dimension(250, 45));

        controls.add(backButton);

        bottom.add(controls);

        add(bottom, BorderLayout.SOUTH);

        JPanel information = new JPanel();
        information.setLayout(new GridLayout(3, 1));
        information.setBackground(Color.BLACK);
        information.setPreferredSize(new Dimension(220, 0));

        information.add(createLabel("Informacje", 22));

        message = createLabel("", 18);

        information.add(message);
        information.add(createLabel("", 18));

        add(information, BorderLayout.EAST);

        backButton.addActionListener(this);
    }

    private JLabel createLabel(String text, int size)
    {
        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, size));

        return label;
    }

    public void startGame(int opponentCount)
    {
        if (opponentCount < 1 || opponentCount > 5)
        {
            return;
        }

        deck = new Deck();

        deck.shuffle();

        players = new Player[opponentCount + 1];

        players[0] = new Player("Gracz", 1000);

        for (int i = 1; i < players.length; i++)
        {
            players[i] = new Player("Przeciwnik " + i, 1000);
        }

        for (int round = 0; round < 2; round++)
        {
            for (int i = 0; i < players.length; i++)
            {
                players[i].receiveCard(deck.drawCard());
            }
        }

        updateTable();
    }

    private void updateTable()
    {
        for (int i = 0; i < opponentNames.length; i++)
        {
            if (i + 1 < players.length)
            {
                opponentNames[i].setText(players[i + 1].getName());

                opponentPoints[i].setText(players[i + 1].getPoints() + " pkt");

                opponentCards[i].setText("[ ? ]  [ ? ]");
            }
            else
            {
                opponentNames[i].setText("");
                opponentPoints[i].setText("");
                opponentCards[i].setText("");
            }
        }

        playerPoints.setText("Twoje punkty: " + players[0].getPoints());

        firstCard.setText(players[0].getCard(0).getDescription());

        secondCard.setText(players[0].getCard(1).getDescription());

        message.setText("Rozdano karty");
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
