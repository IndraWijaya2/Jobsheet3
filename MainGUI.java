import org.apache.xmlrpc.WebServer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {
    private WebServer server;
    private JTextArea logArea;
    private JButton btnStart, btnStop;

    // static reference agar bisa dipanggil dari Kalkulator
    private static MainGUI instance;

    public MainGUI() {
        instance = this; // simpan instance GUI

        setTitle("XML-RPC Server");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel tombol
        JPanel panelBtn = new JPanel();
        btnStart = new JButton("Start Server");
        btnStop = new JButton("Stop Server");
        btnStop.setEnabled(false);

        panelBtn.add(btnStart);
        panelBtn.add(btnStop);
        add(panelBtn, BorderLayout.NORTH);

        // Log area
        logArea = new JTextArea();
        logArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(logArea);
        add(scroll, BorderLayout.CENTER);

        // Action start
        btnStart.addActionListener((ActionEvent e) -> {
            try {
                server = new WebServer(1717);
                server.addHandler("server", new Kalkulator());
                server.start();

                log("Server berjalan pada port 1717...");
                btnStart.setEnabled(false);
                btnStop.setEnabled(true);
            } catch (Exception ex) {
                log("Gagal menjalankan server: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Action stop
        btnStop.addActionListener((ActionEvent e) -> {
            if (server != null) {
                server.shutdown();
                log("Server dimatikan.");
                btnStart.setEnabled(true);
                btnStop.setEnabled(false);
            }
        });
    }

    // method log yang bisa dipanggil dari Kalkulator
    public void log(String message) {
        logArea.append(message + "\n");
    }

    // akses global ke MainGUI
    public static MainGUI getInstance() {
        return instance;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}