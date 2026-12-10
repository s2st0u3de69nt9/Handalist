import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameItself extends JPanel implements ActionListener
{
    private GameWindow gameWindow;
    private JButton backButton;

    //talia i uczestnicy gry
    private Deck deck;
    private Player[] players;

    //elementy przeciwników
    private JLabel[] opponentNames = new JLabel[5];
    private JLabel[] opponentPoints = new JLabel[5];
    private JLabel[][] opponentCards = new JLabel[5][2];
    private JLabel[] tableCards = new JLabel[5];

    //elementy gracza
    private JLabel playerPoints;
    private JLabel playerCard1;
    private JLabel playerCard2;
    private JLabel courseOfGameMessage;

    private ImageIcon backOfCardImage;

    //interfejs rozgrywki
    public GameItself(GameWindow gameWindow)
    {
        this.gameWindow = gameWindow;

        setLayout(new BorderLayout());
        setBackground(new Color(8, 86, 0));

        backOfCardImage = loadCardImage("Cards/TylKarty.png", 95);

        //stół pokerowy
        JPanel table = new JPanel();
        table.setLayout(new BorderLayout());
        table.setBackground(new Color(8, 86, 0));

        JPanel[] opponentSeats = new JPanel[5];

        //tworzenie miejsc dla przeciwników
        for (int i = 0; i < opponentSeats.length; i++)
        {
            opponentSeats[i] = new JPanel();
            opponentSeats[i].setLayout(new BorderLayout());
            opponentSeats[i].setBackground(new Color(8, 86, 0));

            JPanel details = new JPanel();
            details.setLayout(new GridLayout(2, 1));
            details.setBackground(new Color(8, 86, 0));

            opponentNames[i] = createLabel("", 18);
            opponentPoints[i] = createLabel("", 18);

            details.add(opponentNames[i]);
            details.add(opponentPoints[i]);

            JPanel opponentHand = new JPanel();
            opponentHand.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
            opponentHand.setBackground(new Color(8, 86, 0));

            for (int j = 0; j < 2; j++)
            {
                opponentCards[i][j] = createLabel("", 18);
                opponentHand.add(opponentCards[i][j]);
            }

            opponentSeats[i].add(details, BorderLayout.NORTH);
            opponentSeats[i].add(opponentHand, BorderLayout.CENTER);
        }

        //górne miejsca dla przeciwników
        JPanel top = new JPanel();
        top.setLayout(new GridLayout(1, 3));
        top.setPreferredSize(new Dimension(0, 165));

        top.add(opponentSeats[1]);
        top.add(opponentSeats[0]);
        top.add(opponentSeats[2]);

        table.add(top, BorderLayout.NORTH);

        opponentSeats[3].setPreferredSize(new Dimension(170, 0));
        opponentSeats[4].setPreferredSize(new Dimension(170, 0));

        //boczne miejsca
        table.add(opponentSeats[3], BorderLayout.WEST);
        table.add(opponentSeats[4], BorderLayout.EAST);

        //stół z talią i kartami wspólnymi
        JPanel middle = new JPanel();
        middle.setLayout(new BorderLayout());
        middle.setBackground(new Color(62, 43, 0));

        //informacje co się dzieje na stole
        JPanel tableInfo = new JPanel();
        tableInfo.setLayout(new GridLayout(2, 1));
        tableInfo.setBackground(new Color(62, 43, 0));

        tableInfo.add(createLabel("Pula: 0 pkt", 22));
        tableInfo.add(createLabel("Karty wspólne", 22));

        JPanel tableCardsPanel = new JPanel();
        tableCardsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 8, 25));
        tableCardsPanel.setBackground(new Color(62, 43, 0));

        for (int i = 0; i < tableCards.length; i++)
        {
            tableCards[i] = createCardSlot(95, 130);
            tableCardsPanel.add(tableCards[i]);
        }

        middle.add(tableInfo, BorderLayout.NORTH);
        middle.add(tableCardsPanel, BorderLayout.CENTER);

        table.add(middle, BorderLayout.CENTER);

        add(table, BorderLayout.CENTER);

        //panel urzytkownika
        JPanel bottom = new JPanel();
        bottom.setLayout(new BorderLayout());
        bottom.setBackground(new Color(35, 15, 10));

        playerPoints = createLabel("", 22);

        bottom.add(playerPoints, BorderLayout.NORTH);

        JPanel playerHand = new JPanel();
        playerHand.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5));
        playerHand.setBackground(new Color(35, 15, 10));

        playerCard1 = createLabel("", 20);
        playerCard2 = createLabel("", 20);

        playerCard1.setPreferredSize(new Dimension(140, 190));
        playerCard2.setPreferredSize(new Dimension(140, 190));

        playerHand.add(playerCard1);
        playerHand.add(playerCard2);

        bottom.add(playerHand, BorderLayout.CENTER);

        //kontrolowanie rozgrywki
        JPanel controls = new JPanel();
        controls.setLayout(new FlowLayout());
        controls.setBackground(new Color(35, 15, 10));

        backButton = new JButton("Powrót do menu");

        backButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        backButton.setPreferredSize(new Dimension(250, 45));

        controls.add(backButton);

        bottom.add(controls, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);

        //informacje o przebiegu rozgrywki
        JPanel information = new JPanel();
        information.setLayout(new GridLayout(3, 1));
        information.setBackground(Color.BLACK);
        information.setPreferredSize(new Dimension(220, 0));

        information.add(createLabel("Informacje", 22));

        courseOfGameMessage = createLabel("", 18);

        information.add(courseOfGameMessage);
        information.add(createLabel("", 18));

        add(information, BorderLayout.EAST);

        backButton.addActionListener(this);
    }

    //jednolita stylistyka etykiet
    private JLabel createLabel(String text, int size)
    {
        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, size));

        return label;
    }

    //puste miejsca na kart
    private JLabel createCardSlot(int width, int height)
    {
        JLabel label = new JLabel();

        label.setPreferredSize(new Dimension(width, height));
        label.setOpaque(true);
        label.setBackground(new Color(40, 25, 0));
        label.setBorder(BorderFactory.createLineBorder(new Color(90, 70, 40), 2));
        label.setHorizontalAlignment(JLabel.CENTER);

        return label;
    }

    //odczytanie zdjęć kart
    private ImageIcon loadCardImage(String path, int height)
    {
        ImageIcon original = new ImageIcon(path);

        if (original.getIconWidth() <= 0)
        {
            System.out.println("Nie udalo sie wczytac: " + path);
            return null;
        }

        Image image = original.getImage();

        //skalowanie obrazu
        Image scaledImage = image.getScaledInstance(-1, height, Image.SCALE_DEFAULT);

        return new ImageIcon(scaledImage);
    }

    //wyświetlenie grafiki karty
    private void showCard(JLabel label, ImageIcon icon, String missingImageText)
    {
        label.setIcon(icon);

        //jeśli brakuje zdjęcia
        if (icon == null)
        {
            label.setText(missingImageText);
        }
        else
        {
            label.setText("");
        }
    }

    //rozpoczęcie nowej gry
    public void startGame(int opponentCount, String playerName)
    {
        if (opponentCount < 1 || opponentCount > 5)
        {
            return;
        }

        deck = new Deck();

        deck.shuffle();

        //tablica graczy i przeciwników
        players = new Player[opponentCount + 1];

        players[0] = new Player(playerName, 1000);

        for (int i = 1; i < players.length; i++)
        {
            players[i] = new Player("Przeciwnik " + i, 1000);
        }

        //rozdanie po jednej karcie każdemu graczowi
        for (int round = 0; round < 2; round++)
        {
            for (int i = 0; i < players.length; i++)
            {
                players[i].receiveCard(deck.draw());
            }
        }


        updateTable();
    }

    //aktualizacja elementów na stole
    private void updateTable()
    {
        for (int i = 0; i < opponentNames.length; i++)
        {
            if (i + 1 < players.length)
            {
                opponentNames[i].setText(players[i + 1].getPlayerName());

                opponentPoints[i].setText(players[i + 1].getPlayerPoints() + " pkt");

                for (int j = 0; j < 2; j++)
                {
                    showCard(opponentCards[i][j], backOfCardImage, "[ ? ]");
                }
            }
            //czyszczenie pustych miejsc przy stole
            else
            {
                opponentNames[i].setText("");
                opponentPoints[i].setText("");

                for (int j = 0; j < 2; j++)
                {
                    showCard(opponentCards[i][j], null, "");
                }
            }
        }

        playerPoints.setText(players[0].getPlayerName() + " | Punkty: " + players[0].getPlayerPoints());

        Card card1 = players[0].getCard(0);
        Card card2 = players[0].getCard(1);

        showCard(playerCard1, loadCardImage(card1.getImagePath(), 190), card1.getCardDescription());

        showCard(playerCard2, loadCardImage(card2.getImagePath(), 190), card2.getCardDescription());

        for (int i = 0; i < tableCards.length; i++)
        {
            showCard(tableCards[i], null, "");
        }

        courseOfGameMessage.setText("Rozdano karty");
    }

    public void actionPerformed(ActionEvent buttonEvent)
    {
        //obsługa przycisku powrotu do menu
        if (buttonEvent.getSource() == backButton)
        {
            gameWindow.showMenu();
        }
    }
}
