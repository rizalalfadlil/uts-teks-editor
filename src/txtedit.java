import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class txtedit {
    static LinkedList<String> kata = new LinkedList<>();
    static LinkedList<String> redoStack = new LinkedList<>();
    static Scanner input = new Scanner(System.in);

    static void write() {
        System.out.print("teks: ");
        LinkedList<String> reversed = new LinkedList<>(kata);
        Collections.reverse(reversed);
        System.out.println(String.join(" ", reversed));
        System.out.print("Masukkan kata: ");
        String k = input.nextLine();
        switch (k) {
            case "/z":
                undo();
                break;
            case "/y":
                redo();
                break;
            case "/h":
                help();
                break;
            case "/o":
                peek();
                break;
            case "/q":
                System.out.println("Keluar dari editor.");
                System.exit(0);
                break;

            default:
                kata.addFirst(k);
                redoStack.clear();
        }
        System.out.println();
        write();
    }

    static void help() {
        System.out.println();
        System.out.println("--- Panduan Editor Teks ---");
        System.out.println("/z - Batalkan Kata Terakhir (Undo)");
        System.out.println("/y - Kembalikan Kata yang Dibatalkan (Redo)");
        System.out.println("/o - Lihat Kata Terakhir");
        System.out.println("/h - Tampilkan Bantuan");
        System.out.println("/q - Keluar dari Editor");

    }

    static void peek() {
        if (!kata.isEmpty()) {
            System.out.println("Kata terakhir: " + kata.peekFirst());
        }
    }

    static void undo() {
        if (!kata.isEmpty()) {
            String removed = kata.removeFirst();
            System.out.println("Undo : " + removed);
            redoStack.addFirst(removed);
        } else {
            System.out.println("Undo : Tidak ada kata yang dapat di-undo.");
        }
    }

    static void redo() {
        if (!redoStack.isEmpty()) {
            String k = redoStack.removeFirst();
            System.out.println("Redo : " + k);
            kata.addFirst(k);
        } else {
            System.out.println("Redo : Tidak ada kata yang dapat di-redo.");
        }
    }

    public static void main(String[] args) {
        help();
        System.out.println();
        write();
    }
}
