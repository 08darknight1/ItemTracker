package darknight1.itemtracker;

public class Icon{
    
    private int _iD;
    
    private String _name;
    
    private boolean _status;
    
    public Icon(int iconID, String iconName)
    {     
        _iD = iconID;
        _name = iconName;
        _status = false;
    }
    
    public void ChangeID(int newID){
        _iD = newID;
    }
    
    public void ChangeName(String newName){
        _name = newName;
    }
    
    public void ChangeStatus(boolean newStatus){
        _status = newStatus;
    }
}
