import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class lab5_08 {
    public static void main(String[] args) {

        // สร้าง JFrame
        JFrame frame = new JFrame("Phadungsak Ngamchaem 68160032 N15");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);       // ตัดบรรทัดอัตโนมัติ
        textArea.setWrapStyleWord(true);  // ตัดตามคำ

        JMenuBar menuBar = new JMenuBar();
        JMenu menuFilesave = new JMenu("File");
        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSave2 = new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Quit");

        menuFilesave.add(itemNew);
        menuFilesave.add(itemOpen);
        menuFilesave.add(itemSave);
        menuFilesave.add(itemSave2);
        menuFilesave.add(itemExit);
        menuBar.add(menuFilesave);
        frame.setJMenuBar(menuBar);








        // ใส่ ScrollBar
        JScrollPane scrollPane = new JScrollPane(textArea);


        frame.add(scrollPane, BorderLayout.CENTER);

        // เหตุการณ์เมื่อกดปุ่ม
        itemNew.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textArea.setText("");

                frame.setTitle("Phadungsak Ngamchaem 68160032 N15");

                textArea.setCaretPosition(0);
            }
        });


        itemOpen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File file = fileChooser.getSelectedFile();

                    try {
                        BufferedReader reader = new BufferedReader(
                                new FileReader(file)
                        );

                        textArea.setText(""); // ล้างข้อความเก่า
                        String line;

                        while ((line = reader.readLine()) != null) {
                            textArea.append(line + "\n");
                        }

                        reader.close();

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(
                                frame,
                                "Cannot read file.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        });
        itemSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                File currentFile = null;
                if (currentFile == null) {
                    JFileChooser fileChooser = new JFileChooser();
                    int option = fileChooser.showSaveDialog(frame);

                    if (option == JFileChooser.APPROVE_OPTION) {
                        currentFile = fileChooser.getSelectedFile();
                    } else {
                        return;
                    }
                }

                try {
                    BufferedWriter bw = new BufferedWriter(new FileWriter(currentFile));
                    bw.write(textArea.getText());
                    bw.close();

                    JOptionPane.showMessageDialog(frame,
                            "File Saved",
                            "Save",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Something Wrong",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        itemSave2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {


                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(frame);


                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();


                    try {
                        PrintWriter writer = new PrintWriter(file);
                        writer.write(textArea.getText());
                        writer.close();


                        JOptionPane.showMessageDialog(frame,
                                "Save file successfully.");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame,
                                "Error. Unable to save file.");
                    }
                }
            }
        });
        itemExit.addActionListener(e -> {
            System.exit(0);
        });
        // แสดงหน้าต่าง
        frame.setVisible(true);
    }
}
