import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class listmenu {
    static boolean dirty = false;

    public static void main(String[] args) throws IOException {
        boolean done = false;
        Scanner pipe = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        do {
            try {
                String menu = safeinput.getRegExString(pipe,
                        "Enter a command to put into the list [A = add] [D = delete] [I = insert] [V = view] [Q = quit] [M = move] [C = clear] [O = open file] [S = save file]",
                        "[AaDdIiQqMmOoSsCcVv]");

                switch (menu.toUpperCase()) {
                    case "A":
                        addItem(pipe, list);
                        dirty = true;
                        break;

                    case "D":
                        deleteItem(pipe, list);
                        dirty = true;
                        break;

                    case "I":
                        insertItem(pipe, list);
                        dirty = true;
                        break;

                    case "V":
                        printList(list);
                        break;

                    case "Q":
                        if (dirty) {
                            boolean confirm = safeinput.getYNConfirm(pipe, "You have unsaved changes. Do you want to Save");
                            if (confirm) {
                                saveFile(pipe, list);
                            }
                        }
                        done = quitProgram(pipe);
                        break;

                    case "M":
                        moveItem(pipe, list);
                        dirty = true;
                        break;
                    case "C":
                        clearList(list);
                        dirty = true;
                        break;

                    case "O":
                        if (dirty) {
                            boolean confirm = safeinput.getYNConfirm(pipe, "You have unsaved changes. Do you want to Save");
                            if (confirm) {
                                saveFile(pipe, list);
                            }
                        }
                        openfile(pipe, list);
                        break;

                    case "S":
                        saveFile(pipe, list);
                        break;

                }

                System.out.println("List is: " + list);

            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }



        } while (!done);
    }


    public static void addItem(Scanner pipe, ArrayList<String> list) {
        String add = safeinput.getNonZeroLenString(pipe, "Enter a string to add to the list");
        list.add(add);
    }


    public static void deleteItem(Scanner pipe, ArrayList<String> list) {
        if (list.size() == 0) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        displayIndexedList(list);
        int delete = safeinput.getRangedInt(pipe,
                "Enter the index of the string to delete",
                0, list.size() - 1);
        list.remove(delete);
    }


    public static void insertItem(Scanner pipe, ArrayList<String> list) {
        if (list.size() == 0) {
            System.out.println("List is empty. Inserting at index 0.");
            String insertString = safeinput.getNonZeroLenString(pipe, "Enter a string to insert");
            list.add(insertString);
            return;
        }

        displayIndexedList(list);
        int insertIndex = safeinput.getRangedInt(pipe,
                "Enter the index of the string to insert",
                0, list.size() - 1);

        String insertString = safeinput.getNonZeroLenString(pipe, "Enter a string to insert into the list");
        list.add(insertIndex, insertString);
    }


    public static void printList(ArrayList<String> list) {
        System.out.println("List is: " + list);
    }


    public static boolean quitProgram(Scanner pipe) {
        boolean confirm = safeinput.getYNConfirm(pipe, "Are you sure you want to quit?");
        return confirm;
    }


    public static void displayIndexedList(ArrayList<String> list) {
        System.out.println("List is: " + list);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + ": " + list.get(i));
        }
    }

    public static void clearList(ArrayList<String> list) {
        list.clear();
    }


    public static void moveItem(Scanner pipe, ArrayList<String> list) {
        if (list.size() == 0) {
            System.out.println("List is empty. Nothing to move.");
            return;
        }

        displayIndexedList(list);
        int fromIndex = safeinput.getRangedInt(pipe,
                "Enter the index of the string to move",
                0, list.size() - 1);

        displayIndexedList(list);
        int toIndex = safeinput.getRangedInt(pipe,
                "Enter the index to move the string to",
                0, list.size() - 1);

        String itemToMove = list.remove(fromIndex);
        list.add(toIndex, itemToMove);
    }
    public static void openfile(Scanner pipe, ArrayList<String> list) throws IOException {
        if (dirty) {
            boolean confirm = safeinput.getYNConfirm(pipe, "You have unsaved changes. Do you want to Save");
            if (confirm) {
                saveFile(pipe, list);
            }

        }

        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());

            try (BufferedReader reader = new BufferedReader(new java.io.FileReader(selectedFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] words = line.split("\\s+");
                    for (String word : words) {
                        list.add(word);
                    }
                }
                System.out.println("File loaded successfully. List is now: " + list);
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }

        } else {
            System.out.println("File selection cancelled.");
        }


    }
    public static void saveFile(Scanner pipe, ArrayList<String> list) throws IOException {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                System.out.println("Selected file: " + selectedFile.getAbsolutePath());

                try (java.io.FileWriter writer = new java.io.FileWriter(selectedFile)) {
                    for (String item : list) {
                        writer.write(item + "\n");
                    }
                    System.out.println("File saved successfully.");
                    dirty = false;
                } catch (IOException e) {
                    System.out.println("Error writing to file: " + e.getMessage());
                }

            } else {
                System.out.println("File save cancelled.");
            }
    }





}
