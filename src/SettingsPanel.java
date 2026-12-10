
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class SettingsPanel extends JPanel implements ActionListener
{
    private GameWindow gameWindow;

    private JButton applyButton;
    private JButton backButton;
    private JButton displayModeButton;

    private JScrollBar musicVolumeBar;
    private JScrollBar effectVolumeBar;

    private JLabel musicVolumeText;
    private JLabel effectVolumeText;

    //Domyślna wartość Muzyki oraz Efektów
    private int musicVolume = 100;
    private int effectVolume = 100;

    //potwierdzenie obsługi pełnego ekranu
    private boolean fullscreen = true;
    private boolean unsavedFullscreen;

    //plik przechowujący ustawienia
    private File settingsFile = new File("settings.txt");

    //interfejs ustawień
    public SettingsPanel(GameWindow gameWindow)
    {
        this.gameWindow = gameWindow;

        //wczytanie ustawień
        loadSettings();

        unsavedFullscreen = fullscreen;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8, 86, 0));

        JPanel settingsPanel = new JPanel();

        settingsPanel.setPreferredSize(new Dimension(460, 455));
        settingsPanel.setLayout(new GridLayout(8, 1, 0, 10));
        settingsPanel.setBackground(new Color(62, 43, 0));

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);
        Font labelFont = new Font("Times New Roman", Font.BOLD, 20);

        JLabel title = new JLabel("Ustawienia");

        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Times New Roman", Font.BOLD, 32));

        musicVolumeText = new JLabel("Głośność muzyki: " + musicVolume + "%");

        musicVolumeText.setForeground(Color.WHITE);
        musicVolumeText.setFont(labelFont);
        musicVolumeText.setHorizontalAlignment(JLabel.CENTER);

        effectVolumeText = new JLabel("Głośność efektów: " + effectVolume + "%");

        effectVolumeText.setForeground(Color.WHITE);
        effectVolumeText.setFont(labelFont);
        effectVolumeText.setHorizontalAlignment(JLabel.CENTER);

        //suwaki głośności (specyfika działania suwaka wymaga 101)
        musicVolumeBar = new JScrollBar(JScrollBar.HORIZONTAL, musicVolume, 1, 0, 101);

        effectVolumeBar = new JScrollBar(JScrollBar.HORIZONTAL, effectVolume, 1, 0, 101);

        displayModeButton = new JButton();
        displayModeButton.setFont(buttonFont);

        //aktualizacja przycisku opcji wyświetlania
        updateDisplayModeButton();

        applyButton = new JButton("Zastosuj");
        backButton = new JButton("Powrót do menu");

        applyButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        settingsPanel.add(title);
        settingsPanel.add(musicVolumeText);
        settingsPanel.add(musicVolumeBar);
        settingsPanel.add(effectVolumeText);
        settingsPanel.add(effectVolumeBar);
        settingsPanel.add(displayModeButton);
        settingsPanel.add(applyButton);
        settingsPanel.add(backButton);

        add(settingsPanel);

        displayModeButton.addActionListener(this);
        applyButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent buttonEvent)
    {
        //zatwierdzenie ustawień
        if (buttonEvent.getSource() == applyButton)
        {
            musicVolume = musicVolumeBar.getValue();
            effectVolume = effectVolumeBar.getValue();

            fullscreen = unsavedFullscreen;

            musicVolumeText.setText("Głośność muzyki: " + musicVolume + "%");
            effectVolumeText.setText("Głośność efektów: " + effectVolume + "%");

            System.out.println("Głośność muzyki: " + musicVolume);
            System.out.println("Głośność efektów: " + effectVolume);
            System.out.println("Pełny ekran: " + fullscreen);

            saveSettings();
        }

        //tryb wyświetlania
        if (buttonEvent.getSource() == displayModeButton)
        {
            unsavedFullscreen = !unsavedFullscreen;

            updateDisplayModeButton();
        }

        //przycisk powrotu do menu
        if (buttonEvent.getSource() == backButton)
        {
            musicVolumeBar.setValue(musicVolume);
            effectVolumeBar.setValue(effectVolume);

            unsavedFullscreen = fullscreen;

            updateDisplayModeButton();

            gameWindow.showMenu();
        }
    }

    //aktualizacja ustawień
    private void updateDisplayModeButton()
    {
        if (unsavedFullscreen == true)
        {
            displayModeButton.setText("Tryb: pełny ekran (po restarcie)");
        }
        else
        {
            displayModeButton.setText("Tryb: okienkowy (po restarcie)");
        }
    }

    //zapis ustawień
    public void saveSettings()
    {
        try
        {
            PrintWriter settingsWriter = new PrintWriter(settingsFile);

            settingsWriter.println(musicVolume);
            settingsWriter.println(effectVolume);

            if (fullscreen == true)
            {
                settingsWriter.println(1);
            }
            else
            {
                settingsWriter.println(0);
            }

            settingsWriter.close();

            System.out.println("Zapisano ustawienia.");
        }
        catch (Exception exception)
        {
            System.out.println("Błąd zapisu ustawień.");
        }
    }

    //załadowanie ustawień
    public void loadSettings()
    {
        if (settingsFile.exists())
        {
            try
            {
                Scanner settingsReader = new Scanner(settingsFile);

                int savedMusicVolume = settingsReader.nextInt();
                int savedEffectVolume = settingsReader.nextInt();

                if (savedMusicVolume >= 0 && savedMusicVolume <= 100 &&
                        savedEffectVolume >= 0 && savedEffectVolume <= 100)
                {
                    musicVolume = savedMusicVolume;
                    effectVolume = savedEffectVolume;
                }

                //sprawdzenie obecności zmiany trybu wyświetlania
                if (settingsReader.hasNextInt())
                {
                    int savedDisplayMode = settingsReader.nextInt();

                    if (savedDisplayMode == 1)
                    {
                        fullscreen = true;
                    }
                    else if (savedDisplayMode == 0)
                    {
                        fullscreen = false;
                    }
                }

                settingsReader.close();

                System.out.println("Wczytano ustawienia.");
            }
            catch (Exception exception)
            {
                System.out.println("Błąd odczytu ustawień.");
            }
        }
    }

    public int getMusicVolume()
    {
        return musicVolume;
    }

    public int getEffectVolume()
    {
        return effectVolume;
    }

    public boolean isFullscreen()
    {
        return fullscreen;
    }
}
