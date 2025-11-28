package com.company;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;


public class ResumeBuilder {
    private JPanel ResumePanel;
    private JTextField address;
    private JTextField contact;
    private JLabel EMAIL;
    private JTextField email;
    private JTextField skills1;
    private JTextField skills2;
    private JTextField skills3;
    private JTextField skills4;
    private JComboBox work;
    private JTextField collegeuniversity;
    private JTextField qualificationA;
    private JTextField qualificationB;
    private JButton GenerateResumeButton;
    private JButton selectimagebutton;
    private JTextField name;
    private JTextField location;
    private JLabel img;
    JFrame frame = new JFrame();


    public ResumeBuilder() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // It will terminate the program
        frame.setContentPane(ResumePanel);  // It will display the panel
        frame.pack();  // It will resize the panel
        frame.setLocationRelativeTo(null);  // Ot will take to the center of the screen

        frame.setVisible(true);  // It will display the panel


        selectimagebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();  // It will pop up, and we can see the files in our system
                FileNameExtensionFilter filter = new FileNameExtensionFilter("*.IMAGE", ".jpg", "png");
                fileChooser.addChoosableFileFilter(filter);
                int rs = fileChooser.showSaveDialog(null);  // it will extract whatever the user has selected
                if (rs == JFileChooser.APPROVE_OPTION) {  // if the user has pressed the OK button
                    File selectedImage = fileChooser.getSelectedFile();  // It will extract the file
                    location.setText(selectedImage.getAbsolutePath());
                    img.setIcon(resize(location.getText()));
                }
            }
        });
        GenerateResumeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(name.getText() == null || address.getText() == null || contact.getText() == null || email.getText() == null) {
                    JOptionPane.showMessageDialog(null, "PLEASE ENTER ALL DETAILS TO GENERATE RESUME");
                }
                else {
                    try {
                        String nameOfFile = "C:\\Users\\Subham\\Desktop\\MyResume.pdf";  //It will save the PDF at this location
                        Document mydocument = new Document();
                        PdfWriter.getInstance(mydocument, new FileOutputStream(nameOfFile));

                        mydocument.open();
                        com.itextpdf.text.Image img = com.itextpdf.text.Image.getInstance(location.getText());
                        img.setAbsolutePosition(473f, 750f);  // It will resize the image
                        img.scaleAbsolute(80f, 70f);  //It will resize the image


                        PdfPTable table = new PdfPTable(2);
                        mydocument.add(img);
                        mydocument.add(new Paragraph(name.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 32, Font.BOLD, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_BOLD, 9, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_BOLD, 9, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph("-------------------------------------------------------------------------------------------------"));
                        mydocument.add(new Paragraph("CONTACT DETAILS", FontFactory.getFont(FontFactory.TIMES_BOLD, 9, Font.BOLD, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(email.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(contact.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(address.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));

                        mydocument.add(new Paragraph("-------------------------------------------------------------------------------------------------"));
                        mydocument.add(new Paragraph("SKILLS", FontFactory.getFont(FontFactory.TIMES_BOLD, 9, Font.BOLD, BaseColor.DARK_GRAY)));
                        table.setHeaderRows(1);

                        table.addCell(skills1.getText());
                        table.addCell(skills2.getText());
                        table.addCell(skills3.getText());
                        table.addCell(skills4.getText());
                        mydocument.add(table);
                        mydocument.add(new Paragraph("-------------------------------------------------------------------------------------------------"));
                        mydocument.add(new Paragraph("QUALIFICATIONS", FontFactory.getFont(FontFactory.TIMES_BOLD, 9, Font.BOLD, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(collegeuniversity.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(qualificationA.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph(qualificationB.getText(), FontFactory.getFont(FontFactory.TIMES_BOLD, 7, BaseColor.DARK_GRAY)));
                        mydocument.add(new Paragraph("-------------------------------------------------------------------------------------------------"));
                        mydocument.add(new Paragraph("WORK EXPERIENCE", FontFactory.getFont(FontFactory.TIMES_BOLD,10, com.itextpdf.text.Font.BOLD,BaseColor.DARK_GRAY )));
                        mydocument.add(new Paragraph(""+work.getSelectedItem(),FontFactory.getFont(FontFactory.TIMES_BOLD,7,BaseColor.DARK_GRAY)));

                        mydocument.add(new Paragraph("-------------------------------------------------------------------------------------------------"));
                        mydocument.add(new Paragraph("REFERENCES",FontFactory.getFont(FontFactory.TIMES_BOLD,9, com.itextpdf.text.Font.BOLD,BaseColor.DARK_GRAY )));
                        mydocument.add(new Paragraph("Available upon request",FontFactory.getFont(FontFactory.TIMES_BOLD,6,BaseColor.DARK_GRAY )));


                        mydocument.close();
                        JOptionPane.showMessageDialog(null, "RESUME WAS SUCCESSFULLY GENERATED");
                    }
                    catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }
        });
    }

    public ImageIcon resize(String path) {
        ImageIcon myImg = new ImageIcon(path);
        Image image = myImg.getImage();
        Image newImage = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH);

        ImageIcon finalImage = new ImageIcon(newImage);
        return finalImage;
    }
}
