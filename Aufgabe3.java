public class Aufgabe3 {

    private static boolean isHappyNumber(int number) {
        int unit;
        int new_num=0;
        while (new_num!=1 && new_num!=4)
        {
            new_num=0;
            while(number!=0)
            {
                unit=number%10;
                number /= 10;
                new_num += unit*unit;
            }
            number=new_num;
        }
        if(new_num==1) return true;
        return false;
    }

    private static int countHappyNumbers(int start, int end) {
        int counter=0;
        for(int i=start; i<=end; i++)
        {
            if(isHappyNumber(i))
            {
                counter++;
            }
        }
        return counter;
    }

    private static void printHappyNumbers(int start, int end) {
        for (int i = start; i < end; i++) {
            if(isHappyNumber(i))
            {
                System.out.print(i);
                if(i<end-1) System.out.print(" ");
            }
        }
    }

    public static void main(String[] args) {
        //DIE NACHFOLGENDEN ZEILEN SIND ZUM TESTEN DER METHODE isHappyNumber(...) UND countHappyNumbers(...).
        System.out.println("23 --> " + isHappyNumber(23));
        assert (isHappyNumber(23));
        System.out.println("97 --> " + isHappyNumber(97));
        assert (isHappyNumber(97));
        System.out.println("7 --> " + isHappyNumber(7));
        assert (isHappyNumber(7));
        assert (isHappyNumber(1));
        System.out.println("58 --> " + isHappyNumber(58));
        assert (!isHappyNumber(58));
        System.out.println("40 --> " + isHappyNumber(40));
        assert (!isHappyNumber(40));
        System.out.println("5 --> " + isHappyNumber(5));
        assert (!isHappyNumber(5));
        assert (!isHappyNumber(4));
        System.out.println();
        assert(countHappyNumbers(1, 100) == 20);
        assert(countHappyNumbers(50, 250) == 28);
        assert(countHappyNumbers(250, 10000) == 1403);

        System.out.println(isHappyNumber(15));
        System.out.println(isHappyNumber(97));
        System.out.println(isHappyNumber(7));
        System.out.println(isHappyNumber(1));
        System.out.println(isHappyNumber(58));
        System.out.println(isHappyNumber(5));
        System.out.println();
        System.out.println(countHappyNumbers(1, 100));
        System.out.println(countHappyNumbers(50, 250));
        System.out.println(countHappyNumbers(250, 10000));
        System.out.println();
        printHappyNumbers(1, 100);
        System.out.println();
        printHappyNumbers(50, 250);
        System.out.println();
        printHappyNumbers(250, 10000);
        System.out.println();
        printHappyNumbers(100, 10000);
        System.out.println();
    }
}
