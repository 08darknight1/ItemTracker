package darknight1.itemtracker;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AppWindow extends JFrame{
    
    private JFrame window;
    
    private JMenuBar menuBar;
    
    private JMenu menu1, menu2, menu3;
    
    private JMenuItem createNewLayout, loadLayout, saveLayout;
        
    public AppWindow(){
        window = new JFrame();
        
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        window.setAlwaysOnTop(true);  
        
        window.setSize(400,300);
        
        window.setTitle("Item Tracker");
                
        SetMenus();
                
        window.setVisible(true);
    }
    
    private void SetMenus(){
        menuBar = new JMenuBar();
        
        menu1 = new JMenu("Layout");
        
        menu2 = new JMenu("Edit");
        
        menu3 = new JMenu("About");
        
        createNewLayout = new JMenuItem("New");
        
        CreateNewIconSetPopup();
        
        loadLayout = new JMenuItem("Load");
        
        saveLayout = new JMenuItem("Save"); 
        
        saveLayout.setEnabled(false);
        
        menu1.add(createNewLayout);
        menu1.add(loadLayout);
        menu1.add(saveLayout);
        
        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);
        
        window.setJMenuBar(menuBar);
    }
    
    private void CreateNewIconSetPopup(){
        createNewLayout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent action){        
                
                var dialogWindow = new JDialog();
                
                dialogWindow.setAlwaysOnTop(true);

                dialogWindow.setSize(200, 200);

                dialogWindow.setVisible(true);

                dialogWindow.setLocationRelativeTo(window);

                dialogWindow.setTitle("New Layout Size");
        
                var textField1 = new JTextField(3);
                
                var textField2 = new JTextField(3);
                
                textField1.setSize(30, 20);
                
                textField2.setSize(30, 20);
                
                textField1.setLocation((dialogWindow.getWidth()/2), 25);
                
                textField2.setLocation((dialogWindow.getWidth()/2), 75);
                
                textField1.setVisible(true);
                
                textField2.setVisible(true);
                
                dialogWindow.add(textField1);
                
                dialogWindow.add(textField2);
                
                var label1 = new JLabel();
                
                var label2 = new JLabel();
                
                label1.setSize(70, 20);
                
                label2.setSize(70, 20);
                
                label1.setLocation(textField1.getLocation().x - 40, textField1.getLocation().y);
                
                label2.setLocation(textField2.getLocation().x - 60, textField2.getLocation().y);
                
                label1.setText("Lines: ");
                
                label2.setText("Columns: ");
                
                dialogWindow.add(label1);
                
                dialogWindow.add(label2);
                
                var newJButton = new JButton();
                
                newJButton.setSize(100, 25);

                newJButton.setText("Create");

                newJButton.setLocation(dialogWindow.getWidth()/2 - 55, dialogWindow.getHeight() - 75);

                newJButton.setVisible(true);

                dialogWindow.add(newJButton);

                newJButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent action){
                        dialogWindow.dispose();
                        CreateNewGridLayout(Integer.parseInt(textField1.getText()), Integer.parseInt(textField2.getText()));
                    }
                });
            }
        });
    }
    
    private void CreateNewGridLayout(int Lines, int Columns){
        JButton[] totalButtons = new JButton[Lines*Columns];
        
        for(int x = 0; x < totalButtons.length; x++){
            totalButtons[x] = new JButton();
            window.add(totalButtons[x]);
        }
        
        window.setLayout(new GridLayout(Lines, Columns));
        
        window.revalidate();
        
        window.repaint();
    }
}
