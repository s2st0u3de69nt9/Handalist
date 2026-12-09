import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class SettingsPanel extends JPanel implements ActionListener
{
    private GameWindow window;

    private JButton applyButton;
    private JButton backButton;
    private JButton displayButton;

    private JScrollBar musicBar;
    private JScrollBar effectBar;

    private JLabel musicLabel;
    private JLabel effectLabel;

    //Domyślna wartość Muzyki oraz Efektów
    private int musicVolume = 100;
    private int effectVolume = 100;

    //potwierdzenie obsługi pełnego ekranu
    private boolean fullscreen = true;
    private boolean pendingFullscreen;

    //plik przechowujący ustawienia
    private File settingsFile = new File("settings.txt");

    //interfejs ustawień
    public SettingsPanel(GameWindow window)
    {
        this.window = window;

        //wczytanie ustawień
        loadSettings();

        pendingFullscreen = fullscreen;

        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        setBackground(new Color(8, 86, 0));

        JPanel settings = new JPanel();

        settings.setPreferredSize(new Dimension(460, 455));
        settings.setLayout(new GridLayout(8, 1, 0, 10));
        settings.setBackground(new Color(62, 43, 0));

        Font buttonFont = new Font("Times New Roman", Font.BOLD, 18);
        Font labelFont = new Font("Times New Roman", Font.BOLD, 20);

        JLabel title = new JLabel("Ustawienia");

        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Times New Roman", Font.BOLD, 32));

        musicLabel = new JLabel("Głośność muzyki: " + musicVolume + "%");

        musicLabel.setForeground(Color.WHITE);
        musicLabel.setFont(labelFont);
        musicLabel.setHorizontalAlignment(JLabel.CENTER);

        effectLabel = new JLabel("Głośność efektów: " + effectVolume + "%");

        effectLabel.setForeground(Color.WHITE);
        effectLabel.setFont(labelFont);
        effectLabel.setHorizontalAlignment(JLabel.CENTER);

        //suwaki głośności (specyfika działania suwaka wymaga 101)
        musicBar = new JScrollBar(JScrollBar.HORIZONTAL, musicVolume, 1, 0, 101);

        effectBar = new JScrollBar(JScrollBar.HORIZONTAL, effectVolume, 1, 0, 101);

        displayButton = new JButton();
        displayButton.setFont(buttonFont);

        updateDisplayButton();

        applyButton = new JButton("Zastosuj");
        backButton = new JButton("Powrót do menu");

        applyButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        settings.add(title);
        settings.add(musicLabel);
        settings.add(musicBar);
        settings.add(effectLabel);
        settings.add(effectBar);
        settings.add(displayButton);
        settings.add(applyButton);
        settings.add(backButton);

        add(settings);

        displayButton.addActionListener(this);
        applyButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        //zatwierdzenie ustawień
        if (e.getSource() == applyButton)
        {
            musicVolume = musicBar.getValue();
            effectVolume = effectBar.getValue();

            fullscreen = pendingFullscreen;

            musicLabel.setText("Głośność muzyki: " + musicVolume + "%");
            effectLabel.setText("Głośność efektów: " + effectVolume + "%");

            System.out.println("Głośność muzyki: " + musicVolume);
            System.out.println("Głośność efektów: " + effectVolume);
            System.out.println("Pełny ekran: " + fullscreen);

            saveSettings();
        }

        //tryb wyświetlania
        if (e.getSource() == displayButton)
        {
            pendingFullscreen = !pendingFullscreen;

            updateDisplayButton();
        }

        //przycisk powrotu do menu
        if (e.getSource() == backButton)
        {
            musicBar.setValue(musicVolume);
            effectBar.setValue(effectVolume);

            pendingFullscreen = fullscreen;

            updateDisplayButton();

            window.showMenu();
        }
    }

    //aktualizacja ustawień
    private void updateDisplayButton()
    {
        if (pendingFullscreen == true)
        {
            displayButton.setText("Tryb: pełny ekran (po restarcie)");
        }
        else
        {
            displayButton.setText("Tryb: okienkowy (po restarcie)");
        }
    }

    //zapis ustawień
    public void saveSettings()
    {
        try
        {
            PrintWriter writer = new PrintWriter(settingsFile);

            writer.println(musicVolume);
            writer.println(effectVolume);

            if (fullscreen == true)
            {
                writer.println(1);
            }
            else
            {
                writer.println(0);
            }

            writer.close();

            System.out.println("Zapisano ustawienia.");
        }
        catch (Exception e)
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
                Scanner reader = new Scanner(settingsFile);

                int music = reader.nextInt();
                int effect = reader.nextInt();

                if (music >= 0 && music <= 100 &&
                        effect >= 0 && effect <= 100)
                {
                    musicVolume = music;
                    effectVolume = effect;
                }

                if (reader.hasNextInt())
                {
                    int display = reader.nextInt();

                    if (display == 1)
                    {
                        fullscreen = true;
                    }
                    else if (display == 0)
                    {
                        fullscreen = false;
                    }
                }

                reader.close();

                System.out.println("Wczytano ustawienia.");
            }
            catch (Exception e)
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
