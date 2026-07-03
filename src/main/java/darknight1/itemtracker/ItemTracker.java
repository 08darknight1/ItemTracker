package darknight1.itemtracker;

public class ItemTracker{
    
    private AppWindow mainWindow;
            
    public void main(String[] args) {
        System.out.println("Starting Icon Program...");
        
        System.out.println("Trying to create demo IconSet...");
        
        mainWindow = new AppWindow();
    }
    
    private IconSet CreateNewIconSet(int Lines, int Columns){
        var newIconSet = new IconSet(Lines, Columns);
        return newIconSet;
    }
}
