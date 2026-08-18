package darknight1.itemtracker;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AppWindow extends JFrame{
    
    private JFrame _jFrameWindow;
    
    private boolean _aboutOpened;
    
    private float _currentVersion = 0.3f; 
    
    private String _aboutText = "<html><body><div style='text-align: center;'>"
                              + "Item Tracker - Version (" + Float.toString(_currentVersion) + ") <br><br>"
                              + "Program made so you can keep track of items in speedruns, challenge runs and etc! <br><br>"
                              + "Created by 08darknight1"
                              + "</div></body></html>";
    
    
    /*private String _aboutText = "Item Tracker - Version (" + Float.toString(_currentVersion) + ")"
                              + "\n\nProgram made so you can keep track of items in speedruns, challenge runs and etc! \n\n"
                              + "\n\nCreated by 08darknight1";*/
        
    public AppWindow(int SizeX, int SizeY){
        _jFrameWindow = new JFrame();
        
        _jFrameWindow.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        _jFrameWindow.setAlwaysOnTop(true);  
        
        _jFrameWindow.setSize(SizeX,SizeY);
        
        _jFrameWindow.setTitle("Item Tracker");
        
        _jFrameWindow.setJMenuBar(new JMenuBar());
    }
    
    public void StartWindow(){
        _jFrameWindow.revalidate();
        _jFrameWindow.repaint();
        _jFrameWindow.setVisible(true);
        
        System.out.println("Menu Count" + _jFrameWindow.getJMenuBar().getMenuCount());
    }
    
    public void CreateNewJMenu(String JMenuName, boolean enabledAtCreation){
        var newJMenu = new JMenu(JMenuName);
        
        newJMenu.setEnabled(enabledAtCreation);
        
        if(JMenuName == "About")
        {
            int[] buttonSize = {10, 10};
            int[] buttonPos = {0, 0};
            var newJButton = CreateNewButton(buttonSize, JMenuName, buttonPos);
            CreateAboutPopup(newJButton);

            newJButton.setOpaque(false);
            newJButton.setContentAreaFilled(false);
            newJButton.setBorderPainted(false);
            newJButton.setFocusPainted(false);

            _jFrameWindow.getJMenuBar().add(newJButton);
        }
        else
        {
            _jFrameWindow.getJMenuBar().add(newJMenu);
        }
    }
    
    public void ChangeJMenuEnabled(int index, boolean newValue)
    {
        _jFrameWindow.getJMenuBar().getMenu(index).setEnabled(newValue);
    }
    
    public void ChangeJMenuItemEnabled(int menuIndex, int itemIndex, boolean newValue)
    {
        _jFrameWindow.getJMenuBar().getMenu(menuIndex).getItem(itemIndex).setEnabled(newValue);
    }
    
    public void CreateNewJMenuItem(String JMenuItemName, boolean enabledAtCreation, int menuIndex, int function){
        var newJMenuItem = new JMenuItem(JMenuItemName);
        
        newJMenuItem.setEnabled(enabledAtCreation);

        var menuForItem = _jFrameWindow.getJMenuBar().getMenu(menuIndex);
        
        switch(function)
        {
            case 0:
                CreateNewIconSetPopup(newJMenuItem);
            break;
            default:
                System.out.println("No function to add!");
            break;
        }
        
        menuForItem.add(newJMenuItem);
    }
    
    private void DeleteCurrentLayout()
    {
        var componentsList = _jFrameWindow.getContentPane().getComponents();
        
        for(Component C : componentsList)
        {  
            if(C instanceof JButton)
            {
                _jFrameWindow.remove(C);
            }
        }
        
        _jFrameWindow.revalidate();
        
        _jFrameWindow.repaint();
    }
    
    private void CreateNewGridLayout(int Lines, int Columns)
    {
        JButton[] totalButtons = new JButton[Lines*Columns];
        
        for(int x = 0; x < totalButtons.length; x++){
            totalButtons[x] = new JButton();
            _jFrameWindow.add(totalButtons[x]);
        }
        
        _jFrameWindow.setLayout(new GridLayout(Lines, Columns));
        
        _jFrameWindow.revalidate();
        
        _jFrameWindow.repaint();
    }
    
    private void CreateAboutPopup(JButton buttonToAddAction)
    {
        buttonToAddAction.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent action)
            { 
                if(!_aboutOpened)
                {
                    int[] dialogWindowSize = {300, 150};           
                    var dialogWindow = CreateNewDialogWindow(true, dialogWindowSize, _jFrameWindow, "About");
                    _aboutOpened = true;
                    
                    int[] labelPos = {(dialogWindow.getWidth()/2 - 70), 0};
                    int[] labelSize = {200, 200};
                    var newLabel = CreateNewLabel(labelSize, labelPos, "");
                    newLabel.setText(_aboutText);
                    
                    dialogWindow.add(newLabel);
                    
                    dialogWindow.addWindowListener(new WindowAdapter()
                    {
                        @Override
                        public void windowClosing(WindowEvent e)
                        {
                            _aboutOpened = false;
                            e.getWindow().dispose();
                        }      
                    });
                }
            }
        });
    }
    
    private void CreateNewIconSetPopup(JMenuItem ItemToAddAction)
    {              
        ItemToAddAction.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent action)
            {   
                int[] dialogWindowSize = {200, 200};           
                var dialogWindow = CreateNewDialogWindow(true, dialogWindowSize, _jFrameWindow, "Create New Icon Grid");
                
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

                newJButton.addActionListener(new ActionListener()
                {
                    public void actionPerformed(ActionEvent action)
                    {
                        DeleteCurrentLayout();
                        dialogWindow.dispose();
                        CreateNewGridLayout(Integer.parseInt(textField1.getText()), Integer.parseInt(textField2.getText()));
                        ChangeJMenuEnabled(1, true);
                        ChangeJMenuItemEnabled(0, 2, true);
                    }
                });
            }
        });
    }
    
    private JDialog CreateNewDialogWindow(boolean alwaysOnTop, int[] size, JFrame objectOfLocationRelativeTo, String dialogName)
    {
        var dialogWindow = new JDialog();
                
        dialogWindow.setAlwaysOnTop(alwaysOnTop);

        dialogWindow.setSize(size[0], size[1]);

        dialogWindow.setVisible(true);

        dialogWindow.setLocationRelativeTo(objectOfLocationRelativeTo);

        dialogWindow.setTitle(dialogName);
        
        return dialogWindow;
    }
    
    private JTextField CreateNewTextField(int maximumChars, int[] size, int[] pos)
    {
        var textField = new JTextField(maximumChars);
        
        textField.setSize(size[0], size[1]);
        
        textField.setLocation(pos[0], pos[1]);
        
        textField.setVisible(true);
        
        return textField;
    } 
    
    private JLabel CreateNewLabel(int[] size, int[] pos, String labelText)
    {
        var label = new JLabel();
        
        label.setSize(size[0], size[1]);
        
        label.setLocation(pos[0], pos[1]);
        
        label.setText(labelText);
        
        return label;
    }
    
    private JButton CreateNewButton(int[] size, String buttonText, int pos[])
    {
        var newJButton = new JButton();
 
        newJButton.setSize(100, 25);
        
        newJButton.setText(buttonText);
        
        newJButton.setLocation(pos[0], pos[1]);
        
        newJButton.setVisible(true);
        
        return newJButton;
    }
}
