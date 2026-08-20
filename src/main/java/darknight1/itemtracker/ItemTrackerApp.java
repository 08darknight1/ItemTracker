package darknight1.itemtracker;

import java.awt.event.*;
import javax.swing.*;

public class ItemTrackerApp extends AppWindow
{
    private boolean _aboutOpened;
    
    private float _currentVersion = 0.4f; 
    
    private String _aboutText = "<html><body><div style='text-align: center;'>"
                              + "Item Tracker - Version (" + Float.toString(_currentVersion) + ") <br><br>"
                              + "Program made so you can keep track of items in speedruns, challenge runs and etc! <br><br>"
                              + "Created by 08darknight1"
                              + "</div></body></html>";
        
    public ItemTrackerApp(int SizeX, int SizeY) {
        super(SizeX, SizeY);
        
        CreateNewJMenu("Layout", true);
        CreateNewJMenuItem("New", true, 0);
        CreateNewIconSetPopup(ReturnCurrentJFrameWindow().getJMenuBar().getMenu(0).getItem(0));
        
        CreateNewJMenuItem("Load", true, 0);
        CreateNewJMenuItem("Save", false, 0);
        
        CreateNewJMenu("Edit", false);
        ReturnCurrentJFrameWindow().getJMenuBar().add(CreateAboutButton());
    }
    
    private void CreateNewIconSetPopup(JMenuItem ItemToAddAction)
    {              
        ItemToAddAction.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent action)
            {   
                int[] dialogWindowSize = {200, 200};           
                var dialogWindow = CreateNewDialogWindow(true, dialogWindowSize, ReturnCurrentJFrameWindow(), "Create New Icon Grid");
                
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
                    @Override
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
    
    private JButton CreateAboutButton()
    {
        int[] buttonSize = {10, 10};
        int[] buttonPos = {0, 0};
        var newJButton = CreateNewButton(buttonSize, "About", buttonPos);

        newJButton.setContentAreaFilled(false);
        newJButton.setBackground(ReturnCurrentJFrameWindow().getJMenuBar().getBackground());
        //newJButton.setOpaque(false);
        
        newJButton.setBorderPainted(false);
        newJButton.setFocusPainted(false);
        
        //newJButton.setContentAreaFilled(true);
                
        newJButton.repaint();
        
        newJButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent action)
            { 
                if(!_aboutOpened)
                {
                    int[] dialogWindowSize = {300, 150};           
                    var dialogWindow = CreateNewDialogWindow(true, dialogWindowSize, ReturnCurrentJFrameWindow(), "About");
                    _aboutOpened = true;
                    
                    int[] labelPos = {(dialogWindow.getWidth()/2 - 70), 0};
                    int[] labelSize = {200, 200};
                    var newLabel = CreateNewLabel(labelSize, labelPos, _aboutText);
                    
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
    
        return newJButton;
    }
}
