package darknight1.itemtracker;

public class ItemTracker{
    
    private AppWindow appMain;
            
    public void main(String[] args) {
        appMain = new AppWindow(400, 300);

        appMain.CreateNewJMenu("Layout", true);
        appMain.CreateNewJMenuItem("New", true, 0, 0);
        appMain.CreateNewJMenuItem("Load", true, 0, 1);
        appMain.CreateNewJMenuItem("Save", false, 0, 1);
        
        appMain.CreateNewJMenu("Edit", false);
        appMain.CreateNewJMenu("About", true);
        
        appMain.StartWindow();
    }
    
    private IconSet CreateNewIconSet(int Lines, int Columns){
        var newIconSet = new IconSet(Lines, Columns);
        return newIconSet;
    }
}
