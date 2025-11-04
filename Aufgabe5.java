import codedraw.*;
import java.awt.*;
import java.util.Scanner;

public class Aufgabe5 {

    public static void success() {
        int w = 600;
        int h = 600;
        CodeDraw obj = new CodeDraw(w, h);
        int x=0;
        int n=53;
        int dx = 5;
        while (true) {
            obj.clear();
            obj.setColor(Color.RED);
            TextFormat format = obj.getTextFormat();
            format.setFontSize(n);
            format.setFontName("Serif");
            String text="YOU WIN!!!YOU WIN!!!";
            for(int y=0; y<600; y+=50)
            {
                obj.drawText(x, y, text);
                x+=dx;
                if(x>600-(text.length() * n * 0.5) || x<0) dx=-dx;
            }
            obj.setColor(Color.BLACK);
            obj.drawCircle(w/2, h/2, w/4);
            obj.setColor(Color.YELLOW);
            obj.fillCircle(w/2, h/2, w/4);
            obj.setColor(Color.WHITE);
            obj.fillCircle(w/2 - 40, h/2 - 30, 30);
            obj.fillCircle(w/2 + 40, h/2 - 30, 30);
            obj.setColor(Color.BLACK);
            obj.fillCircle(w/2 - 40, h/2 - 30, 10);
            obj.fillCircle(w/2 + 40, h/2 - 30, 10);
            obj.setColor(Color.BLACK);
            obj.setLineWidth(7);
            obj.drawArc(w/2, h/2 + 20, 100, 50, 0, 3);
            obj.show(100);
        }
    }
    public static void main(String[] args) {
        int score=1;
        int level;
        System.out.println("GUESS THE NUMBER GAME");
        System.out.println("Choose the level of difficulty:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        Scanner input = new Scanner(System.in);
        level = input.nextInt();
        int difficulty=0;
        while(level!=1 && level!=2 && level!=3)
        {
            if(level==1) difficulty=20;
            if(level==2) difficulty=100;
            if(level==3) difficulty=500;
            else {
                System.out.println("You have to choose a level of difficulty between 1 and 3! Try again!");
                level = input.nextInt();
            }
        }
        if(level==1) difficulty=20;
        if(level==2) difficulty=100;
        if(level==3) difficulty=500;
        System.out.println("Ok, let's go!");
        System.out.println("The number is between 0 and "+ difficulty+ ": ");
        System.out.println("Make a guess:");
        int randomNum = (int) (Math.random() * difficulty) + 1;
        int num = input.nextInt();
        while (num != randomNum) {
            score++;
            if(level==1 && num>20) System.out.println("You play with less than 20!");
            if(level==2 && num>100) System.out.println("You play with less than 100!");
            if(level==3 && num>500) System.out.println("You play with less than 500!");
            if(num<0) System.out.println("You play with positive numbers only!");
            if (num < randomNum)
            {
                System.out.println("Higher");
            }
            else {
                System.out.println("Lower");
            }
            num = input.nextInt();
        }
        if(level==1 && num>20) System.out.println("You play with less than 20!");
        if(level==2 && num>100) System.out.println("You play with less than 100!");
        if(level==3 && num>500) System.out.println("You play with less than 500!");
        if(num<0) System.out.println("You play with positive numbers only!");
        if(num==randomNum) {
            System.out.println("Well done! Your score is: "+ score);
            success();
        }

    }

}
