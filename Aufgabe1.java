import codedraw.*;
public class Aufgabe1 {
    public static void main(String[] args) {
        int width = 600;
        int height = 400;
        CodeDraw myObj = new CodeDraw(width, height);
        for (int i = 20; i < width; i += 100) {
            for (int j = 0; j < height; j += 50) {
                myObj.setColor(Palette.BLACK);
                if (j % 100 == 0) {
                    myObj.fillSquare(i, j, 50);
                } else myObj.fillSquare(i - 10, j, 50);
            }
        }
        for (int i = 50; i < height; i+=50) {
            myObj.setColor(Palette.GRAY);
            myObj.setLineWidth(2);
            myObj.drawLine(0, i, width, i);
        }
        myObj.show();
    }
}
