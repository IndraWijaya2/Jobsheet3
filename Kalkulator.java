public class Kalkulator {
    int hasil = 0;

    public int hitungPenjumlahan(int x, int y) {
        hasil = x + y;
        logToGUI(x + " + " + y + " = " + hasil);
        return hasil;
    }

    public int hitungPengurangan(int x, int y) {
        hasil = x - y;
        logToGUI(x + " - " + y + " = " + hasil);
        return hasil;
    }

    public int hitungPerkalian(int x, int y) {
        hasil = x * y;
        logToGUI(x + " * " + y + " = " + hasil);
        return hasil;
    }

    public int hitungPembagian(int x, int y) {
        hasil = x / y;
        logToGUI(x + " / " + y + " = " + hasil);
        return hasil;
    }

    // method tambahan untuk log ke MainGUI
    private void logToGUI(String msg) {
        if (MainGUI.getInstance() != null) {
            MainGUI.getInstance().log("Operasi: " + msg);
        }
        System.out.println(msg); // tetap log ke console juga
    }
}