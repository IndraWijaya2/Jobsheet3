import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Vector;

public class ClientGUI extends JFrame {
    private JTextField txtX, txtY;
    private JComboBox<String> comboOperasi;
    private JLabel lblHasil;
    private XmlRpcClient client;

    public ClientGUI() throws MalformedURLException {
        // Ganti IP dengan alamat server kamu
        String serverUrl = "http://172.16.180.175:1717/RPC2";
        client = new XmlRpcClient(serverUrl);

        setTitle("Kalkulator Client XML-RPC");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl1 = new JLabel("Nilai X:");
        lbl1.setBounds(30, 30, 80, 25);
        add(lbl1);

        txtX = new JTextField();
        txtX.setBounds(120, 30, 150, 25);
        add(txtX);

        JLabel lbl2 = new JLabel("Nilai Y:");
        lbl2.setBounds(30, 70, 80, 25);
        add(lbl2);

        txtY = new JTextField();
        txtY.setBounds(120, 70, 150, 25);
        add(txtY);

        comboOperasi = new JComboBox<>(new String[]{"Penjumlahan", "Pengurangan", "Perkalian", "Pembagian"});
        comboOperasi.setBounds(30, 110, 240, 25);
        add(comboOperasi);

        JButton btnHitung = new JButton("Hitung");
        btnHitung.setBounds(280, 110, 80, 25);
        add(btnHitung);

        lblHasil = new JLabel("Hasil: ");
        lblHasil.setBounds(30, 160, 300, 25);
        add(lblHasil);

        // Event tombol hitung
        btnHitung.addActionListener((ActionEvent e) -> hitung());
    }

    private void hitung() {
        try {
            int x = Integer.parseInt(txtX.getText());
            int y = Integer.parseInt(txtY.getText());
            Vector<Integer> params = new Vector<>();
            params.add(x);
            params.add(y);

            String operasi = (String) comboOperasi.getSelectedItem();
            String method = "";

            switch (operasi) {
                case "Penjumlahan":
                    method = "server.hitungPenjumlahan";
                    break;
                case "Pengurangan":
                    method = "server.hitungPengurangan";
                    break;
                case "Perkalian":
                    method = "server.hitungPerkalian";
                    break;
                case "Pembagian":
                    method = "server.hitungPembagian";
                    break;
            }

            int hasil = (int) client.execute(method, params);
            lblHasil.setText("Hasil: " + hasil);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Input harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (XmlRpcException | IOException ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan koneksi ke server!", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) throws MalformedURLException {
        SwingUtilities.invokeLater(() -> {
            try {
                new ClientGUI().setVisible(true);
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        });
    }
}
