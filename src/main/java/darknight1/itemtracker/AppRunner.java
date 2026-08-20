package darknight1.itemtracker;

public class AppRunner
{
    private ItemTrackerApp _app;
            
    public void main(String[] args) {
        _app = new ItemTrackerApp(400, 300);
        
        _app.StartWindow();
    }
}
