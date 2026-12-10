import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame
{
    //przełączanie ekranów
    private CardLayout screenSwitch;
    //przechowanie ekranów
    private JPanel gameScreens;

    private GameItself game;

    public GameWindow()
    {
        super("The Handalist");

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        screenSwitch = new CardLayout();

        gameScreens = new JPanel();
        gameScreens.setLayout(screenSwitch);

        //tworzenie ekranów aplikacji
        Menu mainMenu = new Menu(this);
        game = new GameItself(this);
        PlayerCount playerCount = new PlayerCount(this);
        SettingsPanel settings = new SettingsPanel(this);

        //Czy Pełny ekran?
        if (settings.isFullscreen() == true)
        {
            setUndecorated(true);

            //dostosowanie rozdzielczości do monitora
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

            setSize(screenSize.width, screenSize.height);
            setLocation(0, 0);
        }
        else
        {
            setSize(1280, 720);
            setLocation(100, 50);
        }

        //nazwy ekranów
        gameScreens.add(mainMenu, "menu");
        gameScreens.add(game, "game");
        gameScreens.add(playerCount, "playerCount");
        gameScreens.add(settings, "settings");

        add(gameScreens);
    }

    //menu główne
    public void showMenu()
    {
        screenSwitch.show(gameScreens, "menu");
    }

    //wybór ilości graczy
    public void showPlayerCount()
    {
        screenSwitch.show(gameScreens, "playerCount");
    }

    //gra
    public void showGame(int opponentCount, String playerName)
    {
        //czy dobra ilość graczy
        if (opponentCount >= 1 && opponentCount <= 5)
        {
            game.startGame(opponentCount, playerName);
            screenSwitch.show(gameScreens, "game");
        }
    }

    //ustawienia
    public void showSettings()
    {
        screenSwitch.show(gameScreens, "settings");
    }
}
