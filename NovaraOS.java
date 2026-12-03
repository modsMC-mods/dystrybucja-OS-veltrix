import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * NovaraOS — standalone Java Swing desktop demo.
 * Compile: javac NovaraOS.java
 * Run:     java NovaraOS
 * Demo password: maslo123
 * This demo login is not host operating-system authentication.
 */
public class NovaraOS extends JFrame {
    private static final String DEMO_PASSWORD = "maslo123";
    private static final Color BG = new Color(9, 12, 18);
    private static final Color PANEL = new Color(17, 23, 32);
    private static final Color PANEL_ALT = new Color(21, 30, 41);
    private static final Color BORDER = new Color(37, 49, 61);
    private static final Color TEXT = new Color(242, 246, 250);
    private static final Color MUTED = new Color(135, 149, 164);
    private Color accent = new Color(166, 255, 0);

    private AnimatedDesktop desktop;
    private JPanel startMenu;
    private JPanel taskbarApps;
    private JLabel clockLabel;
    private String username;
    private boolean locked;
    private final List<String> clipboardHistory = new ArrayList<>();
    private final Map<String, String> vault = new LinkedHashMap<>();
    private String notes = "Witaj w Novara OS!\n\nTo jest lokalne środowisko demonstracyjne.";

    public NovaraOS() {
        setTitle("Novara OS // Veltrix Desktop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(980, 650));
        setLocationRelativeTo(null);
        showLogin(); // System zawsze zaczyna na ekranie logowania.
    }

    private void showLogin() {
        AnimatedBackground background = new AnimatedBackground();
        background.setLayout(new GridBagLayout());
        JPanel card = new JPanel();
        card.setOpaque(true);
        card.setBackground(new Color(13, 19, 29, 238));
        card.setBorder(new CompoundBorder(new LineBorder(new Color(166, 255, 0, 150), 1, true), new EmptyBorder(30, 34, 28, 34)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(440, 390));

        JLabel brand = new JLabel("V/ELTRIX  •  NOVARA OS");
        brand.setForeground(accent);
        brand.setFont(new Font("Segoe UI", Font.BOLD, 13));
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel title = new JLabel("Ekran blokady");
        title.setForeground(TEXT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = new JLabel("Zaloguj się, aby otworzyć swój pulpit.");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField nameField = new JTextField(System.getProperty("user.name", "Użytkownik"));
        styleInput(nameField);
        nameField.setToolTipText("Nazwa wyświetlana po zalogowaniu");
        JPasswordField passwordField = new JPasswordField();
        styleInput(passwordField);
        passwordField.setEchoChar('•');
        passwordField.setToolTipText("Hasło do sesji demonstracyjnej");

        JLabel status = new JLabel("Wpisz nazwę użytkownika i hasło.");
        status.setForeground(MUTED);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        status.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel hint = new JLabel("Hasło demonstracyjne: maslo123");
        hint.setForeground(MUTED);
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton login = styledButton("ZALOGUJ DO PULPITU", accent, Color.BLACK);
        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        Runnable enter = () -> {
            String value = nameField.getText().trim();
            char[] entered = passwordField.getPassword();
            boolean valid = Arrays.equals(entered, DEMO_PASSWORD.toCharArray());
            Arrays.fill(entered, '\0');
            passwordField.setText("");
            if (value.isEmpty()) {
                status.setText("Wpisz nazwę użytkownika.");
                nameField.requestFocusInWindow();
            } else if (!valid) {
                status.setText("Nieprawidłowe hasło. Spróbuj ponownie.");
                passwordField.requestFocusInWindow();
            } else {
                username = value;
                showDesktop();
            }
        };
        login.addActionListener(e -> enter.run());
        passwordField.addActionListener(e -> enter.run());
        nameField.addActionListener(e -> passwordField.requestFocusInWindow());

        card.add(brand);
        card.add(Box.createVerticalStrut(18));
        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(22));
        card.add(leftLabel("UŻYTKOWNIK"));
        card.add(Box.createVerticalStrut(5));
        card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(leftLabel("HASŁO"));
        card.add(Box.createVerticalStrut(5));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(13));
        card.add(login);
        card.add(Box.createVerticalStrut(10));
        card.add(status);
        card.add(Box.createVerticalStrut(5));
        card.add(hint);
        background.add(card);
        setContentPane(background);
        background.animateCard(card);
    }

    private JLabel leftLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleInput(JTextField field) {
        field.setMaximumSize(new Dimension(340, 40));
        field.setBackground(PANEL_ALT);
        field.setForeground(TEXT);
        field.setCaretColor(accent);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(new LineBorder(BORDER, 1, true), new EmptyBorder(8, 11, 8, 11)));
    }

