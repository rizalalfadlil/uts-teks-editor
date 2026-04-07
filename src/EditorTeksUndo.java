import java.util.LinkedList;
import java.util.Scanner;

public class EditorTeksUndo {
    // Menggunakan LinkedList untuk mengimplementasikan Stack
    private LinkedList<String> stackKata = new LinkedList<>();
    private Scanner input = new Scanner(System.in);

    // a. Menambahkan kata (Push)
    public void tambahKata() {
        System.out.print("Masukkan kata: ");
        String kata = input.nextLine();
        stackKata.addFirst(kata);
        System.out.println("Kata '" + kata + "' ditambahkan.");
    }

    // b. Melakukan undo (Pop: menghapus kata terakhir)
    public void undo() {
        if (!stackKata.isEmpty()) {
            String removed = stackKata.removeFirst();
            System.out.println("Undo berhasil: Kata '" + removed + "' dihapus.");
        } else {
            System.out.println("Gagal Undo: Tidak ada kata untuk dihapus.");
        }
    }

    // c. Menampilkan seluruh kata
    public void tampilkanSemua() {
        System.out.println("Isi Editor saat ini: " + stackKata);
    }

    // d. Menampilkan kata terakhir tanpa menghapusnya (Peek)
    public void lihatKataTerakhir() {
        if (!stackKata.isEmpty()) {
            System.out.println("Kata terakhir: " + stackKata.peekFirst());
        } else {
            System.out.println("Editor kosong.");
        }
    }

    public static void main(String[] args) {
        EditorTeksUndo editor = new EditorTeksUndo();
        
        // b. Simulasi minimal 5 kata [cite: 14]
        System.out.println("--- Simulasi Input 5 Kata ---");
        editor.tambahKata();
        editor.tambahKata();
        editor.tambahKata();
        editor.tambahKata();
        editor.tambahKata();


        System.out.println("\n--- Kondisi Sekarang ---");
        editor.tampilkanSemua();
        editor.lihatKataTerakhir();

        System.out.println("\n--- Simulasi Operasi Undo ---");
        editor.undo();
        editor.tampilkanSemua();
        editor.lihatKataTerakhir();
    }
}