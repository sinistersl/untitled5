public class House {
    private int floors;
    public double area;
    protected char color;

    public House(int floors, double area, char color) {
        this.floors = floors;
        this.area = area;
        this.color = color;
    }

    public static int methodName() {
        int result = 1;
        return result;
    }
}