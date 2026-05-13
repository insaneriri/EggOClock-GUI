// Main.java

public class Main {
    public static void main(String[] args) {
        new EggOClockGUI();
    }
}public class Main {
    public static void main(String[] args) {
        new EggOClockGUI();
    }
}

// EggOClockGUI.java

import javax.swing.*;
import java.awt.*;

public class EggOClockGUI {
    JFrame frame;
    CardLayout cardLayout;
    JPanel mainPanel;

    EggOClock egg = new EggOClock();
    JLabel timerLabel;

    String selectedType;
    int selectedMinutes;

    Color bgColor = new Color(255, 248, 200);
    Color buttonColor = new Color(255, 220, 130);

    public EggOClockGUI() {
        frame = new JFrame("🥚 Egg o'clock");
        frame.setSize(420, 320);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(homePanel(), "home");
        mainPanel.add(optionPanel(), "options");
        mainPanel.add(confirmPanel(), "confirm");
        mainPanel.add(timerPanel(), "timer");
        mainPanel.add(donePanel(), "done");

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    JPanel homePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(bgColor);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        JLabel title = new JLabel("Set your egg timer now!");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton startBtn = new JButton("Start");
        startBtn.setBackground(buttonColor);
        startBtn.setFocusPainted(false);
        startBtn.setPreferredSize(new Dimension(150, 40));

        startBtn.addActionListener(e ->
                cardLayout.show(mainPanel, "options"));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);
        panel.add(title, gbc);

        gbc.gridy = 1;
        panel.add(startBtn, gbc);

        return panel;
    }

    JPanel optionPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(bgColor);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        JLabel label = new JLabel("Select your egg type");
        label.setFont(new Font("Arial", Font.BOLD, 18));

        JButton soft = styledButton("Soft Boiled 🥚 (4 mins)");
        JButton medium = styledButton("Medium Boiled 🍳 (7 mins)");
        JButton hard = styledButton("Hard Boiled 🍘 (12 mins)");

        soft.addActionListener(e ->
                showConfirmation("Soft Boiled", 4));

        medium.addActionListener(e ->
                showConfirmation("Medium Boiled", 7));

        hard.addActionListener(e ->
                showConfirmation("Hard Boiled", 12));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);
        panel.add(label, gbc);

        gbc.gridy = 1;
        panel.add(soft, gbc);

        gbc.gridy = 2;
        panel.add(medium, gbc);

        gbc.gridy = 3;
        panel.add(hard, gbc);

        return panel;
    }

    JPanel confirmPanel() {
    JPanel panel = new JPanel();
    panel.setBackground(bgColor);
    panel.setLayout(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;

    JLabel confirmText = new JLabel("Are you sure?");
    confirmText.setFont(new Font("Arial", Font.BOLD, 20));

    JButton yesBtn = styledButton("Yes");
    JButton noBtn = styledButton("No");

    yesBtn.setPreferredSize(new Dimension(100, 40));
    noBtn.setPreferredSize(new Dimension(100, 40));

    yesBtn.addActionListener(e ->
            startTimer(selectedType, selectedMinutes));

    noBtn.addActionListener(e ->
            cardLayout.show(mainPanel, "options"));

    JPanel buttonPanel = new JPanel();
    buttonPanel.setBackground(bgColor);
    buttonPanel.add(yesBtn);
    buttonPanel.add(noBtn);

    gbc.gridy = 0;
    gbc.insets = new Insets(0, 0, 20, 0);
    panel.add(confirmText, gbc);

    gbc.gridy = 1;
    panel.add(buttonPanel, gbc);

    return panel;
}

    JPanel timerPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(bgColor);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        JLabel text = new JLabel("Boiling! Your egg is ready in...");
        text.setFont(new Font("Arial", Font.BOLD, 16));

        timerLabel = new JLabel("00:00");
        timerLabel.setFont(new Font("Monospaced", Font.BOLD, 42));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        panel.add(text, gbc);

        gbc.gridy = 1;
        panel.add(timerLabel, gbc);

        return panel;
    }

    JPanel donePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(bgColor);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        JLabel doneText = new JLabel("All done!");
        doneText.setFont(new Font("Arial", Font.BOLD, 18));

        JButton againBtn = styledButton("Boil another");
        JButton closeBtn = styledButton("Close");

        againBtn.setPreferredSize(new Dimension(140, 40));
        closeBtn.setPreferredSize(new Dimension(100, 40));

        againBtn.addActionListener(e ->
                cardLayout.show(mainPanel, "options"));

        closeBtn.addActionListener(e ->
                System.exit(0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bgColor);
        buttonPanel.add(againBtn);
        buttonPanel.add(closeBtn);

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0);
        panel.add(doneText, gbc);

        gbc.gridy = 1;
        panel.add(buttonPanel, gbc);

    return panel;
}

    JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(buttonColor);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(220, 40));
        return btn;
    }

    void showConfirmation(String type, int minutes) {
        selectedType = type;
        selectedMinutes = minutes;

        cardLayout.show(mainPanel, "confirm");
    }

    void startTimer(String type, int minutes) {
        egg.setEgg(type, minutes);

        cardLayout.show(mainPanel, "timer");

        int totalSeconds = minutes * 60;

        new Thread(() -> {
            try {
                for (int seconds = totalSeconds; seconds >= 0; seconds--) {

                    int m = seconds / 60;
                    int s = seconds % 60;

                    timerLabel.setText(
                            String.format("%02d:%02d", m, s));

                    Thread.sleep(1000);
                }

                cardLayout.show(mainPanel, "done");

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}

// EggOClock.java

public class EggOClock {
    private String eggType;
    private int time;

    public void setEgg(String eggType, int time) {
        this.eggType = eggType;
        this.time = time;
    }

    public String getEggType() {
        return eggType;
    }

    public int getTime() {
        return time;
    }
}
