public class SortestPath {
    public static float PrintSortestPath(String path) {
        int x = 0;
        int y = 0;
        for(int i=0;i<path.length();i++){
            char Direction = path.charAt(i);
            // NORTH
            if(Direction=='N'){
                y++;
            }
            // SOUTH
            else if (Direction=='S') {
                y--;
            }
            // EAST
            else if (Direction=='E') {
                x++;
            }
            //WEST
            else{
                x--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(PrintSortestPath(path));
    }
}
// find the sortest path of given direction "WNEENESENNN".