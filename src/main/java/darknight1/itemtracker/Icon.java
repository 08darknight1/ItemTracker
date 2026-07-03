package darknight1.itemtracker;

public class Icon {
    
    private int ID;
    
    private String Name;
    
    private boolean Status;
    
    public Icon(int iconID, String iconName){
        ID = iconID;
        Name = iconName;
        Status = false;
    }
    
    public void ChangeID(int newID){
        ID = newID;
    }
    
    public void ChangeName(String newName){
        Name = newName;
    }
}
