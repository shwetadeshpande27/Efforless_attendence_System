package AWTDemo;

import java.awt.*;
import java.awt.event.*;
import java.awt.font.TextAttribute;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class AWTGUI extends Frame implements ActionListener {
    CardLayout cardLayout;
    Panel mainPanel;
    String selectedLecture = "";
    Set<Integer> presentRollNumbers = new LinkedHashSet<>();

    Choice lectureChoice;
    java.awt.List rollList;
    TextArea summaryArea;
    Label thankYouLabel;

    public static void main(String[] args) {
        new AWTGUI();
    }

    public AWTGUI() {
        setTitle("Attendance System");
        setSize(1200, 700);  // Suitable for 34-inch screen
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        mainPanel = new Panel(cardLayout);

        mainPanel.add(createIntroPage(), "Page0");
        mainPanel.add(createWelcomePage(), "Page1");
        mainPanel.add(createLecturePage(), "Page2");
        mainPanel.add(createRollPage(), "Page3");
        mainPanel.add(createMarkedPage(), "Page4");
        mainPanel.add(createSummaryPage(), "Page5");
        mainPanel.add(createThanksPage(), "Page6");

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    private Panel createIntroPage() {
        Panel p = new Panel(new BorderLayout());
        p.setBackground(new Color(240, 248, 255));

        Label info = new Label("This project is done by Shweta Deshpande from IT Department", Label.CENTER);
        info.setFont(new Font("Georgia", Font.BOLD, 24));
        info.setForeground(new Color(0, 102, 153));
        p.add(info, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> cardLayout.show(mainPanel, "Page1"));

        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createWelcomePage() {
        Panel p = new Panel(new BorderLayout(0, 20));
        p.setBackground(new Color(173, 216, 230));

        Label symbol = new Label("📚", Label.CENTER);
        symbol.setFont(new Font("Dialog", Font.PLAIN, 80));
        p.add(symbol, BorderLayout.NORTH);

        Panel center = new Panel(new GridLayout(2, 1, 0, 10));
        Label slogan1 = new Label("Effortless Attendance Management", Label.CENTER);
        slogan1.setFont(new Font("Serif", Font.BOLD, 36));
        slogan1.setForeground(new Color(0, 51, 102));
        center.add(slogan1);
        Label slogan2 = new Label("Accurate Attendance, Simplified", Label.CENTER);
        slogan2.setFont(new Font("Serif", Font.ITALIC, 20));
        slogan2.setForeground(new Color(102, 0, 51));
        center.add(slogan2);
        p.add(center, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> cardLayout.show(mainPanel, "Page2"));
        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createLecturePage() {
        Panel p = new Panel(new BorderLayout(0, 20));
        p.setBackground(new Color(255, 182, 193));

        Label lbl = new Label("Select Lecture:", Label.CENTER);
        lbl.setFont(new Font("Verdana", Font.BOLD, 32));
        p.add(lbl, BorderLayout.NORTH);

        Panel center = new Panel(new GridLayout(2, 1, 0, 10));
        lectureChoice = new Choice();
        lectureChoice.setFont(new Font("Arial", Font.PLAIN, 20));
        lectureChoice.add("DAA");
        lectureChoice.add("ML");
        lectureChoice.add("DBE");
        center.add(lectureChoice);

        Map<TextAttribute, Object> attrs = new HashMap<>();
        attrs.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        attrs.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD);
        Font sloganFont = new Font("Serif", Font.PLAIN, 24).deriveFont(attrs);

        Label slogan = new Label("Your attendance, our priority.", Label.CENTER);
        slogan.setFont(sloganFont);
        slogan.setForeground(new Color(80, 0, 80));
        center.add(slogan);

        p.add(center, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> {
            selectedLecture = lectureChoice.getSelectedItem();
            cardLayout.show(mainPanel, "Page3");
        });

        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createRollPage() {
        Panel p = new Panel(new BorderLayout(0, 20));
        p.setBackground(new Color(211, 211, 211));

        Label lbl = new Label("Select Present Roll Numbers:", Label.CENTER);
        lbl.setFont(new Font("Verdana", Font.BOLD, 26));
        p.add(lbl, BorderLayout.NORTH);

        rollList = new java.awt.List(15, true);
        rollList.setFont(new Font("Arial", Font.PLAIN, 18));
        for (int i = 1; i <= 71; i++)
            rollList.add("Roll No " + i);
        p.add(rollList, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> {
            presentRollNumbers.clear();
            for (String s : rollList.getSelectedItems())
                presentRollNumbers.add(Integer.parseInt(s.replaceAll("\\D+", "")));
            cardLayout.show(mainPanel, "Page4");
        });

        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createMarkedPage() {
        Panel p = new Panel(new BorderLayout(0, 20));
        p.setBackground(new Color(144, 238, 144));

        Label msg = new Label("✅ Attendance noted. Click next for summary.", Label.CENTER);
        msg.setFont(new Font("Arial", Font.PLAIN, 22));
        p.add(msg, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> {
            updateSummary();
            cardLayout.show(mainPanel, "Page5");
        });

        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createSummaryPage() {
        Panel p = new Panel(new BorderLayout(0, 10));
        p.setBackground(new Color(255, 255, 153));

        Panel info = new Panel(new GridLayout(4,1));
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd MMM yyyy");
        DateTimeFormatter tf = DateTimeFormatter.ofPattern("hh:mm a");
        info.add(new Label("Date : " + now.format(df), Label.CENTER));
        info.add(new Label("Day  : " + now.getDayOfWeek(), Label.CENTER));
        info.add(new Label("Time : " + now.format(tf), Label.CENTER));

        Label title = new Label("📋 Attendance Summary", Label.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 28));
        info.add(title);
        p.add(info, BorderLayout.NORTH);

        summaryArea = new TextArea();
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        summaryArea.setEditable(false);
        p.add(summaryArea, BorderLayout.CENTER);

        Button next = new Button("Next ➡");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setPreferredSize(new Dimension(150, 45));
        next.addActionListener(e -> {
            thankYouLabel.setText("🙏 Thank You! Attendance for " + selectedLecture + " Completed.");
            cardLayout.show(mainPanel, "Page6");
        });

        Panel south = new Panel();
        south.add(next);
        p.add(south, BorderLayout.SOUTH);

        return p;
    }

    private Panel createThanksPage() {
        Panel p = new Panel(new BorderLayout());
        p.setBackground(new Color(255, 165, 0));

        thankYouLabel = new Label("", Label.CENTER);
        thankYouLabel.setFont(new Font("Verdana", Font.BOLD, 28));
        thankYouLabel.setForeground(Color.BLACK);
        p.add(thankYouLabel, BorderLayout.CENTER);

        return p;
    }

    private void updateSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Present Roll Numbers (").append(presentRollNumbers.size()).append("):\n");
        int cnt = 0;
        for (int i : presentRollNumbers) {
            sb.append(String.format("%02d  ", i));
            if (++cnt % 10 == 0) sb.append("\n");
        }
        sb.append("\nAbsent Roll Numbers (").append(71 - presentRollNumbers.size()).append("):\n");
        cnt = 0;
        for (int i = 1; i <= 71; i++) {
            if (!presentRollNumbers.contains(i)) {
                sb.append(String.format("%02d  ", i));
                if (++cnt % 10 == 0) sb.append("\n");
            }
        }
        summaryArea.setText(sb.toString());
    }

    @Override
    public void actionPerformed(ActionEvent e) {}
}
