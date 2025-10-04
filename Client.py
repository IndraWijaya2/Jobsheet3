import tkinter as tk
from tkinter import messagebox
import xmlrpc.client

class ClientGUI:
    def __init__(self, root):
        self.root = root
        self.root.title("Kalkulator Client-Server (XML-RPC)")
        self.root.geometry("300x400")
        self.root.resizable(False, False)
        self.root.config(bg="#eaeaea")

        try:
            self.server = xmlrpc.client.ServerProxy("http://172.16.180.175:1717/RPC2")
        except Exception as e:
            messagebox.showerror("Error", f"Gagal konek ke server: {e}")

        # Display layar kalkulator
        self.display = tk.Entry(root, font=("Arial", 20), bd=8, relief="sunken", justify="right")
        self.display.pack(fill="both", padx=10, pady=10, ipady=8)

        # Simpan ekspresi sementara
        self.expression = ""

        # Frame tombol
        btn_frame = tk.Frame(root, bg="#eaeaea")
        btn_frame.pack()

        # Tombol angka & operasi
        buttons = [
            ("7", 0, 0), ("8", 0, 1), ("9", 0, 2), ("÷", 0, 3),
            ("4", 1, 0), ("5", 1, 1), ("6", 1, 2), ("×", 1, 3),
            ("1", 2, 0), ("2", 2, 1), ("3", 2, 2), ("-", 2, 3),
            ("0", 3, 0), ("C", 3, 1), ("=", 3, 2), ("+", 3, 3),
        ]

        for (text, row, col) in buttons:
            action = lambda t=text: self.on_button_click(t)
            tk.Button(btn_frame, text=text, width=5, height=2, font=("Arial", 14),
                      command=action).grid(row=row, column=col, padx=5, pady=5)

    def on_button_click(self, char):
        if char == "C":
            self.expression = ""
            self.display.delete(0, tk.END)
        elif char == "=":
            self.calculate()
        else:
            self.expression += char
            self.display.delete(0, tk.END)
            self.display.insert(tk.END, self.expression)

    def calculate(self):
        try:
            # Parsing ekspresi sederhana
            if "+" in self.expression:
                x, y = map(int, self.expression.split("+"))
                hasil = self.server.server.hitungPenjumlahan(x, y)
            elif "-" in self.expression:
                x, y = map(int, self.expression.split("-"))
                hasil = self.server.server.hitungPengurangan(x, y)
            elif "×" in self.expression:
                x, y = map(int, self.expression.split("×"))
                hasil = self.server.server.hitungPerkalian(x, y)
            elif "÷" in self.expression:
                x, y = map(int, self.expression.split("÷"))
                hasil = self.server.server.hitungPembagian(x, y)
            else:
                hasil = "Error"

            self.display.delete(0, tk.END)
            self.display.insert(tk.END, str(hasil))
            self.expression = str(hasil)

        except Exception as e:
            messagebox.showerror("Error", f"Perhitungan gagal: {e}")
            self.display.delete(0, tk.END)
            self.expression = ""

if __name__ == "__main__":
    root = tk.Tk()
    app = ClientGUI(root)
    root.mainloop()