    private void showDesktop() {
        desktop = new AnimatedDesktop();
        JPanel shell = new JPanel(new BorderLayout());
        shell.add(desktop, BorderLayout.CENTER);
        shell.add(createTaskbar(), BorderLayout.SOUTH);
        setContentPane(shell);
        setTitle("Novara OS // Witaj, " + username + "!");
        buildDesktopIcons();
        buildStartMenu();
        desktop.addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) {
                if (startMenu != null) startMenu.setBounds(12, Math.max(12, desktop.getHeight() - 478), 350, 460);
            }
        });
        revalidate();
        repaint();
        SwingUtilities.invokeLater(this::showWelcome);
    }

    private void showWelcome() {
        JPanel toast = new JPanel(new BorderLayout());
        toast.setBackground(new Color(16, 24, 32, 235));
        toast.setBorder(new CompoundBorder(new LineBorder(accent, 1, true), new EmptyBorder(12, 16, 12, 16)));
        JLabel message = new JLabel("✦  Witaj, " + username + "! Miło Cię widzieć.");
        message.setForeground(TEXT);
        message.setFont(new Font("Segoe UI", Font.BOLD, 14));
        toast.add(message, BorderLayout.CENTER);
        toast.setSize(toast.getPreferredSize());
        int x = Math.max(20, desktop.getWidth() - toast.getWidth() - 24);
        toast.setLocation(x + 24, 24);
        desktop.add(toast, JLayeredPane.DRAG_LAYER);
        toast.setVisible(true);
        Timer slide = new Timer(15, null);
        final int[] step = {0};
        slide.addActionListener(e -> {
            step[0]++;
            toast.setLocation(x + Math.max(0, 24 - step[0] * 2), 24);
            if (step[0] >= 12) slide.stop();
        });
        slide.start();
        Timer dismiss = new Timer(4200, e -> { desktop.remove(toast); desktop.repaint(); });
        dismiss.setRepeats(false);
        dismiss.start();
    }

    private JPanel createTaskbar() {
        JPanel bar = new JPanel(new BorderLayout(8, 0));
        bar.setPreferredSize(new Dimension(getWidth(), 54));
        bar.setBackground(new Color(12, 17, 24));
        bar.setBorder(new MatteBorder(1, 0, 0, 0, BORDER));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 7));
        left.setOpaque(false);
        JButton start = styledButton("❖ NOVARA", accent, Color.BLACK);
        start.addActionListener(e -> toggleStartMenu());
        left.add(start);
        JButton search = styledButton("⌕  Szukaj / Uruchom", PANEL_ALT, TEXT);
        search.addActionListener(e -> openQuickRunDialog());
        left.add(search);
        taskbarApps = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 7));
        taskbarApps.setOpaque(false);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 7));
        right.setOpaque(false);
        clockLabel = new JLabel();
        clockLabel.setForeground(TEXT);
        clockLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        right.add(clockLabel);
        Timer timer = new Timer(1000, e -> clockLabel.setText(new SimpleDateFormat("HH:mm  •  dd.MM.yyyy").format(new Date())));
        timer.start();
        JButton clip = styledButton("▤ Schowek", PANEL_ALT, TEXT);
        clip.addActionListener(e -> launchApp("clipboard"));
        right.add(clip);
        JButton lock = styledButton("◉ Zablokuj", PANEL_ALT, TEXT);
        lock.addActionListener(e -> toggleLock());
        right.add(lock);
        bar.add(left, BorderLayout.WEST);
        bar.add(taskbarApps, BorderLayout.CENTER);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    private void buildDesktopIcons() {
        String[][] icons = {
            {"▣\nTerminal", "terminal"}, {"▤\nPliki", "files"}, {"◴\nMonitor", "sysmon"},
            {"▧\nNotatnik", "notes"}, {"◇\nSejf haseł", "vault"}, {"⌘\nDiagnostyka", "cyber"},
            {"⚙\nUstawienia", "settings"}, {"ⓘ\nO systemie", "about"}
        };
        int y = 22;
        for (String[] item : icons) {
            String[] lines = item[0].split("\\n");
            JButton button = new JButton("<html><center><font color='#a6ff00' size='5'>" + lines[0] + "</font><br>" + lines[1] + "</center></html>");
            button.setBounds(22, y, 116, 72);
            button.setForeground(TEXT);
            button.setBackground(new Color(17, 23, 32, 190));
            button.setFocusPainted(false);
            button.setBorder(new LineBorder(new Color(37, 49, 61, 190), 1, true));
            String key = item[1];
            button.addActionListener(e -> launchApp(key));
            desktop.add(button, JLayeredPane.DEFAULT_LAYER);
            y += 82;
        }
        JPanel welcome = new JPanel();
        welcome.setOpaque(true);
        welcome.setBackground(new Color(12, 18, 29, 205));
        welcome.setBorder(new CompoundBorder(new LineBorder(new Color(255,255,255,55), 1, true), new EmptyBorder(20, 24, 20, 24)));
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel("YOUR DESKTOP, YOUR RULES"); eyebrow.setForeground(accent); eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 11));
        JLabel hello = new JLabel("Witaj, " + username + "!"); hello.setForeground(TEXT); hello.setFont(new Font("Segoe UI", Font.BOLD, 30));
        JLabel info = new JLabel("Novara OS — Twoje aplikacje i narzędzia w jednym miejscu."); info.setForeground(MUTED);
        welcome.add(eyebrow); welcome.add(Box.createVerticalStrut(8)); welcome.add(hello); welcome.add(Box.createVerticalStrut(8)); welcome.add(info);
        welcome.setBounds(180, 34, 590, 150);
        desktop.add(welcome, JLayeredPane.DEFAULT_LAYER);
    }

    private void buildStartMenu() {
        startMenu = new JPanel(new BorderLayout(0, 10));
        startMenu.setBackground(PANEL);
        startMenu.setBorder(new CompoundBorder(new LineBorder(accent, 1), new EmptyBorder(14, 14, 14, 14)));
        JLabel heading = new JLabel("NOVARA // APLIKACJE"); heading.setForeground(accent); heading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        JLabel signedIn = new JLabel("Zalogowano jako " + username); signedIn.setForeground(MUTED); signedIn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        JPanel header = new JPanel(new GridLayout(2, 1)); header.setOpaque(false); header.add(heading); header.add(signedIn);
        startMenu.add(header, BorderLayout.NORTH);
        JPanel grid = new JPanel(new GridLayout(0, 2, 8, 8)); grid.setOpaque(false);
        String[][] apps = {{"Terminal","terminal"},{"Menedżer plików","files"},{"Monitor systemu","sysmon"},{"Notatnik","notes"},{"Sejf haseł","vault"},{"Diagnostyka","cyber"},{"Kalkulator","calc"},{"Schowek","clipboard"},{"Ustawienia","settings"},{"O systemie","about"}};
        for (String[] app : apps) {
            JButton button = styledButton(app[0], PANEL_ALT, TEXT);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.addActionListener(e -> { startMenu.setVisible(false); launchApp(app[1]); });
            grid.add(button);
        }
        startMenu.add(grid, BorderLayout.CENTER);
        JPanel footer = new JPanel(new GridLayout(1, 2, 8, 0)); footer.setOpaque(false);
        JButton lock = styledButton("Zablokuj", PANEL_ALT, TEXT); lock.addActionListener(e -> toggleLock());
        JButton exit = styledButton("Zamknij", new Color(140,35,45), Color.WHITE); exit.addActionListener(e -> dispose());
        footer.add(lock); footer.add(exit); startMenu.add(footer, BorderLayout.SOUTH);
        startMenu.setBounds(12, Math.max(12, desktop.getHeight()-478), 350, 460);
        startMenu.setVisible(false);
        desktop.add(startMenu, JLayeredPane.POPUP_LAYER);
    }

    private void toggleStartMenu() {
        boolean show = !startMenu.isVisible();
        if (show) startMenu.setBounds(12, desktop.getHeight()-478, 350, 460);
        startMenu.setVisible(show);
        if (show) startMenu.moveToFront();
    }

    /** Locks the session and requires the same demo password again to unlock. */
    private void toggleLock() {
        if (locked) return;
        locked = true;
        JPanel overlay = new JPanel(new GridBagLayout());
        overlay.setBackground(new Color(7, 10, 15, 242));
        JPanel box = new JPanel();
        box.setBackground(PANEL);
        box.setBorder(new CompoundBorder(new LineBorder(accent, 1), new EmptyBorder(28, 36, 28, 36)));
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("PULPIT ZABLOKOWANY"); label.setForeground(accent); label.setFont(new Font("Segoe UI", Font.BOLD, 19)); label.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel user = new JLabel("Użytkownik: " + username); user.setForeground(MUTED); user.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPasswordField password = new JPasswordField();
        password.setMaximumSize(new Dimension(260, 40));
        styleInput(password);
        password.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel status = new JLabel("Wpisz hasło, aby odblokować."); status.setForeground(MUTED); status.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton unlock = styledButton("ODBLOKUJ PULPIT", accent, Color.BLACK); unlock.setAlignmentX(Component.CENTER_ALIGNMENT);
        Runnable check = () -> {
            char[] entered = password.getPassword();
            boolean valid = Arrays.equals(entered, DEMO_PASSWORD.toCharArray());
            Arrays.fill(entered, '\0');
            password.setText("");
            if (valid) {
                desktop.remove(overlay);
                locked = false;
                desktop.repaint();
            } else {
                status.setText("Nieprawidłowe hasło.");
                password.requestFocusInWindow();
            }
        };
        unlock.addActionListener(e -> check.run());
        password.addActionListener(e -> check.run());
        box.add(label); box.add(Box.createVerticalStrut(10)); box.add(user); box.add(Box.createVerticalStrut(18)); box.add(password); box.add(Box.createVerticalStrut(10)); box.add(status); box.add(Box.createVerticalStrut(16)); box.add(unlock);
        overlay.add(box);
        overlay.setBounds(0, 0, desktop.getWidth(), desktop.getHeight());
        desktop.add(overlay, JLayeredPane.DRAG_LAYER);
        overlay.setVisible(true);
        password.requestFocusInWindow();
    }

    private void openQuickRunDialog() {
        String value = JOptionPane.showInputDialog(this, "Wpisz nazwę aplikacji: terminal, files, sysmon, notes, vault, calc, settings", "Novara • Uruchom", JOptionPane.PLAIN_MESSAGE);
        if (value != null && !value.trim().isEmpty()) launchApp(value.trim().toLowerCase());
    }

    private void launchApp(String key) {
        switch (key) {
            case "terminal": openWindow("Terminal Novara", 700, 450, buildTerminal()); break;
            case "files": openWindow("Menedżer plików", 720, 470, buildFileManager()); break;
            case "sysmon": openWindow("Monitor systemu", 620, 410, buildSystemMonitor()); break;
            case "notes": openWindow("Notatnik Novara", 560, 410, buildNotes()); break;
            case "vault": openWindow("Sejf haseł", 560, 390, buildVault()); break;
            case "cyber": openWindow("Diagnostyka sieci lokalnej", 580, 330, buildDiagnostics()); break;
            case "calc": openWindow("Kalkulator", 330, 420, buildCalculator()); break;
            case "clipboard": openWindow("Historia schowka", 470, 340, buildClipboard()); break;
            case "settings": openWindow("Personalizacja", 500, 360, buildSettings()); break;
            default: openWindow("O Novara OS", 480, 300, buildAbout()); break;
        }
    }

    private void openWindow(String title, int width, int height, JComponent content) {
        JInternalFrame frame = new JInternalFrame(title, true, true, true, true);
        frame.setSize(width, height);
        int offset = desktop.getAllFrames().length % 7 * 28;
        int targetX = Math.max(145, Math.min(160 + offset, desktop.getWidth() - width - 10));
        int targetY = Math.max(12, Math.min(30 + offset, desktop.getHeight() - height - 10));
        frame.setLocation(targetX, targetY);
        frame.setContentPane(content);
        frame.setBorder(new LineBorder(BORDER, 1));
        desktop.add(frame, JLayeredPane.PALETTE_LAYER);
        frame.setVisible(true);
        JButton taskButton = styledButton(title, PANEL_ALT, TEXT);
        taskButton.addActionListener(e -> { try { if (frame.isIcon()) frame.setIcon(false); frame.toFront(); frame.setSelected(true); } catch (Exception ignored) {} });
        taskbarApps.add(taskButton);
        taskbarApps.revalidate(); taskbarApps.repaint();
        frame.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override public void internalFrameClosed(javax.swing.event.InternalFrameEvent e) { taskbarApps.remove(taskButton); taskbarApps.revalidate(); taskbarApps.repaint(); }
        });
        try { frame.setSelected(true); } catch (Exception ignored) {}
        Dimension finalSize = new Dimension(width, height);
        frame.setSize(Math.max(180,width/3), Math.max(120,height/3));
        Timer animation = new Timer(12, null);
        final int[] step = {0};
        animation.addActionListener(e -> {
            step[0]++;
            double t = Math.min(1.0, step[0] / 14.0);
            double eased = 1 - Math.pow(1-t, 3);
            frame.setSize((int)(finalSize.width*eased), (int)(finalSize.height*eased));
            if (t >= 1) animation.stop();
        });
        animation.start();
    }

    private JPanel panel() { JPanel p=new JPanel(new BorderLayout(8,8)); p.setBackground(PANEL); p.setBorder(new EmptyBorder(10,10,10,10)); return p; }
    private JTextArea textArea(String value) { JTextArea a=new JTextArea(value); a.setBackground(new Color(7,10,15)); a.setForeground(TEXT); a.setCaretColor(accent); a.setFont(new Font("Consolas",Font.PLAIN,13)); a.setMargin(new Insets(10,10,10,10)); return a; }
    private JButton styledButton(String text, Color bg, Color fg) {
        JButton b=new JButton(text); b.setBackground(bg); b.setForeground(fg); b.setFocusPainted(false); b.setFont(new Font("Segoe UI",Font.BOLD,12));
        b.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(7,11,7,11))); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Color normal=bg; b.addMouseListener(new MouseAdapter(){ public void mouseEntered(MouseEvent e){ b.setBorder(new LineBorder(accent,1,true)); } public void mouseExited(MouseEvent e){ b.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(7,11,7,11))); b.setBackground(normal); }}); return b;
    }

    private JPanel buildTerminal() {
        JPanel p=panel(); JTextArea output=textArea("Novara OS • terminal demonstracyjny\nPolecenia lokalne: help, clear, sysinfo, date, whoami, ls, pwd, ip\nNie uruchamia dowolnych poleceń powłoki.\n\n"); output.setEditable(false);
        JTextField input=new JTextField(); input.setBackground(PANEL_ALT); input.setForeground(TEXT); input.setCaretColor(accent);
        input.addActionListener(e->{ String cmd=input.getText().trim(); input.setText(""); if(cmd.isEmpty())return; output.append("novara@"+username+":~$ "+cmd+"\n");
            switch(cmd.toLowerCase()) {
                case "help": output.append("help, clear, sysinfo, date, whoami, ls, pwd, ip\n\n"); break;
                case "clear": output.setText(""); break;
                case "sysinfo": output.append("OS: "+System.getProperty("os.name")+" "+System.getProperty("os.arch")+"\nJava: "+System.getProperty("java.version")+"\nCPU threads: "+Runtime.getRuntime().availableProcessors()+"\n\n"); break;
                case "date": output.append(new Date()+"\n\n"); break;
                case "whoami": output.append(username+"\n\n"); break;
                case "pwd": output.append(new File(System.getProperty("user.home")).getAbsolutePath()+"\n\n"); break;
                case "ls": { File[] files=new File(System.getProperty("user.home")).listFiles(); if(files!=null)for(File f:files)output.append((f.isDirectory()?"[DIR] ":"      ")+f.getName()+"\n"); output.append("\n"); break; }
                case "ip": try { output.append("Adres lokalny: "+InetAddress.getLocalHost().getHostAddress()+"\n\n"); } catch(Exception ex){output.append("Nie można odczytać adresu lokalnego.\n\n");} break;
                default: output.append("Nieznane polecenie. Wpisz help.\n\n");
            }
        });
        p.add(new JScrollPane(output),BorderLayout.CENTER); p.add(input,BorderLayout.SOUTH); return p;
    }

    private JPanel buildFileManager() {
        JPanel p=panel(); File[] current={new File(System.getProperty("user.home"))}; JTextField path=new JTextField(current[0].getAbsolutePath()); path.setEditable(false); path.setBackground(PANEL_ALT); path.setForeground(TEXT);
        DefaultListModel<String> model=new DefaultListModel<>(); JList<String> list=new JList<>(model); list.setBackground(PANEL_ALT); list.setForeground(TEXT);
        Runnable refresh=()->{model.clear(); path.setText(current[0].getAbsolutePath()); if(current[0].getParentFile()!=null)model.addElement("📁 .."); File[] fs=current[0].listFiles(); if(fs!=null){java.util.Arrays.sort(fs,(a,b)->a.isDirectory()!=b.isDirectory()?(a.isDirectory()?-1:1):a.getName().compareToIgnoreCase(b.getName()));for(File f:fs)model.addElement((f.isDirectory()?"📁 ":"📄 ")+f.getName());}};
        list.addMouseListener(new MouseAdapter(){public void mouseClicked(MouseEvent e){if(e.getClickCount()!=2)return; String s=list.getSelectedValue();if(s==null)return;if(s.equals("📁 ..")){current[0]=current[0].getParentFile();refresh.run();return;} File f=new File(current[0],s.substring(3));if(f.isDirectory()){current[0]=f;refresh.run();}else try{Desktop.getDesktop().open(f);}catch(Exception ex){JOptionPane.showMessageDialog(p,"Nie można otworzyć pliku: "+ex.getMessage());}}});
        JButton home=styledButton("⌂ Home",PANEL_ALT,TEXT);home.addActionListener(e->{current[0]=new File(System.getProperty("user.home"));refresh.run();}); JPanel top=new JPanel(new BorderLayout(8,0));top.setOpaque(false);top.add(home,BorderLayout.WEST);top.add(path,BorderLayout.CENTER);p.add(top,BorderLayout.NORTH);p.add(new JScrollPane(list),BorderLayout.CENTER);refresh.run();return p;
    }

    private JPanel buildSystemMonitor() {
        JPanel p=new JPanel(new GridLayout(0,1,10,10));p.setBackground(PANEL);p.setBorder(new EmptyBorder(15,15,15,15));
        Runtime rt=Runtime.getRuntime(); File root=new File(System.getProperty("user.home")); long total=root.getTotalSpace()/(1024*1024*1024), free=root.getFreeSpace()/(1024*1024*1024);
        p.add(metric("SYSTEM",""+System.getProperty("os.name")+" / "+System.getProperty("os.arch")+" • Java "+System.getProperty("java.version")));
        p.add(metric("CPU","Dostępne wątki logiczne: "+rt.availableProcessors()));
        p.add(metric("PAMIĘĆ JVM","Używane: "+(rt.totalMemory()-rt.freeMemory())/(1024*1024)+" MB / przydzielone: "+rt.totalMemory()/(1024*1024)+" MB"));
        p.add(metric("DYSK DOMOWY","Wolne miejsce: "+free+" GB z "+total+" GB")); return p;
    }
    private JPanel metric(String title,String value){JPanel c=new JPanel(new BorderLayout(0,6));c.setBackground(PANEL_ALT);c.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(12,14,12,14)));JLabel t=new JLabel(title);t.setForeground(accent);t.setFont(new Font("Segoe UI",Font.BOLD,11));JLabel v=new JLabel(value);v.setForeground(TEXT);c.add(t,BorderLayout.NORTH);c.add(v,BorderLayout.CENTER);return c;}

    private JPanel buildNotes(){JPanel p=panel();JTextArea area=textArea(notes);area.setLineWrap(true);area.setWrapStyleWord(true);JButton save=styledButton("Zapisz notatkę w tej sesji",accent,Color.BLACK);save.addActionListener(e->{notes=area.getText();clipboardHistory.add(0,notes.substring(0,Math.min(60,notes.length())));JOptionPane.showMessageDialog(p,"Notatka zapisana w pamięci sesji.");});p.add(new JScrollPane(area),BorderLayout.CENTER);p.add(save,BorderLayout.SOUTH);return p;}

    private JPanel buildVault(){JPanel p=panel();DefaultListModel<String> model=new DefaultListModel<>();JList<String> list=new JList<>(model);list.setBackground(PANEL_ALT);list.setForeground(TEXT);JTextField service=new JTextField();service.setToolTipText("Nazwa usługi");JPasswordField secret=new JPasswordField();secret.setToolTipText("Hasło (przechowywane tylko w pamięci tej sesji)");JButton add=styledButton("＋ Dodaj",accent,Color.BLACK);add.addActionListener(e->{String s=service.getText().trim();String v=new String(secret.getPassword());if(!s.isEmpty()&&!v.isEmpty()){vault.put(s,v);model.addElement(s+"  ••••••••");service.setText("");secret.setText("");}});JButton reveal=styledButton("Pokaż zaznaczone",PANEL_ALT,TEXT);reveal.addActionListener(e->{int i=list.getSelectedIndex();if(i>=0){String key=java.util.Collections.list(model.elements()).get(i).split("  •")[0];JOptionPane.showMessageDialog(p,vault.get(key),key,JOptionPane.INFORMATION_MESSAGE);}});JPanel bottom=new JPanel(new GridLayout(1,3,6,0));bottom.setOpaque(false);bottom.add(service);bottom.add(secret);bottom.add(add);p.add(new JLabel("Dane są tylko w pamięci aplikacji — nie wpisuj prawdziwych haseł."),BorderLayout.NORTH);p.add(new JScrollPane(list),BorderLayout.CENTER);JPanel actions=new JPanel(new BorderLayout(6,0));actions.setOpaque(false);actions.add(bottom,BorderLayout.CENTER);actions.add(reveal,BorderLayout.EAST);p.add(actions,BorderLayout.SOUTH);return p;}

    private JPanel buildDiagnostics(){JPanel p=panel();JTextArea info=textArea("Diagnostyka lokalna\n\nTa aplikacja nie skanuje portów ani zdalnych hostów.\n\nSystem: "+System.getProperty("os.name")+"\nUżytkownik sesji: "+username+"\nJava: "+System.getProperty("java.version")+"\nWątki CPU: "+Runtime.getRuntime().availableProcessors()+"\n");info.setEditable(false);p.add(info,BorderLayout.CENTER);JButton ip=styledButton("Pokaż lokalny adres",accent,Color.BLACK);ip.addActionListener(e->{try{JOptionPane.showMessageDialog(p,InetAddress.getLocalHost().getHostAddress(),"Adres lokalny",JOptionPane.INFORMATION_MESSAGE);}catch(Exception ex){JOptionPane.showMessageDialog(p,"Adres lokalny niedostępny.");}});p.add(ip,BorderLayout.SOUTH);return p;}

    private JPanel buildCalculator(){JPanel p=panel();JTextField display=new JTextField("0");display.setHorizontalAlignment(JTextField.RIGHT);display.setFont(new Font("Consolas",Font.BOLD,25));display.setEditable(false);display.setBackground(PANEL_ALT);display.setForeground(accent);JPanel grid=new JPanel(new GridLayout(4,4,6,6));grid.setOpaque(false);String[] keys={"7","8","9","/","4","5","6","*","1","2","3","-","C","0","=","+"};double[] first={0};String[] op={""};boolean[] fresh={true};for(String key:keys){JButton b=styledButton(key,PANEL_ALT,TEXT);b.setFont(new Font("Segoe UI",Font.BOLD,17));b.addActionListener(e->{if(key.matches("[0-9]")){display.setText(fresh[0]?key:display.getText()+key);fresh[0]=false;}else if(key.equals("C")){display.setText("0");first[0]=0;op[0]="";fresh[0]=true;}else if(key.equals("=")){try{double second=Double.parseDouble(display.getText()),result=second;switch(op[0]){case "+":result=first[0]+second;break;case "-":result=first[0]-second;break;case "*":result=first[0]*second;break;case "/":if(second==0)throw new ArithmeticException();result=first[0]/second;break;}display.setText(String.valueOf(result));fresh[0]=true;}catch(Exception ex){display.setText("Błąd");fresh[0]=true;}}else{first[0]=Double.parseDouble(display.getText());op[0]=key;fresh[0]=true;}});grid.add(b);}p.add(display,BorderLayout.NORTH);p.add(grid,BorderLayout.CENTER);return p;}

    private JPanel buildClipboard(){JPanel p=panel();DefaultListModel<String> model=new DefaultListModel<>();for(String s:clipboardHistory)model.addElement(s);JList<String> list=new JList<>(model);list.setBackground(PANEL_ALT);list.setForeground(TEXT);JButton copy=styledButton("Kopiuj zaznaczone",accent,Color.BLACK);copy.addActionListener(e->{if(list.getSelectedValue()!=null){Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new java.awt.datatransfer.StringSelection(list.getSelectedValue()),null);}});p.add(new JLabel("Historia lokalna tej sesji:"),BorderLayout.NORTH);p.add(new JScrollPane(list),BorderLayout.CENTER);p.add(copy,BorderLayout.SOUTH);return p;}

    private JPanel buildSettings(){JPanel p=new JPanel(new GridLayout(0,1,10,10));p.setBackground(PANEL);p.setBorder(new EmptyBorder(18,18,18,18));JLabel info=new JLabel("Wybierz kolor akcentu — zmiana aktualizuje tło pulpitu.");info.setForeground(TEXT);p.add(info);String[] labels={"Veltrix Lime","Cyber Cyan","Novara Violet","Sunset Orange"};Color[] colors={new Color(166,255,0),new Color(68,221,255),new Color(179,102,255),new Color(255,145,65)};for(int i=0;i<labels.length;i++){Color c=colors[i];JButton b=styledButton(labels[i],PANEL_ALT,c);b.addActionListener(e->{accent=c;desktop.setAccent(c);});p.add(b);}return p;}

    private JPanel buildAbout(){JPanel p=panel();JLabel title=new JLabel("NOVARA OS // VELTRIX EDITION");title.setForeground(accent);title.setFont(new Font("Segoe UI",Font.BOLD,18));JTextArea desc=textArea("Samodzielne, demonstracyjne środowisko pulpitu Java Swing.\n\nZawiera pulpit z oknami wewnętrznymi, terminal z ograniczonym zestawem poleceń lokalnych, menedżer plików, monitor systemu, notatnik, sejf sesyjny, kalkulator, schowek oraz animowane logowanie i tło reagujące na kursor.\n\nTo aplikacja użytkownika, nie system operacyjny.");desc.setEditable(false);desc.setLineWrap(true);desc.setWrapStyleWord(true);p.add(title,BorderLayout.NORTH);p.add(new JScrollPane(desc),BorderLayout.CENTER);return p;}

    private static class AnimatedBackground extends JPanel {
        private Point cursor=new Point(-500,-500); private double phase; private final Timer timer;
        AnimatedBackground(){setOpaque(true);addMouseMotionListener(new MouseMotionAdapter(){public void mouseMoved(MouseEvent e){cursor=e.getPoint();}public void mouseDragged(MouseEvent e){cursor=e.getPoint();}});timer=new Timer(25,e->{phase+=0.025;repaint();});timer.start();}
        void animateCard(JComponent card){card.setVisible(false);Timer t=new Timer(25,null);final int[] n={0};t.addActionListener(e->{n[0]++;card.setVisible(true);card.repaint();if(n[0]>=18)t.stop();});t.setInitialDelay(120);t.start();}
        protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g.create();g2.setRenderingHint(RenderingHints.KEY_RENDERING,RenderingHints.VALUE_RENDER_QUALITY);g2.fillRect(0,0,getWidth(),getHeight());g2.setPaint(new GradientPaint(0,0,new Color(7,10,15),getWidth(),getHeight(),new Color(20,32,48)));g2.fillRect(0,0,getWidth(),getHeight());int hue=(int)((phase*30)%360);Color glow=Color.getHSBColor(hue/360f,.72f,1f);float radius=Math.max(230,Math.min(getWidth(),getHeight())*.46f);g2.setPaint(new RadialGradientPaint(cursor,radius,new float[]{0f,.35f,1f},new Color[]{new Color(glow.getRed(),glow.getGreen(),glow.getBlue(),95),new Color(glow.getRed(),glow.getGreen(),glow.getBlue(),32),new Color(glow.getRed(),glow.getGreen(),glow.getBlue(),0)}));g2.fill(new Ellipse2D.Double(cursor.x-radius,cursor.y-radius,radius*2,radius*2));g2.setColor(new Color(220,240,255,22));for(int i=0;i<24;i++){int x=(i*139+45)%Math.max(1,getWidth());int y=(int)((i*83+phase*18)%Math.max(1,getHeight()));g2.fillOval(x,y,2+(i%3),2+(i%3));}g2.dispose();}
    }

    private class AnimatedDesktop extends JDesktopPane {
        private Point cursor=new Point(-500,-500); private Color glowColor=new Color(166,255,0); private final Timer timer;
        AnimatedDesktop(){setOpaque(true);setBackground(BG);addMouseMotionListener(new MouseMotionAdapter(){public void mouseMoved(MouseEvent e){cursor=e.getPoint();}public void mouseDragged(MouseEvent e){cursor=e.getPoint();}});timer=new Timer(30,e->repaint());timer.start();}
        void setAccent(Color c){glowColor=c;repaint();}
        protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g.create();g2.setRenderingHint(RenderingHints.KEY_RENDERING,RenderingHints.VALUE_RENDER_QUALITY);g2.setPaint(new GradientPaint(0,0,new Color(7,10,15),getWidth(),getHeight(),new Color(16,26,36)));g2.fillRect(0,0,getWidth(),getHeight());float r=300;g2.setPaint(new RadialGradientPaint(cursor,r,new float[]{0f,.45f,1f},new Color[]{new Color(glowColor.getRed(),glowColor.getGreen(),glowColor.getBlue(),70),new Color(glowColor.getRed(),glowColor.getGreen(),glowColor.getBlue(),20),new Color(glowColor.getRed(),glowColor.getGreen(),glowColor.getBlue(),0)}));g2.fill(new Ellipse2D.Double(cursor.x-r,cursor.y-r,r*2,r*2));g2.setColor(new Color(glowColor.getRed(),glowColor.getGreen(),glowColor.getBlue(),18));g2.setFont(new Font("Segoe UI",Font.BOLD,66));String mark="NOVARA // OS";FontMetrics fm=g2.getFontMetrics();g2.drawString(mark,(getWidth()-fm.stringWidth(mark))/2,(getHeight()+fm.getAscent())/2);g2.dispose();}
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> { NovaraOS os=new NovaraOS(); os.setVisible(true); });
    }
}
