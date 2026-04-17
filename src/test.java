import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class test {
    public static void main(String[] args) throws IOException {
        Scanner pipe = new Scanner(System.in);
        String menu = safeinput.getRegExString(pipe,
                "Enter a command to put into the list [A = add] [D = delete] [I = insert] [P = print] [Q = quit] [M = move] [C = clear] [O = open file] [S = save file]",
                "[AaDdIiPpQqMmOoSsCcVv]");
        System.out.println("Menu choice: " + menu);

        if  (menu.equals("A")) {
            openfile(pipe, new ArrayList<String>());
        }

    }
    public static void openfile(Scanner pipe, ArrayList<String> list) {
        javax.swing.JFrame frame = new javax.swing.JFrame();
        frame.setAlwaysOnTop(true); // Forces the window to the front
        frame.setVisible(false);    // Keep the frame itself invisible


        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(null);

        if  (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());
        } else {
            System.out.println("File selection cancelled.");
        }

    }
}
