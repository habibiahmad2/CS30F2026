
package Mastery;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class StudentSemesteravg implements ActionListener
{
    JFrame frame;
    JPanel contentPane, gradePanel, buttonPanel;
    JLabel namePrompt, levelPrompt, semesterPrompt;
    JLabel prompt1, prompt2, prompt3, prompt4, average;
    JTextField studentName, gradeLevel, semesterNumber;
    JTextField grade1, grade2, grade3, grade4;
    JTextArea fileContents;
    JButton saveButton, viewButton;

    public StudentSemesteravg()
    {
        
        frame = new JFrame("Student Grade Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout());

       
        gradePanel = new JPanel();
        gradePanel.setLayout(new GridLayout(0, 2, 5, 3));

        namePrompt = new JLabel("Student Name:");
        gradePanel.add(namePrompt);
        studentName = new JTextField(10);
        gradePanel.add(studentName);

        levelPrompt = new JLabel("Grade Level:");
        gradePanel.add(levelPrompt);
        gradeLevel = new JTextField(10);
        gradePanel.add(gradeLevel);

        semesterPrompt = new JLabel("Semester Number:");
        gradePanel.add(semesterPrompt);
        semesterNumber = new JTextField(10);
        gradePanel.add(semesterNumber);

        prompt1 = new JLabel("Grade 1:");
        gradePanel.add(prompt1);
        grade1 = new JTextField(10);
        gradePanel.add(grade1);

        prompt2 = new JLabel("Grade 2:");
        gradePanel.add(prompt2);
        grade2 = new JTextField(10);
        gradePanel.add(grade2);

        prompt3 = new JLabel("Grade 3:");
        gradePanel.add(prompt3);
        grade3 = new JTextField(10);
        gradePanel.add(grade3);

        prompt4 = new JLabel("Grade 4:");
        gradePanel.add(prompt4);
        grade4 = new JTextField(10);
        gradePanel.add(grade4);

        average = new JLabel("Average:");
        gradePanel.add(average);
        average = new JLabel(" ");
        gradePanel.add(average);

        contentPane.add(gradePanel, BorderLayout.NORTH);

       
        fileContents = new JTextArea(8, 30);
        fileContents.setEditable(false);
        contentPane.add(new JScrollPane(fileContents), BorderLayout.CENTER);

        
        buttonPanel = new JPanel();

        saveButton = new JButton("Save to File");
        saveButton.setActionCommand("Save");
        saveButton.addActionListener(this);
        buttonPanel.add(saveButton);

        viewButton = new JButton("View File Contents");
        viewButton.setActionCommand("View");
        viewButton.addActionListener(this);
        buttonPanel.add(viewButton);

        contentPane.add(buttonPanel, BorderLayout.SOUTH);

      
        frame.setContentPane(contentPane);

    
        frame.setSize(400, 350);
        frame.setVisible(true);
    }

   
    public void actionPerformed(ActionEvent event)
    {
        String eventName = event.getActionCommand();

        if (eventName.equals("Save"))
        {
            double avgGrade;

            try
            {
                double g1 = Double.parseDouble(grade1.getText());
                double g2 = Double.parseDouble(grade2.getText());
                double g3 = Double.parseDouble(grade3.getText());
                double g4 = Double.parseDouble(grade4.getText());

                avgGrade = (g1 + g2 + g3 + g4) / 4;

                average.setText(Double.toString(avgGrade) + "%");

                File dataFile = new File("StudentSemesterAverage.txt");
                FileWriter out = new FileWriter(dataFile, true);
                BufferedWriter writeFile = new BufferedWriter(out);

                writeFile.write("Name: " + studentName.getText()
                    + ", Grade Level: " + gradeLevel.getText()
                    + ", Semester: " + semesterNumber.getText()
                    + ", Grades: " + g1 + ", " + g2 + ", " + g3 + ", " + g4
                    + ", Average: " + avgGrade + "%");

                writeFile.newLine();

                writeFile.close();
                out.close();

                JOptionPane.showMessageDialog(frame,
                    "Data saved successfully!");
            }
            catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(frame,
                    "Please enter valid grades.");
            }
            catch (IOException e)
            {
                JOptionPane.showMessageDialog(frame,
                    "Problem writing to file.");
            }
        }

        else if (eventName.equals("View"))
        {
            File dataFile = new File("StudentSemesterAverage.txt");
            FileReader in;
            BufferedReader readFile;
            String lineInFile;

            fileContents.setText("");

            try
            {
                in = new FileReader(dataFile);
                readFile = new BufferedReader(in);

                while ((lineInFile = readFile.readLine()) != null)
                {
                    fileContents.append(lineInFile + "\n");
                }

                readFile.close();
                in.close();
            }
            catch (FileNotFoundException e)
            {
                JOptionPane.showMessageDialog(frame,
                    "File does not exist or could not be found.");
            }
            catch (IOException e)
            {
                JOptionPane.showMessageDialog(frame,
                    "Problem reading file.");
            }
        }
    }

   
    private static void runGUI()
    {
        JFrame.setDefaultLookAndFeelDecorated(true);

        StudentSemesteravg application =
            new StudentSemesteravg();
    }

    public static void main(String[] args)
    {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run()
            {
                runGUI();
            }
        });
    }
}
