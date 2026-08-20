package darknight1.itemtracker;

import java.awt.*;
import javax.swing.*;

public class AppWindow extends JFrame{
    
    private JFrame _jFrameWindow;
        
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
    }
    
    protected void CreateNewJMenu(String JMenuName, boolean enabledAtCreation){
        var newJMenu = new JMenu(JMenuName);
        
        newJMenu.setEnabled(enabledAtCreation);
        
        _jFrameWindow.getJMenuBar().add(newJMenu);
    }
    
    protected void ChangeJMenuEnabled(int index, boolean newValue)
    {
        _jFrameWindow.getJMenuBar().getMenu(index).setEnabled(newValue);
    }
    
    protected void ChangeJMenuItemEnabled(int menuIndex, int itemIndex, boolean newValue)
    {
        _jFrameWindow.getJMenuBar().getMenu(menuIndex).getItem(itemIndex).setEnabled(newValue);
    }
    
    protected void CreateNewJMenuItem(String JMenuItemName, boolean enabledAtCreation, int menuIndex){
        var newJMenuItem = new JMenuItem(JMenuItemName);
        
        newJMenuItem.setEnabled(enabledAtCreation);

        var menuForItem = _jFrameWindow.getJMenuBar().getMenu(menuIndex);
        
        menuForItem.add(newJMenuItem);
    }
    
    protected void DeleteCurrentLayout()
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
    
    protected void CreateNewGridLayout(int Lines, int Columns)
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
    
    protected JDialog CreateNewDialogWindow(boolean alwaysOnTop, int[] size, JFrame objectOfLocationRelativeTo, String dialogName)
    {
        var dialogWindow = new JDialog();
                
        dialogWindow.setAlwaysOnTop(alwaysOnTop);

        dialogWindow.setSize(size[0], size[1]);

        dialogWindow.setVisible(true);

        dialogWindow.setLocationRelativeTo(objectOfLocationRelativeTo);

        dialogWindow.setTitle(dialogName);
        
        return dialogWindow;
    }
    
    protected JTextField CreateNewTextField(int maximumChars, int[] size, int[] pos)
    {
        var textField = new JTextField(maximumChars);
        
        textField.setSize(size[0], size[1]);
        
        textField.setLocation(pos[0], pos[1]);
        
        textField.setVisible(true);
        
        return textField;
    } 
    
    protected JLabel CreateNewLabel(int[] size, int[] pos, String labelText)
    {
        var label = new JLabel();
        
        label.setSize(size[0], size[1]);
        
        label.setLocation(pos[0], pos[1]);
        
        label.setText(labelText);
        
        return label;
    }
    
    protected JButton CreateNewButton(int[] size, String buttonText, int pos[])
    {
        var newJButton = new JButton();
 
        newJButton.setSize(100, 25);
        
        newJButton.setText(buttonText);
        
        newJButton.setLocation(pos[0], pos[1]);
        
        newJButton.setVisible(true);
        
        return newJButton;
    }
    
    protected JFrame ReturnCurrentJFrameWindow()
    {
        return _jFrameWindow;
    }
}
