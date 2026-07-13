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
                int[] dialogWindowSize = {200, 200};           
                var dialogWindow = CreateNewDialogWindow(true, dialogWindowSize, window, "Create New Icon Grid");
                
                int[] textFieldSize = {30, 20};
                int[] textFieldPos1 = {(dialogWindow.getWidth()/2), 20};
                var textField1 = CreateNewTextField(3, textFieldSize, textFieldPos1);
                dialogWindow.add(textField1);
                
                int[] textFieldPos2 = {(dialogWindow.getWidth()/2), 75};
                var textField2 = CreateNewTextField(3, textFieldSize, textFieldPos2);
                dialogWindow.add(textField2);
                
                int[] labelPos1 = {textField1.getLocation().x - 40, textField1.getLocation().y};
                int[] labelSize = {70, 20};
                var label1 = CreateNewLabel(labelSize, labelPos1, "Lines: ");
                dialogWindow.add(label1);
                
                int[] labelPos2 = {textField2.getLocation().x - 60, textField2.getLocation().y};
                var label2 = CreateNewLabel(labelSize, labelPos2, "Columns: ");
                dialogWindow.add(label2);
                
                int[] buttonSize = {100, 25};
                int[] buttonPos = {dialogWindow.getWidth()/2 - 55, dialogWindow.getHeight() - 75};
                var newJButton = CreateNewButton(buttonSize, "Create", buttonPos);
                dialogWindow.add(newJButton);

                newJButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent action){
                        DeleteCurrentLayout();
                        dialogWindow.dispose();
                        CreateNewGridLayout(Integer.parseInt(textField1.getText()), Integer.parseInt(textField2.getText()));
                    }
                });
            }
        });
    }
    
    private void DeleteCurrentLayout(){
        System.out.println("Button is being fucking clicked!");
        
        var componentsList = window.getContentPane().getComponents();
        
        System.out.println("Components List Size: " + componentsList.length);
        
        for(Component C : componentsList){
            
            System.out.println("Components name: " + C.getName());
            
            if(C instanceof JButton){
                window.remove(C);
                System.out.println("Tryint to remove this fucking button!");
            }
        }
        
        window.revalidate();
        
        window.repaint();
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
    
    private JDialog CreateNewDialogWindow(boolean alwaysOnTop, int[] size, JFrame objectOfLocationRelativeTo, String dialogName){
        var dialogWindow = new JDialog();
                
        dialogWindow.setAlwaysOnTop(alwaysOnTop);

        dialogWindow.setSize(size[0], size[1]);

        dialogWindow.setVisible(true);

        dialogWindow.setLocationRelativeTo(objectOfLocationRelativeTo);

        dialogWindow.setTitle(dialogName);
        
        return dialogWindow;
    }
    
    private JTextField CreateNewTextField(int maximumChars, int[] size, int[] pos){
        var textField = new JTextField(maximumChars);
        
        textField.setSize(size[0], size[1]);
        
        textField.setLocation(pos[0], pos[1]);
        
        textField.setVisible(true);
        
        return textField;
    } 
    
    private JLabel CreateNewLabel(int[] size, int[] pos, String labelText){
        var label = new JLabel();
        
        label.setSize(size[0], size[1]);
        
        label.setLocation(pos[0], pos[1]);
        
        label.setText(labelText);
        
        return label;
    }
    
    private JButton CreateNewButton(int[] size, String buttonText, int pos[]){
        var newJButton = new JButton();
 
        newJButton.setSize(100, 25);
        
        newJButton.setText(buttonText);
        
        newJButton.setLocation(pos[0], pos[1]);
        
        newJButton.setVisible(true);
        
        return newJButton;
    }
}
