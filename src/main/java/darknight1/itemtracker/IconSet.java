package darknight1.itemtracker;

public class IconSet{
    
    private Icon[][] IconsList;
    
    public IconSet(int columns, int lines){
        IconsList = new Icon[columns][lines];
        
        int ID_Count = 0;
        
        for(int x = 0;x < IconsList[0].length; x++){
            for(int y = 0; y < IconsList.length; y++){
                //System.out.println("X: " + x + " |Y: " + y);
                IconsList[x][y] = new Icon(ID_Count, "Check"+String.valueOf(ID_Count));
                ID_Count++;
            }    
        }
    }
    
    public void Print(){
        for(int x = 0;x < IconsList[0].length; x++){
            System.out.println("");
            for(int y = 0; y < IconsList.length; y++){
                System.out.print("[ ]");
            }    
        }
    }
}
